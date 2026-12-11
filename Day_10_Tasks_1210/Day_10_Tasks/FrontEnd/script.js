const BASE_URL = "http://localhost:9090/students";

const form = document.getElementById("studentForm");
const studentIdInput = document.getElementById("studentId");
const nameInput = document.getElementById("student_name");
const emailInput = document.getElementById("email");
const phoneInput = document.getElementById("phone_number");
const departmentInput = document.getElementById("department");
const yearInput = document.getElementById("year");
const admissionDateInput = document.getElementById("admission_date");
const feeStatusInput = document.getElementById("feeStatus");
const submitBtn = document.getElementById("submitBtn");
const cancelBtn = document.getElementById("cancelBtn");
const tableBody = document.getElementById("tableBody");
const statusMessage = document.getElementById("statusMessage");
const refreshBtn = document.getElementById("refreshBtn");
const recordCount = document.getElementById("recordCount");
const totalCount = document.getElementById("totalCount");
const paidCount = document.getElementById("paidCount");
const pendingCount = document.getElementById("pendingCount");
const formTitle = document.getElementById("formTitle");
const formMode = document.getElementById("formMode");

let allStudentsCache = [];
let messageTimer;

document.addEventListener("DOMContentLoaded", displayAllStudents);
refreshBtn.addEventListener("click", displayAllStudents);
cancelBtn.addEventListener("click", resetForm);

async function displayAllStudents() {
  try {
    const res = await fetch(`${BASE_URL}/displayAllStudents`);
    if (!res.ok) throw new Error("Failed to load students");

    const students = await res.json();
    allStudentsCache = Array.isArray(students) ? students : [];
    updateStats(allStudentsCache);
    renderTable(allStudentsCache);
  } catch (err) {
    allStudentsCache = [];
    updateStats([]);
    renderTable([]);
    showMessage("Error connecting to Spring Boot on port 9090.", true);
  }
}

form.addEventListener("submit", async (event) => {
  event.preventDefault();

  const id = studentIdInput.value;
  const payload = {
    student_name: nameInput.value.trim(),
    email: emailInput.value.trim(),
    phone_number: phoneInput.value.trim(),
    department: departmentInput.value.trim(),
    year: Number.parseInt(yearInput.value, 10),
    admission_date: admissionDateInput.value,
    feeStatus: feeStatusInput.value
  };

  submitBtn.disabled = true;

  try {
    const res = await fetch(id ? `${BASE_URL}/update/${id}` : `${BASE_URL}/addStudent`, {
      method: id ? "PUT" : "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    if (!res.ok) {
      throw new Error("Server error. Check for duplicate email or missing fields.");
    }

    resetForm();
    await displayAllStudents();
    showMessage(id ? "Student updated successfully." : "Student added successfully.");
  } catch (err) {
    showMessage(err.message, true);
  } finally {
    submitBtn.disabled = false;
  }
});

async function deleteStudent(id) {
  if (!window.confirm(`Delete student ID ${id}?`)) return;

  try {
    const res = await fetch(`${BASE_URL}/deleteStudent/${id}`, { method: "DELETE" });
    if (!res.ok) throw new Error("Failed to delete student");

    await displayAllStudents();
    showMessage("Student deleted successfully.");
  } catch (err) {
    showMessage("Error deleting student.", true);
  }
}

async function searchById() {
  const id = document.getElementById("searchId").value.trim();
  if (!id) return displayAllStudents();

  try {
    const res = await fetch(`${BASE_URL}/${encodeURIComponent(id)}`);
    if (!res.ok) throw new Error("Student not found");

    const student = await res.json();
    renderTable(student ? [student] : []);
  } catch (err) {
    renderTable([]);
    showMessage("No student found with that ID.", true);
  }
}

async function filterByDepartment() {
  const department = document.getElementById("filterDept").value.trim();
  if (!department) return displayAllStudents();

  try {
    const res = await fetch(`${BASE_URL}/department/${encodeURIComponent(department)}`);
    if (!res.ok) throw new Error("Department filter failed");

    const students = await res.json();
    renderTable(Array.isArray(students) ? students : []);
  } catch (err) {
    renderTable([]);
    showMessage("Error filtering by department.", true);
  }
}

async function filterByFeeStatus() {
  const status = document.getElementById("filterFee").value;
  if (!status) return displayAllStudents();

  try {
    const res = await fetch(`${BASE_URL}/fee_Status/${encodeURIComponent(status)}`);
    if (!res.ok) throw new Error("Fee status filter failed");

    const students = await res.json();
    renderTable(Array.isArray(students) ? students : []);
  } catch (err) {
    renderTable([]);
    showMessage("Error filtering by fee status.", true);
  }
}

function renderTable(students) {
  tableBody.replaceChildren();

  if (!students || students.length === 0) {
    const row = document.createElement("tr");
    const cell = document.createElement("td");
    cell.colSpan = 9;
    cell.className = "empty-cell";
    cell.textContent = "No student records found";
    row.appendChild(cell);
    tableBody.appendChild(row);
    recordCount.textContent = "0 records";
    return;
  }

  recordCount.textContent = `${students.length} ${students.length === 1 ? "record" : "records"}`;

  students.forEach((student) => {
    const row = document.createElement("tr");
    const values = [
      student.id,
      student.student_name,
      student.email,
      student.phone_number,
      student.department,
      student.year,
      student.admission_date
    ];

    values.forEach((value) => {
      const cell = document.createElement("td");
      cell.textContent = value ?? "";
      row.appendChild(cell);
    });

    const feeCell = document.createElement("td");
    const fee = student.feeStatus || "";
    const feeBadge = document.createElement("span");
    feeBadge.className = `fee-badge ${fee === "Paid" ? "fee-paid" : "fee-pending"}`;
    feeBadge.textContent = fee || "Not set";
    feeCell.appendChild(feeBadge);
    row.appendChild(feeCell);

    const actionCell = document.createElement("td");
    const actions = document.createElement("div");
    actions.className = "action-buttons";

    const editButton = document.createElement("button");
    editButton.type = "button";
    editButton.className = "edit-btn";
    editButton.textContent = "Edit";
    editButton.addEventListener("click", () => editStudent(student.id));

    const deleteButton = document.createElement("button");
    deleteButton.type = "button";
    deleteButton.className = "delete-btn";
    deleteButton.textContent = "Delete";
    deleteButton.addEventListener("click", () => deleteStudent(student.id));

    actions.append(editButton, deleteButton);
    actionCell.appendChild(actions);
    row.appendChild(actionCell);
    tableBody.appendChild(row);
  });
}

function updateStats(students) {
  const paid = students.filter((student) => student.feeStatus === "Paid").length;
  const pending = students.filter((student) => student.feeStatus === "Pending").length;

  totalCount.textContent = students.length;
  paidCount.textContent = paid;
  pendingCount.textContent = pending;
}

function editStudent(id) {
  const student = allStudentsCache.find((item) => item.id === id);
  if (!student) return;

  studentIdInput.value = student.id;
  nameInput.value = student.student_name || "";
  emailInput.value = student.email || "";
  phoneInput.value = student.phone_number || "";
  departmentInput.value = student.department || "";
  yearInput.value = student.year || "";
  admissionDateInput.value = student.admission_date || "";
  feeStatusInput.value = student.feeStatus || "";

  submitBtn.textContent = "Update Student";
  cancelBtn.classList.remove("hidden");
  formTitle.textContent = "Update student";
  formMode.textContent = `Editing ID ${student.id}`;
  document.querySelector(".form-panel").scrollIntoView({ behavior: "smooth" });
  nameInput.focus();
}

function resetForm() {
  form.reset();
  studentIdInput.value = "";
  submitBtn.textContent = "Add Student";
  cancelBtn.classList.add("hidden");
  formTitle.textContent = "Add a student";
  formMode.textContent = "New record";
}

function showMessage(message, isError = false) {
  window.clearTimeout(messageTimer);
  statusMessage.textContent = message;
  statusMessage.style.color = isError ? "#c43d4f" : "#23866d";
  messageTimer = window.setTimeout(() => {
    statusMessage.textContent = "";
  }, 3500);
}

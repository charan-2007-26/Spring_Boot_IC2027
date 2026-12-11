const BASE_URL = "https://your-app.onrender.com/students";

// Track whether the form is currently in Edit mode
let isEditMode = false;

// DOM Elements
const studentForm = document.getElementById("studentForm");
const formTitle = document.getElementById("formTitle");
const studentIdInput = document.getElementById("studentId");
const nameInput = document.getElementById("name");
const departmentInput = document.getElementById("department");
const ageInput = document.getElementById("age");
const submitBtn = document.getElementById("submitBtn");
const cancelBtn = document.getElementById("cancelBtn");

const searchIdInput = document.getElementById("searchIdInput");
const searchBtn = document.getElementById("searchBtn");
const resetSearchBtn = document.getElementById("resetSearchBtn");
const deleteAllBtn = document.getElementById("deleteAllBtn");
const refreshBtn = document.getElementById("refreshBtn");

const tableBody = document.getElementById("studentsTableBody");
const statusMessage = document.getElementById("statusMessage");

// Event Listeners
document.addEventListener("DOMContentLoaded", fetchAllStudents);
refreshBtn.addEventListener("click", fetchAllStudents);
resetSearchBtn.addEventListener("click", () => {
    searchIdInput.value = "";
    fetchAllStudents();
});
cancelBtn.addEventListener("click", resetForm);
searchBtn.addEventListener("click", searchStudentById);
deleteAllBtn.addEventListener("click", deleteAllStudents);

function showStatus(message, type = "success") {
    statusMessage.textContent = message;
    statusMessage.className = `status ${type}`;
    setTimeout(() => statusMessage.classList.add("hidden"), 4000);
}

// 1. GET ALL STUDENTS -> @GetMapping("/Students_List")
async function fetchAllStudents() {
    try {
        const response = await fetch(`${BASE_URL}/Students_List`);
        if (!response.ok) throw new Error(`HTTP ${response.status}`);
        
        const students = await response.json();
        renderTable(students);
    } catch (error) {
        console.error("Error fetching students:", error);
        tableBody.innerHTML = `<tr><td colspan="5" class="text-center">Unable to load students. Make sure Spring Boot is running on port 9090.</td></tr>`;
    }
}

// 2. SEARCH BY ID -> @GetMapping("/getID/{id}")
async function searchStudentById() {
    const id = searchIdInput.value.trim();
    if (!id) {
        showStatus("Please enter a Student ID to search.", "error");
        return;
    }

    try {
        const response = await fetch(`${BASE_URL}/getID/${id}`);
        if (!response.ok) throw new Error(`Student not found`);
        
        const text = await response.text();
        if (!text) {
            renderTable([]);
            showStatus(`No student found with ID ${id}.`, "error");
            return;
        }

        const student = JSON.parse(text);
        renderTable([student]);
    } catch (error) {
        console.error("Search error:", error);
        renderTable([]);
        showStatus(`Student with ID ${id} not found.`, "error");
    }
}

// 3. ADD OR UPDATE STUDENT
// Add -> @PostMapping("/Student")
// Update -> @PutMapping("/update/{id}")
studentForm.addEventListener("submit", async (e) => {
    e.preventDefault();

    const id = parseInt(studentIdInput.value, 10);
    const studentPayload = {
        id: id,
        name: nameInput.value.trim(),
        department: departmentInput.value.trim(),
        age: parseInt(ageInput.value, 10)
    };

    const url = isEditMode ? `${BASE_URL}/update/${id}` : `${BASE_URL}/Student`;
    const method = isEditMode ? "PUT" : "POST";

    try {
        const response = await fetch(url, {
            method: method,
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(studentPayload)
        });

        if (!response.ok) throw new Error(`Failed with status ${response.status}`);

        if (isEditMode) {
            const msg = await response.text();
            showStatus(msg || "Updated Successfully!");
        } else {
            showStatus("Student added successfully!");
        }

        resetForm();
        fetchAllStudents();
    } catch (error) {
        console.error("Save error:", error);
        showStatus("Failed to save student. Check console & Spring Boot logs.", "error");
    }
});

// 4. DELETE BY ID -> @DeleteMapping("Student_ID/{id}")
async function deleteStudentById(id) {
    if (!confirm(`Delete student with ID ${id}?`)) return;

    try {
        const response = await fetch(`${BASE_URL}/Student_ID/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) throw new Error(`Delete failed`);

        const msg = await response.text();
        showStatus(msg || "Deleted Successfully");
        fetchAllStudents();
    } catch (error) {
        console.error("Delete error:", error);
        showStatus("Error deleting student.", "error");
    }
}

// 5. DELETE ALL -> @DeleteMapping("/delAll")
async function deleteAllStudents() {
    if (!confirm("Are you sure you want to delete ALL students? This cannot be undone.")) return;

    try {
        const response = await fetch(`${BASE_URL}/delAll`, {
            method: "DELETE"
        });

        if (!response.ok) throw new Error(`Delete all failed`);

        const msg = await response.text();
        showStatus(msg || "Successfully Deleted All Students");
        fetchAllStudents();
    } catch (error) {
        console.error("Delete all error:", error);
        showStatus("Error deleting all students.", "error");
    }
}

// Render Table Rows
function renderTable(students) {
    if (!students || students.length === 0) {
        tableBody.innerHTML = `<tr><td colspan="5" class="text-center">No student records found.</td></tr>`;
        return;
    }

    tableBody.innerHTML = students.map(s => `
        <tr>
            <td>${s.id}</td>
            <td>${escapeHtml(String(s.name || ""))}</td>
            <td>${escapeHtml(String(s.department || ""))}</td>
            <td>${s.age}</td>
            <td class="actions-cell">
                <button class="btn btn-sm btn-edit" onclick='startEdit(${JSON.stringify(s)})'>Edit</button>
                <button class="btn btn-sm btn-delete" onclick="deleteStudentById(${s.id})">Delete</button>
            </td>
        </tr>
    `).join("");
}

function startEdit(student) {
    isEditMode = true;
    studentIdInput.value = student.id;
    studentIdInput.readOnly = true; // Lock ID while editing
    nameInput.value = student.name || "";
    departmentInput.value = student.department || "";
    ageInput.value = student.age || "";

    formTitle.textContent = `Update Student (ID: ${student.id})`;
    submitBtn.textContent = "Update Student";
    cancelBtn.classList.remove("hidden");
    window.scrollTo({ top: 0, behavior: "smooth" });
}

function resetForm() {
    isEditMode = false;
    studentForm.reset();
    studentIdInput.readOnly = false;
    formTitle.textContent = "Add New Student";
    submitBtn.textContent = "Add Student";
    cancelBtn.classList.add("hidden");
}

function escapeHtml(str) {
    return str.replace(/[&<>"']/g, match => ({
        '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'
    }[match]));
}

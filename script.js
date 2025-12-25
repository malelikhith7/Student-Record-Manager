const API_URL = 'http://localhost:8080/api/students';

// Initial state
let students = [];

// DOM Elements
const form = document.getElementById('student-form');
const tableBody = document.getElementById('student-table-body');
const serverMsg = document.getElementById('server-msg');
const statusIndicator = document.getElementById('status-indicator');
const statusDot = document.querySelector('.status-dot');
const countTotal = document.getElementById('count-total');
const avgMarksDisplay = document.getElementById('avg-marks');

// 1. Fetch Students from Java Backend
async function loadStudents() {
    try {
        const response = await fetch(`${API_URL}/all`);
        if (response.ok) {
            students = await response.json();
            updateStatus(true);
            renderTable(students);
        } else {
            updateStatus(false);
            loadMockData(); // Local demo if server fails
        }
    } catch (err) {
        updateStatus(false);
        loadMockData(); // Local demo if server fails
    }
}

// 2. Add Student
form.addEventListener('submit', async (e) => {
    e.preventDefault();
    const student = {
        rollNumber: parseInt(document.getElementById('roll').value),
        name: document.getElementById('name').value,
        marks: parseFloat(document.getElementById('marks').value)
    };

    // Validation
    if (student.marks < 0 || student.marks > 100) {
        alert("❌ Performance must be between 0 and 100.");
        return;
    }

    try {
        const response = await fetch(`${API_URL}/add`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(student)
        });

        if (response.ok) {
            loadStudents();
            form.reset();
        } else {
            const msg = await response.text();
            alert('⚠️ ' + msg);
        }
    } catch (err) {
        // Mock add if server offline (Client-side DSA demo)
        if (students.find(s => s.rollNumber === student.rollNumber)) {
            alert('❌ Duplicate ID detected (DSA Check).');
            return;
        }
        students.push({ ...student, grade: calculateGrade(student.marks) });
        renderTable(students);
        form.reset();
    }
});

// 3. DSA Logic: Selection Sort (Manual Implementation)
function sortRecords(type) {
    let n = students.length;
    let data = [...students];

    if (type === 'marks') {
        // Selection Sort O(N^2)
        for (let i = 0; i < n - 1; i++) {
            let maxIdx = i;
            for (let j = i + 1; j < n; j++) {
                if (data[j].marks > data[maxIdx].marks) maxIdx = j;
            }
            [data[i], data[maxIdx]] = [data[maxIdx], data[i]];
        }
    } else {
        // Alphabetical sort
        data.sort((a, b) => a.name.localeCompare(b.name));
    }
    renderTable(data);
}

// 4. DSA Logic: Linear Search
function handleSearch() {
    const query = document.getElementById('search-input').value.toLowerCase();
    const filtered = students.filter(s =>
        s.name.toLowerCase().includes(query) ||
        s.rollNumber.toString().includes(query)
    );
    renderTable(filtered);
}

// UI Helpers
function renderTable(data) {
    tableBody.innerHTML = '';

    // Update Stats
    countTotal.innerText = data.length;
    const avg = data.length > 0
        ? (data.reduce((acc, s) => acc + s.marks, 0) / data.length).toFixed(1)
        : 0;
    avgMarksDisplay.innerText = avg + '%';

    data.forEach(s => {
        const row = document.createElement('tr');
        const gradeClass = s.grade.startsWith('A') ? 'success' : (s.grade === 'F' ? 'danger' : 'warning');

        row.innerHTML = `
            <td><span class="roll-no">#${s.rollNumber}</span></td>
            <td>
                <div style="font-weight: 700; color: white;">${s.name}</div>
                <div style="font-size: 0.7rem; color: var(--text-secondary);">Verified Identity</div>
            </td>
            <td style="font-weight: 600;">${s.marks}%</td>
            <td><span class="badge badge-${gradeClass}"><i class="fas fa-certificate"></i> Grade ${s.grade}</span></td>
            <td>
                <button onclick="deleteStudent(${s.rollNumber})" class="action-btn">
                    <i class="fas fa-trash-can"></i>
                </button>
            </td>
        `;
        tableBody.appendChild(row);
    });
}

function calculateGrade(marks) {
    if (marks >= 90) return "A+";
    if (marks >= 80) return "A";
    if (marks >= 70) return "B";
    if (marks >= 60) return "C";
    if (marks >= 50) return "D";
    return "F";
}

function updateStatus(online) {
    if (online) {
        statusDot.classList.add('online');
        serverMsg.innerText = 'System Live - Core Engine Connected';
    } else {
        statusDot.classList.remove('online');
        serverMsg.innerText = 'Offline Mode - Client Engine Running';
    }
}

async function deleteStudent(roll) {
    if (confirm('Permanently remove this record?')) {
        try {
            const resp = await fetch(`${API_URL}/delete?roll=${roll}`, { method: 'DELETE' });
            if (resp.ok) loadStudents();
        } catch (err) {
            students = students.filter(s => s.rollNumber !== roll);
            renderTable(students);
        }
    }
}

function loadMockData() {
    if (students.length === 0) {
        students = [
            { rollNumber: 101, name: "Saket (Architect)", marks: 98.5, grade: "A+" },
            { rollNumber: 102, name: "Alice Thompson", marks: 84.0, grade: "A" },
            { rollNumber: 103, name: "Marcus Wright", marks: 45.0, grade: "F" }
        ];
    }
    renderTable(students);
}

// Initial Load
loadStudents();
setInterval(async () => {
    try {
        const response = await fetch(`${API_URL}/all`);
        updateStatus(response.ok);
    } catch (e) {
        updateStatus(false);
    }
}, 5000);

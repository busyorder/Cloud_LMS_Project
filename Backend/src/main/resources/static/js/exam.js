let user = JSON.parse(localStorage.getItem("user"));
let allExams = [];
let selectedExamId = null;
let mode = "add";

if (user) {
  const badge = document.getElementById("userRole");
  if (badge) badge.innerText = user.role.toUpperCase();
}

loadExams(); // ONLY this

function loadExams() {
  return fetch("/api/exams")
    .then(res => {
      if (!res.ok) throw new Error("Failed to load exams");
      return res.json();
    })
    .then(data => {
      allExams = data.map(e => ({
        id: e.id,
        title: e.name,
        date: e.date,
        duration: e.duration
      }));
    
    })
    .catch(err => {
      console.error(err);
      alert("Failed to load exams");
    });
}

loadCourses();

function loadCourses() {
  fetch("/api/courses")
    .then(res => res.json())
    .then(data => {
      const select = document.getElementById("courseSelect");
      select.innerHTML = "";

      data.forEach(course => {
        const option = document.createElement("option");
        option.value = course.id;
        option.textContent = course.title;
        select.appendChild(option);
      });
    })
    .catch(err => console.error("Failed to load courses", err));
}

function renderExams() {
  const table = document.getElementById("examTable");
  table.innerHTML = "";

  allExams.forEach(exam => {
    const tr = document.createElement("tr");
    tr.innerHTML = `
      <td>${exam.title}</td>
      <td>${exam.date}</td>
      <td>${exam.duration}</td>
      <td><button onclick="startExam(${exam.id})">Start</button></td>
    `;
    table.appendChild(tr);
  });
}

function startExam(id) {
  alert("Exam Started: " + id);
}

function logout() {
  localStorage.removeItem("user");
  alert("Logged out successfully!");
  window.location.href = "index.html";
}
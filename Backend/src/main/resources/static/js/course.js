// 🔐 SESSION CHECK (NO REDIRECT)
let user = JSON.parse(localStorage.getItem("user"));

if (user) {
  const badge = document.getElementById("userRole");
  if (badge) badge.innerText = user.role.toUpperCase();
}

// 🔹 INPUT REFERENCES
const newTitle = document.getElementById("newTitle");
const newTeacher = document.getElementById("newTeacher");
const newDesc = document.getElementById("newDesc");
const newCategory = document.getElementById("newCategory");
const newDuration = document.getElementById("newDuration");
const newLevel = document.getElementById("newLevel");
const newRating = document.getElementById("newRating");
const newStudents = document.getElementById("newStudents");
const newStartDate = document.getElementById("newStartDate");
const newFile = document.getElementById("newFile");

// 🔹 DEFAULT START DATE = TODAY
if (newStartDate) {
  const today = new Date().toISOString().split("T")[0];
  newStartDate.value = today;
}

// 🔹 SHOW ADD COURSE PANEL (TEACHER ONLY)
const addPanel = document.getElementById("addCoursePanel");
if (addPanel) {
  addPanel.style.display = (user && user.role === "teacher") ? "block" : "none";
}

let allCourses = [];
let selectedCourseId = null;

// 🔹 LOAD COURSES
fetch("/api/courses")
  .then(res => {
    if (!res.ok) throw new Error("Server error");
    return res.json();
  })
  .then(courses => {
    allCourses = courses || [];
    renderCourses();
  })
  .catch(err => {
    console.error("❌ Course Load Error:", err);
    alert("❌ Failed to load courses from server");
  });

// 🔹 RENDER COURSES
function renderCourses() {
  const list = document.getElementById("courseList");
  list.innerHTML = "";

  if (allCourses.length === 0) {
    list.innerHTML =
      "<p style='text-align:center;color:#666;'>No courses available.</p>";
    return;
  }

  allCourses.forEach(course => {
    const card = document.createElement("div");
    card.className = "course-card";

    card.innerHTML = `
      <div class="course-image">${course.category || "Course"}</div>
      <div class="course-content">
        <div class="course-title">${course.title || "Untitled Course"}</div>
        <div class="course-teacher">👨‍🏫 ${course.teacher || "Unknown"}</div>
        <div class="course-desc">
          ${course.description || "No description available."}
        </div>
        <div class="course-actions">
          <button class="details-btn" onclick="viewDetails('${course.id}')">
            Details
          </button>
        </div>
      </div>
    `;

    list.appendChild(card);
  });
}

// 🔹 VIEW DETAILS
function viewDetails(id) {
  const course = allCourses.find(c => String(c.id) === String(id));
  if (!course) {
    alert("Course not found");
    return;
  }

  selectedCourseId = course.id;

  detailTitle.innerText = course.title || "-";
  detailTeacher.innerText = course.teacher || "-";
  detailDesc.innerText = course.description || "-";
  detailCategory.innerText = course.category || "-";
  detailDuration.innerText = course.duration || "-";
  detailLevel.innerText = course.level || "-";
  detailRating.innerText = course.rating || "-";
  detailStudents.innerText = course.students || "-";
  detailStart.innerText = course.startDate || "-";

  const fileSpan = document.getElementById("detailFile");
  const downloadBtn = document.getElementById("downloadBtn");

  if (course.fileUrl) {
    fileSpan.innerText = course.fileUrl.split("/").pop();
    downloadBtn.style.display = "inline-block";
  } else {
    fileSpan.innerText = "No file attached";
    downloadBtn.style.display = "none";
  }

  const teacherActions = document.getElementById("teacherActions");
  teacherActions.style.display =
    (user && user.role === "teacher") ? "block" : "none";

  document.getElementById("courseModal").style.display = "flex";
}

// 🔹 DOWNLOAD FILE
function downloadFile() {
  const course = allCourses.find(c => String(c.id) === String(selectedCourseId));
  if (!course || !course.fileUrl) {
    alert("No file available");
    return;
  }

  const fileKey = course.fileUrl.split("/").pop();
  window.open(`/api/s3/download?key=${fileKey}`);
}

// 🔹 SAVE COURSE
function saveCourse() {

  if (!newTitle.value || !newTeacher.value || !newDesc.value) {
    alert("Please fill Title, Instructor, and Description");
    return;
  }

  if (!newStartDate.value) {
    alert("Please select a Start Date");
    return;
  }

  const course = {
    title: newTitle.value,
    teacher: newTeacher.value,
    description: newDesc.value,
    category: newCategory.value,
    duration: newDuration.value,
    level: newLevel.value,
    rating: newRating.value,
    students: newStudents.value,
    startDate: newStartDate.value
  };

  fetch("/api/courses", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(course)
  })
    .then(res => {
      if (!res.ok) throw new Error("Save failed");
      return res.json();
    })
    .then(saved => {

      if (newFile && newFile.files[0]) {
        uploadCourseFile(saved.id);
      }

      allCourses.push(saved);
      renderCourses();
      alert("Course added successfully!");

      clearForm();
    })
    .catch(err => {
      console.error("❌ Save Course Error:", err.message);
      alert("❌ Failed to save course");
    });
}

// 🔹 FILE UPLOAD (FIXED)
function uploadCourseFile(courseId) {

  if (!newFile || !newFile.files[0]) return;

  if (!user || !user.role) {
    alert("User role missing. Re-login.");
    return;
  }

  const form = new FormData();
  form.append("file", newFile.files[0]);
  form.append("role", user.role);

  fetch("/api/s3/upload", {
    method: "POST",
    body: form
  })
    .then(async res => {
      const text = await res.text();

      if (!res.ok) {
        console.error("❌ Backend upload error:", text);
        throw new Error(text || "Upload failed");
      }

      return text;
    })
    .then(url => {
      return fetch(`/api/courses/${courseId}/attach-file`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ fileUrl: url })
      });
    })
    .then(res => {
      if (!res.ok) throw new Error("Attach failed");
      console.log("📎 File saved & attached");
    })
    .catch(err => {
      console.error("❌ Upload Error:", err.message);
      alert("❌ File upload failed: " + err.message);
    });
}

// 🔹 CLEAR FORM
function clearForm() {
  newTitle.value = "";
  newTeacher.value = "";
  newDesc.value = "";
  newCategory.value = "";
  newDuration.value = "";
  newLevel.value = "";
  newRating.value = "";
  newStudents.value = "";
  newStartDate.value = "";
  if (newFile) newFile.value = "";
}

// 🔹 MODAL CLOSE
function closeModal() {
  document.getElementById("courseModal").style.display = "none";
}


function editCourse() {
  const course = allCourses.find(c => String(c.id) === String(selectedCourseId));
  if (!course) return alert("Course not found");

  // Fill form
  newTitle.value = course.title;
  newTeacher.value = course.teacher;
  newDesc.value = course.description;
  newCategory.value = course.category;
  newDuration.value = course.duration;
  newLevel.value = course.level;
  newRating.value = course.rating;
  newStudents.value = course.students;
  newStartDate.value = course.startDate;

  // Change Save button to Update
  const saveBtn = document.getElementById("saveBtn");
  saveBtn.innerText = "Update Course";
  saveBtn.onclick = updateCourse;

  closeModal();
}

function updateCourse() {

  if (!selectedCourseId) return alert("No course selected");

  const updatedCourse = {
    title: newTitle.value,
    teacher: newTeacher.value,
    description: newDesc.value,
    category: newCategory.value,
    duration: newDuration.value,
    level: newLevel.value,
    rating: newRating.value,
    students: newStudents.value,
    startDate: newStartDate.value
  };

  fetch(`/api/courses/${selectedCourseId}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(updatedCourse)
  })
    .then(res => {
      if (!res.ok) throw new Error("Update failed");
      return res.json();
    })
    .then(data => {

      const index = allCourses.findIndex(c => c.id === selectedCourseId);
      allCourses[index] = data;

      renderCourses();
      alert("Course updated successfully!");

      clearForm();

      const saveBtn = document.getElementById("saveBtn");
      saveBtn.innerText = "Add Course";
      saveBtn.onclick = saveCourse;
    })
    .catch(err => {
      console.error(err);
      alert("Update failed");
    });
}

function deleteCourse() {

  if (!selectedCourseId) return alert("No course selected");

  if (!confirm("Are you sure you want to delete this course?"))
    return;

  fetch(`/api/courses/${selectedCourseId}`, {
    method: "DELETE"
  })
    .then(res => {
      if (!res.ok) throw new Error("Delete failed");

      allCourses = allCourses.filter(c => c.id !== selectedCourseId);

      renderCourses();
      closeModal();
      alert("Course deleted successfully!");
    })
    .catch(err => {
      console.error(err);
      alert("Delete failed");
    });
}

function addLesson() {

  if (!selectedCourseId) return alert("No course selected");

  const lessonTitle = prompt("Enter Lesson Title:");
  if (!lessonTitle) return;

  fetch(`/api/courses/${selectedCourseId}/lessons`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ title: lessonTitle })
  })
    .then(res => {
      if (!res.ok) throw new Error("Lesson add failed");
      return res.json();
    })
    .then(() => {
      alert("Lesson added successfully!");
    })
    .catch(err => {
      console.error(err);
      alert("Failed to add lesson");
    });
}

// 🔹 LOGOUT
function logout() {
  localStorage.removeItem("user");
  alert("Logged out successfully!");
  window.location.href = "index.html";
}

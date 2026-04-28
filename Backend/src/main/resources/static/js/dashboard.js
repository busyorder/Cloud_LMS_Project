// 🔐 PROTECT DASHBOARD ONLY
let user = JSON.parse(localStorage.getItem("user"));

if (!user) {
  alert("Please login first!");
  window.location.href = "index.html";
} else {
  // SHOW USER DETAILS (SAFE CHECKS)
  const nameEl = document.getElementById("userName");
  const emailEl = document.getElementById("userEmail");
  const roleTextEl = document.getElementById("userRoleText");
  const roleProfileEl = document.getElementById("userRoleProfile");
  const roleBadgeEl = document.getElementById("userRole");

  if (nameEl) nameEl.innerText = user.name || "-";
  if (emailEl) emailEl.innerText = user.email || "-";
  if (roleTextEl) roleTextEl.innerText = user.role?.toUpperCase() || "-";
  if (roleProfileEl) roleProfileEl.innerText = user.role?.toUpperCase() || "-";
  if (roleBadgeEl) roleBadgeEl.innerText = user.role?.toUpperCase() || "-";
}

async function loadDashboardCounts() {

  const user = JSON.parse(localStorage.getItem("user"));
  if (!user || !user.token) return;

  try {
    const res = await fetch("http://localhost:8080/api/dashboard/counts", {
      headers: {
        "Authorization": "Bearer " + user.token
      }
    });

    if (!res.ok) throw new Error("Failed to fetch counts");

    const data = await res.json();

    document.getElementById("courseCount").innerText =
      data.courses ?? 0;

    document.getElementById("examCount").innerText =
      data.exams ?? 0;

  } catch (err) {
    console.error("Dashboard count error:", err.message);
  }
}

loadDashboardCounts();

document.addEventListener("DOMContentLoaded", () => {

  const user = JSON.parse(localStorage.getItem("user"));
  if (!user) return;

  document.getElementById("userName").innerText = user.name;
  document.getElementById("userEmail").innerText = user.email;
  document.getElementById("userRoleText").innerText = user.role;
  document.getElementById("userRoleProfile").innerText = user.role;

  // 🔹 FETCH COUNTS
  fetch("/api/dashboard/counts")
    .then(res => {
      if (!res.ok) throw new Error("Failed to load counts");
      return res.json();
    })
    .then(data => {
      document.getElementById("courseCount").innerText = data.courses;
      document.getElementById("examCount").innerText = data.exams;
    })
    .catch(err => {
      console.error("Count load error:", err);
      document.getElementById("courseCount").innerText = "0";
      document.getElementById("examCount").innerText = "0";
    });

});

// 🔓 LOGOUT FUNCTION
function logout() {
  localStorage.removeItem("user");
  alert("Logged out successfully!");
  window.location.href = "index.html";
}

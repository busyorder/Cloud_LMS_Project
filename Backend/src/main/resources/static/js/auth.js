// 🔹 REGISTER FUNCTION (Backend Connected)
function register() {

  let name = document.getElementById("regName").value;
  let email = document.getElementById("regEmail").value;
  let password = document.getElementById("regPassword").value;
  let role = document.getElementById("regRole").value;

  if (name === "" || email === "" || password === "") {
    document.getElementById("registerMsg").innerText = "Please fill all fields";
    return;
  }

  let user = { name, email, password, role };

  fetch("http://localhost:8080/api/auth/register", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(user)
  })
  .then(res => res.text())
  .then(data => {
    if (data === "SUCCESS") {
      document.getElementById("registerMsg").innerText =
        "🎉 Registration Successful! Please login.";
      setTimeout(showLogin, 1500);
    } else {
      document.getElementById("registerMsg").innerText =
        "❌ Registration Failed (User may already exist)";
    }
  })
  .catch(err => {
    document.getElementById("registerMsg").innerText = "❌ Server Error";
  });
}



// 🔹 LOGIN FUNCTION (Backend Connected)
function login() {

  let email = document.getElementById("loginEmail").value;
  let password = document.getElementById("loginPassword").value;

  if (email === "" || password === "") {
    document.getElementById("loginMsg").innerText = "Please enter all fields";
    return;
  }

  fetch("http://localhost:8080/api/auth/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ email, password })
  })
  .then(res => res.json())
  .then(user => {

    if (user && user.id) {
      localStorage.setItem("user", JSON.stringify(user));
      window.location.href = "dashboard.html";
    } else {
      document.getElementById("loginMsg").innerText =
        "Invalid Email or Password";
    }
  })
  .catch(err => {
    document.getElementById("loginMsg").innerText = "Server Error";
  });
}

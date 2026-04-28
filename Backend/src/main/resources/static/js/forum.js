const user = JSON.parse(localStorage.getItem("user"));
if (!user) {
  window.location.href = "login.html";
}

// 🔹 LOAD QUESTIONS
fetch("/api/forum")
  .then(res => res.json())
  .then(list => {

    const forum = document.getElementById("forumList");
    forum.innerHTML = "";

    list.forEach(q => {
      const div = document.createElement("div");
      div.className = "card";
      div.innerHTML = `<strong>${q.userName}:</strong> ${q.question}`;
      forum.appendChild(div);
    });

  });

// 🔹 POST QUESTION
function postQuestion() {

  const q = document.getElementById("question").value;
  if (!q) return;

  fetch("/api/forum", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify({
      userId: user.id,
      question: q
    })
  })
  .then(res => res.json())
  .then(data => {

    const div = document.createElement("div");
    div.className = "card";
    div.innerHTML = `<strong>You:</strong> ${q}`;
    document.getElementById("forumList").appendChild(div);

    document.getElementById("question").value = "";
  });
}

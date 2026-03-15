const API_BASE = "http://localhost:8080/api";

function getUser() {
  const user = localStorage.getItem("phonepay_user");
  return user ? JSON.parse(user) : null;
}

function setUser(user) {
  localStorage.setItem("phonepay_user", JSON.stringify(user));
}

function logout() {
  localStorage.removeItem("phonepay_user");
  window.location.href = "login.html";
}

function requireLogin() {
  const user = getUser();
  if (!user) {
    window.location.href = "login.html";
    return null;
  }
  return user;
}

function showAlert(id, message, type = "error") {
  const el = document.getElementById(id);
  el.textContent = message;
  el.className = `alert alert-${type}`;
  el.style.display = "block";
  setTimeout(() => { el.style.display = "none"; }, 4000);
}

async function apiCall(endpoint, method = "GET", body = null) {
  const options = {
    method,
    headers: { "Content-Type": "application/json" },
  };
  if (body) options.body = JSON.stringify(body);
  const res = await fetch(API_BASE + endpoint, options);
  return await res.json();
}

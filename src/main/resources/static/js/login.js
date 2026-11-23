const loginForm = document.getElementById("loginForm");
const loginMessage = document.getElementById("loginMessage");

loginForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const username =
        document.getElementById("username").value.trim();

    const password =
        document.getElementById("password").value;

    loginMessage.textContent = "Logging in...";
    loginMessage.className = "message";

    try {

        const response = await fetch("/auth/login", {
            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                username: username,
                password: password
            })
        });

        if (!response.ok) {
            throw new Error("Invalid username or password");
        }

        const data = await response.json();

        localStorage.setItem("token", data.token);
        localStorage.setItem("username", data.username);
        localStorage.setItem("role", data.role);

        loginMessage.textContent = "Login successful!";
        loginMessage.className = "message success";

        setTimeout(() => {

            if (data.role === "EMPLOYEE") {
                window.location.href = "products.html";
            } else {
                window.location.href = "dashboard.html";
            }

        }, 500);

    } catch (error) {

        loginMessage.textContent = error.message;
        loginMessage.className = "message error";
    }
});
const API_BASE = "";

function getToken() {
    return localStorage.getItem("token");
}

function getUsername() {
    return localStorage.getItem("username") || "";
}

function getRole() {
    return localStorage.getItem("role") || "";
}

function logout() {

    localStorage.removeItem("token");
    localStorage.removeItem("username");
    localStorage.removeItem("role");

    window.location.href = "login.html";
}

async function apiFetch(url, options = {}) {

    const token = getToken();

    const headers = {
        ...(options.headers || {})
    };

    if (token) {
        headers["Authorization"] = `Bearer ${token}`;
    }

    if (options.body &&
        typeof options.body === "string") {

        headers["Content-Type"] =
            headers["Content-Type"] || "application/json";
    }

    const response = await fetch(
        API_BASE + url,
        {
            ...options,
            headers: headers
        }
    );

    if (response.status === 401) {

        logout();

        throw new Error("Session expired. Please login again.");
    }

    if (response.status === 403) {

        throw new Error(
            "You do not have permission to access this page."
        );
    }

    return response;
}

function formatCurrency(value) {

    const amount = Number(value || 0);

    return "₹" + amount.toLocaleString("en-IN", {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });
}

function showMessage(elementId, message, type = "") {

    const element = document.getElementById(elementId);

    if (!element) {
        return;
    }

    element.textContent = message;
    element.className = "message " + type;
}

function escapeHtml(value) {

    if (value === null ||
        value === undefined) {
        return "";
    }

    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#039;");
}

function renderTable(containerId, data) {

    const container =
        document.getElementById(containerId);

    if (!container) {
        return;
    }

    if (!Array.isArray(data) || data.length === 0) {

        container.innerHTML =
            `<div class="empty-state">No records found.</div>`;

        return;
    }

    const columns = Object.keys(data[0]);

    let html = `
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
    `;

    columns.forEach(column => {

        html += `
            <th>${escapeHtml(column)}</th>
        `;

    });

    html += `
                    </tr>
                </thead>
                <tbody>
    `;

    data.forEach(row => {

        html += "<tr>";

        columns.forEach(column => {

            let value = row[column];

            if (value !== null &&
                typeof value === "object") {

                value = JSON.stringify(value);
            }

            html += `
                <td>${escapeHtml(value)}</td>
            `;
        });

        html += "</tr>";
    });

    html += `
                </tbody>
            </table>
        </div>
    `;

    container.innerHTML = html;
}

async function loadJson(url) {

    const response = await apiFetch(url);

    if (!response.ok) {

        let message = "Request failed";

        try {
            const errorData = await response.json();
            message = errorData.message || message;
        } catch (error) {
            // Ignore JSON parsing error
        }

        throw new Error(message);
    }

    return response.json();
}

document.addEventListener("DOMContentLoaded", function () {

    const token = getToken();

    // Login page does not use common.js.
    if (!token) {
        window.location.href = "login.html";
        return;
    }

    const usernameElement =
        document.getElementById("loggedUsername");

    const roleElement =
        document.getElementById("loggedRole");

    if (usernameElement) {
        usernameElement.textContent = getUsername();
    }

    if (roleElement) {
        roleElement.textContent = getRole();
    }

    // Hide dashboard from employee
    if (getRole() === "EMPLOYEE") {

        document
            .querySelectorAll(".dashboard-link")
            .forEach(link => {
                link.style.display = "none";
            });
    }
});
function login() {

    const username = document.getElementById("loginUsername").value.trim();
    const password = document.getElementById("loginPassword").value;

    if (username === "") {
        console.log("Username is required");
        return;
    }

    if (password.trim() === "") {
        console.log("Password is required");
        return;
    }

    console.log(`Login clicked. Username: ${username}, Password: ${password}`);
}


function register() {

    const name = document.getElementById("registerName").value.trim();
    const email = document.getElementById("registerEmail").value.trim();
    const username = document.getElementById("registerUsername").value.trim();
    const password = document.getElementById("registerPassword").value;

    // Check mandatory fields
    if (
        name === "" ||
        email === "" ||
        username === "" ||
        password.trim() === ""
    ) {
        console.log("All fields are required");
        return;
    }

    // Validate email
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailRegex.test(email)) {
        console.log("Enter a valid email address");
        return;
    }

    // Validate username
    const usernameRegex = /^[a-zA-Z0-9]+$/;

    if (!usernameRegex.test(username)) {
        console.log("Username must not contain special characters");
        return;
    }

    // Validate password length
    if (password.length < 8) {
        console.log("Password must contain at least 8 characters");
        return;
    }

    // Validate uppercase letter
    if (!/[A-Z]/.test(password)) {
        console.log("Password must contain at least one uppercase letter");
        return;
    }

    // Validate number
    if (!/[0-9]/.test(password)) {
        console.log("Password must contain at least one number");
        return;
    }

    console.log(`Register clicked. Name: ${name}, Email: ${email}, Username: ${username}, Password: ${password}`);
}


// Export functions for Jest
if (typeof module !== "undefined") {
    module.exports = {
        login,
        register
    };
}
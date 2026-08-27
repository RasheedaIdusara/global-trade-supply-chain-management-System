document
    .getElementById("loginForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();

        const email =
            document.getElementById("username").value.trim();

        const password =
            document.getElementById("password").value;


        // ==============================
        // Basic Validation
        // ==============================

        if (!email || !password) {

            alert("Please enter your email and password.");

            return;
        }


        try {

            // ==============================
            // Login Request
            // ==============================


            const response = await fetch(

                "/global-trade-web/api/auth/login",
                {
                    method: "POST",

                    headers: {
                        "Content-Type": "application/json"
                    },

                    body: JSON.stringify({
                        email: email,
                        password: password
                    })
                }
            );


            const result = await response.json();

            console.log("Login Response:", result);


            // ==============================
            // Login Success
            // ==============================

            if (response.ok && result.success) {

                alert("Login successful! Welcome to GlobalTrade.");

                window.location.href = result.redirectUrl;

                return;
            }

            alert(
                result.message ||
                "Invalid email or password."
            );


        } catch (error) {

            console.error("Login Error:", error);

            alert(
                "Unable to connect to the server. Please try again."
            );
        }

    });

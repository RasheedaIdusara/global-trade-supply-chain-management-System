async function logout() {

    try {

        const response = await fetch(
            "/global-trade-web/api/auth/logout",
            {
                method: "POST",
                credentials: "include"
            }
        );

        if (response.ok) {

            window.location.href =
                "/global-trade-web/index.jsp";

        } else {

            console.error("Logout failed");

        }

    } catch (error) {

        console.error("Logout error:", error);

        window.location.href =
            "/global-trade-web/index.jsp";
    }
}
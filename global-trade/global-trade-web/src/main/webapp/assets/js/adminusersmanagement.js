async function handleUserRegistration(event) {

    event.preventDefault();

    const firstName =
        document.getElementById("regFirstName").value.trim();

    const lastName =
        document.getElementById("regLastName").value.trim();

    const email =
        document.getElementById("regEmail").value.trim();

    const mobileNumber =
        document.getElementById("regMobileNumber").value.trim();

    const password =
        document.getElementById("regPassword").value;

    const roleId =
        document.getElementById("regRole").value;


    // Validate role
    if (!roleId) {

        alert("Please select a role.");

        return;
    }


    // Create request body
    const userData = {

        firstName: firstName,

        lastName: lastName,

        email: email,

        password: password,

        mobileNumber: mobileNumber,

        roleId: Number(roleId)
    };


    try {

        const response = await fetch(
            `/global-trade-web/api/auth/register`,
            {
                method: "POST",

                credentials: "include",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(userData)
            }
        );


        const result = await response.text();


        if (response.ok) {

            alert("User registered successfully!");

            toggleRegisterModal(false);

            document
                .getElementById("registerUserForm")
                .reset();

            loadUsers();
            loadUserStats();

        } else {

            alert("Registration failed: " + result);
        }


    } catch (error) {

        console.error("Registration Error:", error);

        alert(
            "Unable to connect to the server. Please try again."
        );
    }
}

//loadroles Start
async function loadRoles() {

    const roleSelect =
        document.getElementById("regRole");

    try {

        const response = await fetch(
            "/global-trade-web/api/auth/roles",{
                credentials: "include"
            }
        );

        if (!response.ok) {
            throw new Error("Failed to load roles");
        }

        const roles = await response.json();


        roleSelect.innerHTML = `
            <option value="">
                Select a role
            </option>
        `;


        roles.forEach(role => {

            const option =
                document.createElement("option");

            option.value = role.id;

            option.textContent =
                formatRoleName(role.role);

            roleSelect.appendChild(option);
        });


    } catch (error) {

        console.error("Role loading error:", error);

        roleSelect.innerHTML = `
            <option value="">
                Unable to load roles
            </option>
        `;
    }
}

function formatRoleName(role) {

    return role
        .toLowerCase()
        .split("_")
        .map(word =>
            word.charAt(0).toUpperCase() + word.slice(1)
        )
        .join(" ");
}



//loadRoles end

//load users start

async function loadUsers() {

    const tableBody =
        document.getElementById("userTableBody");

    tableBody.innerHTML = `
        <tr>
            <td colspan="6"
                class="px-6 py-8 text-center text-sm text-slate-400">

                Loading users...

            </td>
        </tr>
    `;

    try {

        const response = await fetch(
            "/global-trade-web/api/auth/users",{
                credentials: "include"

            }
        );

        if (!response.ok) {
            throw new Error("Failed to load users");
        }

        const users = await response.json();

        tableBody.innerHTML = "";

        if (users.length === 0) {

            tableBody.innerHTML = `
                <tr>
                    <td colspan="6"
                        class="px-6 py-8 text-center text-sm text-slate-400">

                        No users registered yet.

                    </td>
                </tr>
            `;

            return;
        }

        users.forEach(user => {

            const row =
                document.createElement("tr");

            row.className =
                "user-row hover:bg-slate-50 transition";


            const fullName =
                `${user.firstName} ${user.lastName}`;

            const initials =
                getInitials(
                    user.firstName,
                    user.lastName
                );


            row.innerHTML = `

                <!-- USER -->

                <td class="px-6 py-4">

                    <div class="flex items-center gap-3">

                        <div class="w-9 h-9 rounded-lg
                                    bg-blue-100
                                    text-brand-700
                                    flex items-center justify-center
                                    font-bold text-xs">

                            ${initials}

                        </div>

                        <div>

                            <p class="font-semibold text-sm
                                      text-slate-900">

                                ${fullName}

                            </p>

                            <p class="text-[11px] text-slate-400">

                                USR-${String(user.id).padStart(3, "0")}

                            </p>

                        </div>

                    </div>

                </td>


                <!-- EMAIL -->

                <td class="px-6 py-4
                           text-xs text-slate-500">

                    ${user.email}

                </td>


                <!-- ROLE -->

                <td class="px-6 py-4">

                    <span class="px-2.5 py-1
                                 rounded-lg
                                 bg-blue-50
                                 text-blue-700
                                 border border-blue-200
                                 text-[10px]
                                 font-bold">

                        ${formatRoleName(user.role)}

                    </span>

                </td>


                <!-- STATUS -->

                <td class="px-6 py-4">

                    ${createStatusBadge(user.userStatus)}

                </td>


                <!-- CREATED -->

                <td class="px-6 py-4
                           text-xs text-slate-400">

                    ${formatDate(user.createdAt)}

                </td>


                <!-- ACTION -->

                <td class="px-6 py-4 text-center">

                    <button
                        onclick="openStatusChangeModal(
                            '${user.id}',
                            '${fullName}',
                            '${user.userStatus}'
                        )"
                        class="px-3 py-2
                               rounded-lg
                               bg-slate-100
                               hover:bg-slate-200
                               text-slate-700
                               text-xs font-semibold
                               transition">

                        <i class="fa-solid fa-user-pen mr-1"></i>

                        Change Status

                    </button>

                </td>

            `;

            tableBody.appendChild(row);

        });

    } catch (error) {

        console.error(error);

        tableBody.innerHTML = `
            <tr>
                <td colspan="6"
                    class="px-6 py-8
                           text-center
                           text-sm
                           text-rose-500">

                    Failed to load users.

                </td>
            </tr>
        `;
    }
}

function getInitials(firstName, lastName) {

    return (
        (firstName?.charAt(0) || "") +
        (lastName?.charAt(0) || "")
    ).toUpperCase();
}

function formatRoleName(role) {

    return role
        .toLowerCase()
        .split("_")
        .map(word =>
            word.charAt(0).toUpperCase() +
            word.slice(1)
        )
        .join(" ");
}

function createStatusBadge(status) {

    if (status === "ACTIVE") {

        return `
            <span class="inline-flex items-center gap-2
                         px-2.5 py-1
                         rounded-full
                         bg-emerald-50
                         text-emerald-700
                         text-[10px]
                         font-bold">

                <span class="w-1.5 h-1.5
                             rounded-full
                             bg-emerald-500"></span>

                ACTIVE

            </span>
        `;
    }


    if (status === "SUSPENDED") {

        return `
            <span class="inline-flex items-center gap-2
                         px-2.5 py-1
                         rounded-full
                         bg-amber-50
                         text-amber-700
                         text-[10px]
                         font-bold">

                <span class="w-1.5 h-1.5
                             rounded-full
                             bg-amber-500"></span>

                SUSPENDED

            </span>
        `;
    }


    return `
        <span class="inline-flex items-center gap-2
                     px-2.5 py-1
                     rounded-full
                     bg-rose-50
                     text-rose-700
                     text-[10px]
                     font-bold">

            <span class="w-1.5 h-1.5
                         rounded-full
                         bg-rose-500"></span>

            INACTIVE

        </span>
    `;
}

function formatDate(date) {

    if (!date) {
        return "-";
    }

    return new Date(date).toLocaleDateString(
        "en-GB",
        {
            day: "2-digit",
            month: "short",
            year: "numeric"
        }
    );
}



//load users End

async function loadUserStats() {

    try {

        const response = await fetch(
            "/global-trade-web/api/auth/users/stats",{
                credentials: "include"
            }
        );

        if (!response.ok) {
            throw new Error("Failed to load user statistics");
        }

        const stats = await response.json();


        document.getElementById("totalUsers").textContent =
            stats.totalUsers;

        document.getElementById("activeUsers").textContent =
            stats.activeUsers;

        document.getElementById("inactiveUsers").textContent =
            stats.inactiveUsers;


    } catch (error) {

        console.error("User stats loading error:", error);

        document.getElementById("totalUsers").textContent = "-";
        document.getElementById("activeUsers").textContent = "-";
        document.getElementById("inactiveUsers").textContent = "-";
    }
}

document.addEventListener("DOMContentLoaded", () => {

    loadRoles();
    loadUsers();
    loadUserStats()

});

async function saveStatusChange() {

    const selectedStatus =
        document.getElementById("newStatusSelect").value;

    if (!activeUserId) {

        alert("No user selected.");

        return;
    }

    try {

        const response = await fetch(
            `/global-trade-web/api/auth/users/${activeUserId}/status?status=${selectedStatus}`,
            {
                method: "PUT",
                credentials: "include"
            }
        );

        const result = await response.text();


        if (!response.ok) {

            throw new Error(result || "Failed to update user status");
        }


        alert(
            "User status changed to " +
            selectedStatus +
            " successfully."
        );


        // Close modal
        toggleStatusModal(false);


        // Reload users from database
        loadUsers();

        loadUserStats();


    } catch (error) {

        console.error("Status update error:", error);

        alert(
            "Failed to update user status: " +
            error.message
        );
    }
}


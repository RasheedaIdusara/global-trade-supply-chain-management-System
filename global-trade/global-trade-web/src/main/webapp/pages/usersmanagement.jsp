<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>GlobalTrade - User Management</title>

    <script src="https://cdn.tailwindcss.com"></script>

    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        brand: {
                            50: '#f0f7ff',
                            100: '#e0effe',
                            500: '#0284c7',
                            600: '#0284c7',
                            700: '#0369a1',
                            800: '#075985',
                            900: '#0c4a6e'
                        }
                    }
                }
            }
        }
    </script>
</head>

<body class="bg-slate-50 min-h-screen text-slate-800">

<!-- ========================================================= -->
<!-- TOP NAVBAR -->
<!-- ========================================================= -->

<header class="bg-white border-b border-slate-200 sticky top-0 z-40">

    <div class="max-w-7xl mx-auto px-6 py-4">

        <div class="flex items-center justify-between">

            <!-- LEFT -->
            <div class="flex items-center gap-4">

                <a href="admin-dashboard.jsp"
                   class="w-10 h-10 flex items-center justify-center
                          rounded-xl border border-slate-200
                          text-slate-500 hover:text-brand-600
                          hover:bg-brand-50 transition">

                    <i class="fa-solid fa-arrow-left"></i>

                </a>

                <div>

                    <h1 class="text-lg font-bold text-slate-900">
                        User Management
                    </h1>

                    <p class="text-xs text-slate-500">
                        Manage system accounts and access status
                    </p>

                </div>

            </div>


            <!-- RIGHT -->
            <div class="flex items-center gap-3">

                <span class="hidden sm:flex items-center gap-2
                             px-3 py-2 rounded-lg
                             bg-emerald-50 text-emerald-700
                             text-xs font-semibold">

                    <span class="w-2 h-2 rounded-full bg-emerald-500"></span>

                    Admin

                </span>

                <a href="admin-dashboard.jsp"
                   class="hidden sm:flex items-center gap-2
                          px-4 py-2.5 rounded-xl
                          bg-slate-100 hover:bg-slate-200
                          text-slate-700 text-xs font-semibold transition">

                    <i class="fa-solid fa-gauge-high"></i>

                    Dashboard

                </a>

            </div>

        </div>

    </div>

</header>


<!-- ========================================================= -->
<!-- MAIN CONTENT -->
<!-- ========================================================= -->

<main class="max-w-7xl mx-auto px-6 py-8">

    <!-- PAGE HEADER -->

    <div class="flex flex-col lg:flex-row
                lg:items-center lg:justify-between
                gap-5 mb-7">

        <div>

            <div class="flex items-center gap-2 text-xs text-slate-400 mb-2">

                <a href="admin-dashboard.jsp"
                   class="hover:text-brand-600 transition">

                    Dashboard

                </a>

                <i class="fa-solid fa-chevron-right text-[9px]"></i>

                <span class="text-slate-600">
                    User Management
                </span>

            </div>

            <h2 class="text-2xl font-bold text-slate-900">
                System Users
            </h2>

            <p class="text-sm text-slate-500 mt-1">
                Register system users and control their account access.
            </p>

        </div>


        <!-- REGISTER BUTTON -->

        <button onclick="toggleRegisterModal(true)"
                class="flex items-center justify-center gap-2
                       bg-gradient-to-r from-brand-600 to-blue-600
                       hover:from-brand-700 hover:to-blue-700
                       text-white font-semibold
                       px-5 py-3 rounded-xl
                       shadow-lg shadow-brand-500/20
                       text-sm transition">

            <i class="fa-solid fa-user-plus"></i>

            Register New User

        </button>

    </div>


    <!-- ===================================================== -->
    <!-- SUMMARY CARDS -->
    <!-- ===================================================== -->

    <div class="grid grid-cols-1 sm:grid-cols-3 gap-4 mb-6">

        <!-- TOTAL -->

        <div class="bg-white rounded-2xl
                    border border-slate-200
                    p-5 shadow-sm">

            <div class="flex items-center justify-between">

                <div>

                    <p class="text-xs font-semibold
                              uppercase tracking-wide
                              text-slate-400">

                        Total Users

                    </p>

                    <p id="totalUsers"
                       class="text-2xl font-bold text-slate-900 mt-2">

                        4

                    </p>

                </div>

                <div class="w-11 h-11 rounded-xl
                            bg-blue-50 text-brand-600
                            flex items-center justify-center">

                    <i class="fa-solid fa-users"></i>

                </div>

            </div>

        </div>


        <!-- ACTIVE -->

        <div class="bg-white rounded-2xl
                    border border-slate-200
                    p-5 shadow-sm">

            <div class="flex items-center justify-between">

                <div>

                    <p class="text-xs font-semibold
                              uppercase tracking-wide
                              text-slate-400">

                        Active Accounts

                    </p>

                    <p id="activeUsers"
                       class="text-2xl font-bold text-slate-900 mt-2">

                        3

                    </p>

                </div>

                <div class="w-11 h-11 rounded-xl
                            bg-emerald-50 text-emerald-600
                            flex items-center justify-center">

                    <i class="fa-solid fa-user-check"></i>

                </div>

            </div>

        </div>


        <!-- INACTIVE -->

        <div class="bg-white rounded-2xl
                    border border-slate-200
                    p-5 shadow-sm">

            <div class="flex items-center justify-between">

                <div>

                    <p class="text-xs font-semibold
                              uppercase tracking-wide
                              text-slate-400">

                        Inactive Accounts

                    </p>

                    <p id="inactiveUsers"
                       class="text-2xl font-bold text-slate-900 mt-2">

                        1

                    </p>

                </div>

                <div class="w-11 h-11 rounded-xl
                            bg-rose-50 text-rose-600
                            flex items-center justify-center">

                    <i class="fa-solid fa-user-xmark"></i>

                </div>

            </div>

        </div>

    </div>


    <!-- ===================================================== -->
    <!-- USERS TABLE -->
    <!-- ===================================================== -->

    <section class="bg-white rounded-2xl
                    border border-slate-200
                    shadow-sm overflow-hidden">

        <!-- TABLE HEADER -->

        <div class="p-5 border-b border-slate-100
                    flex flex-col sm:flex-row
                    sm:items-center
                    sm:justify-between gap-4">

            <div>

                <h3 class="font-bold text-slate-900">
                    Registered Users
                </h3>

                <p class="text-xs text-slate-400 mt-1">
                    System accounts currently registered.
                </p>

            </div>


            <!-- SEARCH -->

            <div class="relative">

                <i class="fa-solid fa-magnifying-glass
                          absolute left-3 top-1/2
                          -translate-y-1/2
                          text-slate-400 text-xs"></i>

                <input type="text"
                       id="searchInput"
                       onkeyup="searchUsers()"
                       placeholder="Search users..."
                       class="w-full sm:w-64
                              bg-slate-50
                              border border-slate-200
                              rounded-xl
                              pl-9 pr-4 py-2.5
                              text-xs
                              outline-none
                              focus:bg-white
                              focus:border-brand-500
                              transition">

            </div>

        </div>


        <!-- TABLE -->

        <div class="overflow-x-auto">

            <table class="w-full text-left">

                <thead class="bg-slate-50
                              border-b border-slate-100">

                <tr>

                    <th class="px-6 py-4
                               text-[10px]
                               uppercase tracking-wider
                               font-bold text-slate-500">

                        User

                    </th>

                    <th class="px-6 py-4
                               text-[10px]
                               uppercase tracking-wider
                               font-bold text-slate-500">

                        Email

                    </th>

                    <th class="px-6 py-4
                               text-[10px]
                               uppercase tracking-wider
                               font-bold text-slate-500">

                        Role

                    </th>

                    <th class="px-6 py-4
                               text-[10px]
                               uppercase tracking-wider
                               font-bold text-slate-500">

                        Status

                    </th>

                    <th class="px-6 py-4
                               text-[10px]
                               uppercase tracking-wider
                               font-bold text-slate-500">

                        Created

                    </th>

                    <th class="px-6 py-4
                               text-[10px]
                               uppercase tracking-wider
                               font-bold text-slate-500 text-center">

                        Action

                    </th>

                </tr>

                </thead>


                <tbody id="userTableBody"
                       class="divide-y divide-slate-100">

                <!-- USER 1 -->

                <tr class="user-row hover:bg-slate-50 transition">

                    <td class="px-6 py-4">

                        <div class="flex items-center gap-3">

                            <div class="w-9 h-9 rounded-lg
                                        bg-blue-100
                                        text-brand-700
                                        flex items-center justify-center
                                        font-bold text-xs">

                                JD

                            </div>

                            <div>

                                <p class="font-semibold text-sm
                                          text-slate-900">

                                    john.doe

                                </p>

                                <p class="text-[11px] text-slate-400">

                                    USR-001

                                </p>

                            </div>

                        </div>

                    </td>


                    <td class="px-6 py-4 text-xs text-slate-500">

                        john.doe@globaltrade.com

                    </td>


                    <td class="px-6 py-4">

                        <span class="px-2.5 py-1
                                     rounded-lg
                                     bg-blue-50
                                     text-blue-700
                                     border border-blue-200
                                     text-[10px]
                                     font-bold">

                            LOGISTICS_COORDINATOR

                        </span>

                    </td>


                    <td class="px-6 py-4">

                        <span class="inline-flex items-center gap-2
                                     px-2.5 py-1
                                     rounded-full
                                     bg-emerald-50
                                     text-emerald-700
                                     text-[10px]
                                     font-bold">

                            <span class="w-1.5 h-1.5
                                         rounded-full bg-emerald-500"></span>

                            ACTIVE

                        </span>

                    </td>


                    <td class="px-6 py-4
                               text-xs text-slate-400">

                        01 Aug 2026

                    </td>


                    <td class="px-6 py-4 text-center">

                        <button
                                onclick="openStatusChangeModal('USR-001','john.doe','ACTIVE')"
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

                </tr>


                <!-- USER 2 -->

                <tr class="user-row hover:bg-slate-50 transition">

                    <td class="px-6 py-4">

                        <div class="flex items-center gap-3">

                            <div class="w-9 h-9 rounded-lg
                                        bg-purple-100
                                        text-purple-700
                                        flex items-center justify-center
                                        font-bold text-xs">

                                SC

                            </div>

                            <div>

                                <p class="font-semibold text-sm
                                          text-slate-900">

                                    sarah.customs

                                </p>

                                <p class="text-[11px] text-slate-400">

                                    USR-002

                                </p>

                            </div>

                        </div>

                    </td>


                    <td class="px-6 py-4 text-xs text-slate-500">

                        sarah@globaltrade.com

                    </td>


                    <td class="px-6 py-4">

                        <span class="px-2.5 py-1
                                     rounded-lg
                                     bg-purple-50
                                     text-purple-700
                                     border border-purple-200
                                     text-[10px]
                                     font-bold">

                            CUSTOMS_AGENT

                        </span>

                    </td>


                    <td class="px-6 py-4">

                        <span class="inline-flex items-center gap-2
                                     px-2.5 py-1
                                     rounded-full
                                     bg-emerald-50
                                     text-emerald-700
                                     text-[10px]
                                     font-bold">

                            <span class="w-1.5 h-1.5
                                         rounded-full bg-emerald-500"></span>

                            ACTIVE

                        </span>

                    </td>


                    <td class="px-6 py-4
                               text-xs text-slate-400">

                        10 Aug 2026

                    </td>


                    <td class="px-6 py-4 text-center">

                        <button
                                onclick="openStatusChangeModal('USR-002','sarah.customs','ACTIVE')"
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

                </tr>


                <!-- USER 3 -->

                <tr class="user-row hover:bg-slate-50 transition">

                    <td class="px-6 py-4">

                        <div class="flex items-center gap-3">

                            <div class="w-9 h-9 rounded-lg
                                        bg-amber-100
                                        text-amber-700
                                        flex items-center justify-center
                                        font-bold text-xs">

                                WM

                            </div>

                            <div>

                                <p class="font-semibold text-sm
                                          text-slate-900">

                                    warehouse01

                                </p>

                                <p class="text-[11px] text-slate-400">

                                    USR-003

                                </p>

                            </div>

                        </div>

                    </td>


                    <td class="px-6 py-4 text-xs text-slate-500">

                        warehouse@globaltrade.com

                    </td>


                    <td class="px-6 py-4">

                        <span class="px-2.5 py-1
                                     rounded-lg
                                     bg-amber-50
                                     text-amber-700
                                     border border-amber-200
                                     text-[10px]
                                     font-bold">

                            WAREHOUSE_MANAGER

                        </span>

                    </td>


                    <td class="px-6 py-4">

                        <span class="inline-flex items-center gap-2
                                     px-2.5 py-1
                                     rounded-full
                                     bg-rose-50
                                     text-rose-700
                                     text-[10px]
                                     font-bold">

                            <span class="w-1.5 h-1.5
                                         rounded-full bg-rose-500"></span>

                            INACTIVE

                        </span>

                    </td>


                    <td class="px-6 py-4
                               text-xs text-slate-400">

                        15 Aug 2026

                    </td>


                    <td class="px-6 py-4 text-center">

                        <button
                                onclick="openStatusChangeModal('USR-003','warehouse01','INACTIVE')"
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

                </tr>

                </tbody>

            </table>

        </div>

    </section>

</main>


<!-- ========================================================= -->
<!-- REGISTER USER MODAL -->
<!-- ========================================================= -->

<div id="registerModal"
     class="fixed inset-0 z-50 hidden
            bg-slate-900/50 backdrop-blur-sm
            items-center justify-center p-4">

    <div class="bg-white rounded-2xl
                shadow-2xl
                w-full max-w-lg
                overflow-hidden">

        <!-- HEADER -->

        <div class="px-6 py-5
                    border-b border-slate-100
                    flex items-center justify-between">

            <div>

                <h3 class="font-bold text-slate-900">
                    Register New User
                </h3>

                <p class="text-xs text-slate-400 mt-1">
                    Create a system account and assign a role.
                </p>

            </div>

            <button onclick="toggleRegisterModal(false)"
                    class="w-9 h-9 rounded-lg
                           hover:bg-slate-100
                           text-slate-400
                           transition">

                <i class="fa-solid fa-xmark"></i>

            </button>

        </div>


        <!-- FORM -->

        <form id="registerUserForm"
              onsubmit="handleUserRegistration(event)"
              class="p-6 space-y-4">


            <!-- USERNAME -->

            <div>

                <label class="block text-xs
                              font-bold text-slate-700 mb-1.5">

                    Username

                </label>

                <input type="text"
                       id="regUsername"
                       required
                       placeholder="e.g. alex.warehouse"
                       class="w-full bg-slate-50
                              border border-slate-200
                              rounded-xl px-4 py-3
                              text-sm
                              outline-none
                              focus:bg-white
                              focus:border-brand-500
                              transition">

            </div>


            <!-- EMAIL -->

            <div>

                <label class="block text-xs
                              font-bold text-slate-700 mb-1.5">

                    Email Address

                </label>

                <input type="email"
                       id="regEmail"
                       required
                       placeholder="alex@globaltrade.com"
                       class="w-full bg-slate-50
                              border border-slate-200
                              rounded-xl px-4 py-3
                              text-sm
                              outline-none
                              focus:bg-white
                              focus:border-brand-500
                              transition">

            </div>


            <!-- PASSWORD -->

            <div>

                <label class="block text-xs
                              font-bold text-slate-700 mb-1.5">

                    Initial Password

                </label>

                <input type="password"
                       id="regPassword"
                       required
                       minlength="8"
                       placeholder="Minimum 8 characters"
                       class="w-full bg-slate-50
                              border border-slate-200
                              rounded-xl px-4 py-3
                              text-sm
                              outline-none
                              focus:bg-white
                              focus:border-brand-500
                              transition">

            </div>


            <!-- ROLE -->

            <div>

                <label class="block text-xs
                              font-bold text-slate-700 mb-1.5">

                    System Role

                </label>

                <select id="regRole"
                        required
                        class="w-full bg-slate-50
                               border border-slate-200
                               rounded-xl px-4 py-3
                               text-sm
                               outline-none
                               focus:bg-white
                               focus:border-brand-500
                               transition">

                    <option value="">
                        Select a role
                    </option>

                    <option value="LOGISTICS_COORDINATOR">
                        Logistics Coordinator
                    </option>

                    <option value="WAREHOUSE_MANAGER">
                        Warehouse Manager
                    </option>

                    <option value="CUSTOMS_AGENT">
                        Customs Agent
                    </option>

                    <option value="SUPPLIER">
                        Supplier
                    </option>

                    <option value="ADMIN">
                        Administrator
                    </option>

                </select>

            </div>


            <!-- ACTIONS -->

            <div class="pt-3
                        flex items-center
                        justify-end gap-3">

                <button type="button"
                        onclick="toggleRegisterModal(false)"
                        class="px-4 py-2.5
                               rounded-xl
                               border border-slate-200
                               text-sm font-semibold
                               text-slate-600
                               hover:bg-slate-50">

                    Cancel

                </button>

                <button type="submit"
                        class="px-5 py-2.5
                               rounded-xl
                               bg-brand-600
                               hover:bg-brand-700
                               text-white
                               text-sm font-semibold
                               transition">

                    <i class="fa-solid fa-user-plus mr-1"></i>

                    Register User

                </button>

            </div>

        </form>

    </div>

</div>


<!-- ========================================================= -->
<!-- STATUS MODAL -->
<!-- ========================================================= -->

<div id="statusModal"
     class="fixed inset-0 z-50 hidden
            bg-slate-900/50 backdrop-blur-sm
            items-center justify-center p-4">

    <div class="bg-white rounded-2xl
                shadow-2xl
                w-full max-w-md
                overflow-hidden">

        <div class="px-6 py-5
                    border-b border-slate-100
                    flex items-center justify-between">

            <div>

                <h3 class="font-bold text-slate-900">
                    Change Account Status
                </h3>

                <p class="text-xs text-slate-400 mt-1">
                    Control this user's system access.
                </p>

            </div>

            <button onclick="toggleStatusModal(false)"
                    class="w-9 h-9 rounded-lg
                           hover:bg-slate-100
                           text-slate-400">

                <i class="fa-solid fa-xmark"></i>

            </button>

        </div>


        <div class="p-6">

            <div class="bg-slate-50
                        rounded-xl
                        p-4 mb-5">

                <p class="text-[10px]
                          uppercase tracking-wider
                          text-slate-400
                          font-bold">

                    Selected User

                </p>

                <p id="statusTargetUser"
                   class="font-semibold
                          text-slate-900 mt-1">

                    -

                </p>

            </div>


            <label class="block text-xs
                          font-bold text-slate-700 mb-2">

                Account Status

            </label>

            <select id="newStatusSelect"
                    class="w-full bg-slate-50
                           border border-slate-200
                           rounded-xl px-4 py-3
                           text-sm
                           outline-none
                           focus:bg-white
                           focus:border-brand-500">

                <option value="ACTIVE">
                    ACTIVE - Allow Login
                </option>

                <option value="INACTIVE">
                    INACTIVE - Block Login
                </option>

            </select>


            <div class="mt-5
                        flex justify-end gap-3">

                <button onclick="toggleStatusModal(false)"
                        class="px-4 py-2.5
                               rounded-xl
                               border border-slate-200
                               text-sm font-semibold
                               text-slate-600">

                    Cancel

                </button>

                <button onclick="saveStatusChange()"
                        class="px-5 py-2.5
                               rounded-xl
                               bg-brand-600
                               hover:bg-brand-700
                               text-white
                               text-sm font-semibold">

                    Update Status

                </button>

            </div>

        </div>

    </div>

</div>


<script>

    let activeUserId = null;


    /* =========================================================
       MODALS
       ========================================================= */

    function toggleRegisterModal(show) {

        const modal = document.getElementById("registerModal");

        modal.classList.toggle("hidden", !show);
        modal.classList.toggle("flex", show);

    }


    function toggleStatusModal(show) {

        const modal = document.getElementById("statusModal");

        modal.classList.toggle("hidden", !show);
        modal.classList.toggle("flex", show);

    }


    /* =========================================================
       STATUS CHANGE
       ========================================================= */

    function openStatusChangeModal(userId, username, currentStatus) {

        activeUserId = userId;

        document.getElementById("statusTargetUser").innerText =
            username + " (#" + userId + ")";

        document.getElementById("newStatusSelect").value =
            currentStatus;

        toggleStatusModal(true);

    }


    function saveStatusChange() {

        const selectedStatus =
            document.getElementById("newStatusSelect").value;

        toggleStatusModal(false);

        alert(
            "User " + activeUserId +
            " status changed to " +
            selectedStatus
        );

    }


    /* =========================================================
       USER SEARCH
       ========================================================= */

    function searchUsers() {

        const search =
            document.getElementById("searchInput")
                .value
                .toLowerCase();

        const rows =
            document.querySelectorAll(".user-row");

        rows.forEach(row => {

            const text =
                row.innerText.toLowerCase();

            row.style.display =
                text.includes(search) ? "" : "none";

        });

    }


    /* =========================================================
       REGISTER USER
       ========================================================= */

    function handleUserRegistration(event) {

        event.preventDefault();

        const username =
            document.getElementById("regUsername").value;

        const email =
            document.getElementById("regEmail").value;

        const role =
            document.getElementById("regRole").value;

        if (!role) {

            alert("Please select a role.");

            return;

        }


        /*
         * UI prototype only.
         *
         * Later this form will send the data to:
         *
         * JSP
         *   ↓
         * JAX-RS Auth/User Resource
         *   ↓
         * EJB UserService
         *   ↓
         * JPA
         *   ↓
         * PostgreSQL
         */


        alert(
            "User " +
            username +
            " registered successfully."
        );


        toggleRegisterModal(false);

        document
            .getElementById("registerUserForm")
            .reset();

    }

</script>

</body>
</html>
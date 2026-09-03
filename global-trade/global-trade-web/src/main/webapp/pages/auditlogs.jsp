<%@ page isELIgnored="true" %>
<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>GlobalTrade - Audit Logs</title>


    <!-- Tailwind -->

    <script src="https://cdn.tailwindcss.com"></script>


    <!-- Font Awesome -->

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


<body class="bg-slate-100 text-slate-800 min-h-screen">


<!-- MOBILE HEADER -->

<header class="
    md:hidden
    bg-white
    border-b
    border-slate-200
    px-4
    py-3
    flex
    items-center
    justify-between
">

    <div class="flex items-center gap-2">

        <div class="
            w-9
            h-9
            rounded-lg
            bg-brand-600
            text-white
            flex
            items-center
            justify-center
        ">

            <i class="fa-solid fa-boxes-packing"></i>

        </div>


        <div>

            <h1 class="font-extrabold text-sm">

                GLOBALTRADE

            </h1>

            <p class="
                text-[9px]
                text-slate-400
                uppercase
            ">

                Admin Portal

            </p>

        </div>

    </div>


    <button
            onclick="toggleMobileMenu()"
            class="
            w-9
            h-9
            rounded-lg
            bg-slate-100
            text-slate-600
        ">

        <i class="fa-solid fa-bars"></i>

    </button>

</header>



<div class="min-h-screen flex">


    <!-- SIDEBAR -->

    <aside
            id="sidebar"
            class="
            w-64
            bg-white
            border-r
            border-slate-200
            flex
            flex-col
            fixed
            md:static
            inset-y-0
            left-0
            z-40
            -translate-x-full
            md:translate-x-0
            transition-transform
            duration-200
        ">


        <!-- LOGO -->

        <div class="
            h-16
            px-5
            border-b
            border-slate-100
            flex
            items-center
            gap-3
        ">

            <div class="
                w-9
                h-9
                rounded-lg
                bg-brand-600
                text-white
                flex
                items-center
                justify-center
            ">

                <i class="fa-solid fa-boxes-packing"></i>

            </div>


            <div>

                <h1 class="
                    font-extrabold
                    text-sm
                    tracking-wide
                ">

                    GLOBALTRADE

                </h1>


                <p class="
                    text-[9px]
                    text-brand-600
                    uppercase
                    font-bold
                    tracking-widest
                ">

                    Admin Portal

                </p>

            </div>

        </div>



        <!-- ADMIN INFO -->

        <div class="
            mx-4
            mt-4
            p-3
            rounded-xl
            bg-slate-50
            border
            border-slate-200
        ">

            <p class="
                text-[10px]
                uppercase
                text-slate-400
                font-bold
            ">

                Logged in as

            </p>


            <p class="
                text-sm
                font-bold
                text-slate-800
                mt-1
            ">

                System Administrator

            </p>


            <span class="
                inline-block
                mt-1
                text-[10px]
                font-bold
                text-emerald-600
            ">

                ● ALL ACCESS

            </span>

        </div>



        <!-- NAVIGATION -->

        <nav class="
            px-3
            mt-5
            space-y-1
            text-sm
            font-medium
        ">


            <a
                    href="admindashboard.jsp"
                    class="
                    flex
                    items-center
                    gap-3
                    px-3
                    py-2.5
                    rounded-lg
                    text-slate-600
                    hover:bg-slate-50
                    hover:text-brand-700
                "
            >

                <i class="fa-solid fa-chart-line w-4"></i>

                Dashboard

            </a>
            <!-- ACTIVE -->

            <a
                    href="auditlogs.jsp"
                    class="
                    flex
                    items-center
                    gap-3
                    px-3
                    py-2.5
                    rounded-lg
                    bg-brand-50
                    text-brand-700
                    font-semibold
                "
            >

                <i class="fa-solid fa-clipboard-list w-4"></i>

                Audit Logs

            </a>

        </nav>



        <!-- LOGOUT -->

        <div class="
            mt-auto
            p-4
            border-t
            border-slate-100
        ">

            <button
                    onclick="logout();"
                    class="
                    flex
                    items-center
                    gap-3
                    px-3
                    py-2.5
                    rounded-lg
                    text-slate-500
                    hover:bg-rose-50
                    hover:text-rose-600
                    text-sm
                    font-semibold
                "
            >

                <i class="fa-solid fa-right-from-bracket"></i>

                Logout

            </button>

        </div>

    </aside>



    <!-- MAIN -->

    <main class="flex-1 min-w-0">


        <!-- TOP BAR -->

        <header class="
            h-16
            bg-white
            border-b
            border-slate-200
            px-5
            md:px-8
            flex
            items-center
            justify-between
            sticky
            top-0
            z-20
        ">

            <div>

                <h2 class="
                    font-bold
                    text-slate-900
                ">

                    Audit Logs

                </h2>


                <p class="
                    text-[11px]
                    text-slate-400
                ">

                    Global Trade Management System

                </p>

            </div>



            <div class="flex items-center gap-3">


                <span class="
                    hidden
                    sm:inline-flex
                    items-center
                    gap-2
                    text-[11px]
                    font-semibold
                    text-emerald-600
                ">

                    <span class="
                        w-2
                        h-2
                        rounded-full
                        bg-emerald-500
                    "></span>

                    System Online

                </span>


                <div class="
                    w-9
                    h-9
                    rounded-full
                    bg-slate-200
                    flex
                    items-center
                    justify-center
                    text-xs
                    font-bold
                    text-slate-600
                ">

                    AD

                </div>

            </div>

        </header>



        <!-- CONTENT -->

        <section class="
            p-5
            md:p-8
            space-y-6
        ">


            <!-- INTRO -->

            <div>

                <h3 class="
                    text-lg
                    font-bold
                    text-slate-900
                ">

                    System Audit Logs

                </h3>


                <p class="
                    text-sm
                    text-slate-500
                    mt-1
                ">

                    Review system activities recorded by audit interceptors.

                </p>

            </div>



            <!-- STAT CARDS -->

            <div class="
                grid
                grid-cols-1
                sm:grid-cols-3
                gap-4
            ">


                <div class="
                    bg-white
                    rounded-xl
                    border
                    border-slate-200
                    p-5
                ">

                    <div class="
                        flex
                        items-center
                        justify-between
                    ">

                        <p class="
                            text-xs
                            font-semibold
                            text-slate-500
                        ">

                            Total Logs

                        </p>


                        <div class="
                            w-9
                            h-9
                            rounded-lg
                            bg-blue-50
                            text-blue-600
                            flex
                            items-center
                            justify-center
                        ">

                            <i class="fa-solid fa-list"></i>

                        </div>

                    </div>


                    <p
                            id="totalLogs"
                            class="
                            text-2xl
                            font-extrabold
                            text-slate-900
                            mt-3
                        "
                    >

                        -

                    </p>


                    <p class="
                        text-[11px]
                        text-slate-400
                        mt-1
                    ">

                        Recorded system activities

                    </p>

                </div>



                <div class="
                    bg-white
                    rounded-xl
                    border
                    border-slate-200
                    p-5
                ">

                    <div class="
                        flex
                        items-center
                        justify-between
                    ">

                        <p class="
                            text-xs
                            font-semibold
                            text-slate-500
                        ">

                            Successful

                        </p>


                        <div class="
                            w-9
                            h-9
                            rounded-lg
                            bg-emerald-50
                            text-emerald-600
                            flex
                            items-center
                            justify-center
                        ">

                            <i class="fa-solid fa-circle-check"></i>

                        </div>

                    </div>


                    <p
                            id="successLogs"
                            class="
                            text-2xl
                            font-extrabold
                            text-slate-900
                            mt-3
                        "
                    >

                        -

                    </p>


                    <p class="
                        text-[11px]
                        text-slate-400
                        mt-1
                    ">

                        Successful operations

                    </p>

                </div>



                <div class="
                    bg-white
                    rounded-xl
                    border
                    border-slate-200
                    p-5
                ">

                    <div class="
                        flex
                        items-center
                        justify-between
                    ">

                        <p class="
                            text-xs
                            font-semibold
                            text-slate-500
                        ">

                            Failed

                        </p>


                        <div class="
                            w-9
                            h-9
                            rounded-lg
                            bg-rose-50
                            text-rose-600
                            flex
                            items-center
                            justify-center
                        ">

                            <i class="fa-solid fa-circle-xmark"></i>

                        </div>

                    </div>


                    <p
                            id="failedLogs"
                            class="
                            text-2xl
                            font-extrabold
                            text-slate-900
                            mt-3
                        "
                    >

                        -

                    </p>


                    <p class="
                        text-[11px]
                        text-slate-400
                        mt-1
                    ">

                        Failed operations

                    </p>

                </div>

            </div>



            <!-- FILTER SECTION -->

            <div class="
                bg-white
                rounded-xl
                border
                border-slate-200
                p-5
            ">


                <div class="
                    flex
                    items-center
                    justify-between
                    mb-4
                ">

                    <div>

                        <h3 class="
                            font-bold
                            text-sm
                            text-slate-800
                        ">

                            Audit History

                        </h3>


                        <p class="
                            text-[11px]
                            text-slate-400
                            mt-0.5
                        ">

                            Search and filter recorded system operations.

                        </p>

                    </div>

                </div>



                <div class="
                    grid
                    grid-cols-1
                    md:grid-cols-3
                    gap-3
                ">


                    <!-- SEARCH -->

                    <div class="relative">

                        <i class="
                            fa-solid
                            fa-magnifying-glass
                            absolute
                            left-3
                            top-1/2
                            -translate-y-1/2
                            text-slate-400
                            text-xs
                        "></i>


                        <input
                                id="searchInput"
                                type="text"
                                placeholder="Search email, action or description..."
                                class="
                                w-full
                                pl-9
                                pr-3
                                py-2.5
                                rounded-lg
                                border
                                border-slate-200
                                text-sm
                                outline-none
                                focus:border-brand-500
                                focus:ring-2
                                focus:ring-brand-100
                            "
                        >

                    </div>



                    <!-- STATUS -->

                    <select
                            id="statusFilter"
                            class="
                            w-full
                            px-3
                            py-2.5
                            rounded-lg
                            border
                            border-slate-200
                            text-sm
                            text-slate-600
                            outline-none
                            focus:border-brand-500
                            focus:ring-2
                            focus:ring-brand-100
                        "
                    >

                        <option value="ALL">

                            All Statuses

                        </option>


                        <option value="SUCCESS">

                            SUCCESS

                        </option>


                        <option value="FAILURE">

                            FAILURE

                        </option>

                    </select>



                    <!-- REFRESH -->

                    <button
                            onclick="loadAuditLogs()"
                            class="
                            px-4
                            py-2.5
                            rounded-lg
                            bg-brand-600
                            hover:bg-brand-700
                            text-white
                            text-sm
                            font-semibold
                            transition
                        "
                    >

                        <i class="
                            fa-solid
                            fa-rotate-right
                            mr-2
                        "></i>

                        Refresh Logs

                    </button>

                </div>

            </div>



            <!-- TABLE -->

            <div class="
                bg-white
                rounded-xl
                border
                border-slate-200
                overflow-hidden
            ">


                <div class="
                    px-5
                    py-4
                    border-b
                    border-slate-100
                    flex
                    items-center
                    justify-between
                ">

                    <div>

                        <h3 class="
                            font-bold
                            text-sm
                            text-slate-800
                        ">

                            Audit Records

                        </h3>


                        <p
                                id="recordCount"
                                class="
                                text-[11px]
                                text-slate-400
                                mt-0.5
                            "
                        >

                            Loading records...

                        </p>

                    </div>

                </div>



                <div class="overflow-x-auto">

                    <table class="
                        w-full
                        text-left
                        text-xs
                    ">

                        <thead class="
                            bg-slate-50
                            border-b
                            border-slate-100
                        ">

                        <tr>

                            <th class="
                                px-5
                                py-3
                                font-bold
                                text-slate-500
                            ">

                                Action

                            </th>


                            <th class="
                                px-5
                                py-3
                                font-bold
                                text-slate-500
                            ">

                                User

                            </th>


                            <th class="
                                px-5
                                py-3
                                font-bold
                                text-slate-500
                            ">

                                Role

                            </th>


                            <th class="
                                px-5
                                py-3
                                font-bold
                                text-slate-500
                            ">

                                Module

                            </th>


                            <th class="
                                px-5
                                py-3
                                font-bold
                                text-slate-500
                            ">

                                Time

                            </th>


                            <th class="
                                px-5
                                py-3
                                font-bold
                                text-slate-500
                            ">

                                Status

                            </th>

                        </tr>

                        </thead>


                        <tbody
                                id="auditTableBody"
                                class="divide-y divide-slate-100"
                        >

                        <tr>

                            <td
                                    colspan="6"
                                    class="
                                    px-5
                                    py-8
                                    text-center
                                    text-sm
                                    text-slate-400
                                "
                            >

                                Loading audit logs...

                            </td>

                        </tr>

                        </tbody>

                    </table>

                </div>

            </div>


        </section>

    </main>

</div>



<script>

    function toggleMobileMenu() {

        document
            .getElementById("sidebar")
            .classList
            .toggle("-translate-x-full");

    }



    let allAuditLogs = [];



    // =========================================
    // LOAD AUDIT LOGS
    // =========================================

    async function loadAuditLogs() {

        const tableBody =
            document.getElementById(
                "auditTableBody"
            );


        tableBody.innerHTML = `

            <tr>

                <td colspan="6"
                    class="
                        px-5
                        py-8
                        text-center
                        text-sm
                        text-slate-400
                    ">

                    Loading audit logs...

                </td>

            </tr>

        `;


        try {

            const response =
                await fetch(
                    "/global-trade-web/api/audit-logs/all",
                    {
                        method: "GET",
                        credentials: "include"
                    }
                );


            if (!response.ok) {

                throw new Error(
                    "Failed to load audit logs"
                );

            }


            allAuditLogs =
                await response.json();


            updateStatistics();

            applyFilters();


        } catch (error) {

            console.error(
                "Audit log loading error:",
                error
            );


            tableBody.innerHTML = `

                <tr>

                    <td colspan="6"
                        class="
                            px-5
                            py-8
                            text-center
                            text-sm
                            text-rose-500
                        ">

                        Failed to load audit logs.

                    </td>

                </tr>

            `;


            document.getElementById(
                "recordCount"
            ).textContent =
                "Unable to load records.";

        }

    }



    // =========================================
    // STATISTICS
    // =========================================

    function updateStatistics() {

        const total =
            allAuditLogs.length;


        const success =
            allAuditLogs.filter(
                log => log.status === "SUCCESS"
            ).length;


        const failed =
            allAuditLogs.filter(
                log => log.status === "FAILURE"
            ).length;


        document.getElementById(
            "totalLogs"
        ).textContent = total;


        document.getElementById(
            "successLogs"
        ).textContent = success;


        document.getElementById(
            "failedLogs"
        ).textContent = failed;

    }



    // =========================================
    // FILTERS
    // =========================================

    function applyFilters() {

        const search =
            document.getElementById(
                "searchInput"
            )
                .value
                .trim()
                .toLowerCase();


        const status =
            document.getElementById(
                "statusFilter"
            ).value;


        const filtered =
            allAuditLogs.filter(
                log => {

                    const searchableText = `

                        ${log.email || ""}

                        ${log.action || ""}

                        ${log.description || ""}

                        ${log.role || ""}

                    `.toLowerCase();


                    const matchesSearch =
                        !search ||
                        searchableText.includes(
                            search
                        );


                    const matchesStatus =
                        status === "ALL" ||
                        log.status === status;


                    return (
                        matchesSearch &&
                        matchesStatus
                    );

                }
            );


        renderAuditLogs(filtered);

    }



    // =========================================
    // RENDER
    // =========================================

    function renderAuditLogs(logs) {

        const tableBody =
            document.getElementById(
                "auditTableBody"
            );


        document.getElementById(
            "recordCount"
        ).textContent =
            `${logs.length} record(s) found`;


        tableBody.innerHTML = "";


        if (logs.length === 0) {

            tableBody.innerHTML = `

                <tr>

                    <td
                        colspan="6"
                        class="
                            px-5
                            py-8
                            text-center
                            text-sm
                            text-slate-400
                        "
                    >

                        No audit records found.

                    </td>

                </tr>

            `;

            return;

        }


        logs.forEach(log => {

            const row =
                document.createElement("tr");


            row.className =
                "hover:bg-slate-50 transition";


            row.innerHTML = `

                <!-- ACTION -->

                <td class="px-5 py-4">

                    <p class="
                        font-semibold
                        text-slate-700
                    ">

                        ${escapeHtml(
                            formatAction(log.action)
                        )}

                    </p>


                    <p class="
                        text-[10px]
                        text-slate-400
                        mt-1
                        max-w-xs
                    ">

                        ${escapeHtml(
                            log.description || "-"
                        )}

                    </p>

                </td>



                <!-- USER -->

                <td class="px-5 py-4">

                    <p class="
                        text-xs
                        font-medium
                        text-slate-700
                    ">

                        ${escapeHtml(
                            log.email || "-"
                        )}

                    </p>

                </td>



                <!-- ROLE -->

                <td class="px-5 py-4">

                    <span class="
                        px-2.5
                        py-1
                        rounded-lg
                        bg-blue-50
                        text-blue-700
                        border
                        border-blue-200
                        text-[10px]
                        font-bold
                    ">

                        ${escapeHtml(
                            formatRole(log.role)
                        )}

                    </span>

                </td>



                <!-- MODULE -->

                <td class="px-5 py-4">

                    <span class="
                        px-2.5
                        py-1
                        rounded-lg
                        bg-slate-50
                        text-slate-600
                        border
                        border-slate-200
                        text-[10px]
                        font-bold
                    ">

                        ${escapeHtml(
                            getModuleName(
                                log.action
                            )
                        )}

                    </span>

                </td>



                <!-- TIME -->

                <td class="
                    px-5
                    py-4
                    text-xs
                    text-slate-400
                    whitespace-nowrap
                ">

                    ${formatAuditTime(
                        log.timestamp
                    )}

                </td>



                <!-- STATUS -->

                <td class="px-5 py-4">

                    ${createAuditStatusBadge(
                        log.status
                    )}

                </td>

            `;


            tableBody.appendChild(row);

        });

    }



    // =========================================
    // ACTION FORMAT
    // =========================================

    function formatAction(action) {

        if (!action) {

            return "-";

        }


        return action
            .toLowerCase()
            .split("_")
            .map(word =>
                word.charAt(0).toUpperCase() +
                word.slice(1)
            )
            .join(" ");

    }



    // =========================================
    // ROLE FORMAT
    // =========================================

    function formatRole(role) {

        if (!role) {

            return "-";

        }


        return role
            .toLowerCase()
            .split("_")
            .map(word =>
                word.charAt(0).toUpperCase() +
                word.slice(1)
            )
            .join(" ");

    }



    // =========================================
    // MODULE
    // =========================================

    function getModuleName(action) {

        if (!action) {

            return "System";

        }


        if (action.includes("CUSTOMS")) {

            return "Customs";

        }


        if (action.includes("SHIPMENT")) {

            return "Shipments";

        }


        if (action.includes("INVENTORY")) {

            return "Inventory";

        }


        if (action.includes("USER")) {

            return "Users";

        }


        if (action.includes("PURCHASE_ORDER")) {

            return "Purchase Orders";

        }


        if (action.includes("SUPPLIER")) {

            return "Suppliers";

        }


        return "System";

    }



    // =========================================
    // STATUS BADGE
    // =========================================

    function createAuditStatusBadge(status) {

        if (status === "SUCCESS") {

            return `

                <span class="
                    inline-flex
                    items-center
                    gap-2
                    px-2.5
                    py-1
                    rounded-full
                    bg-emerald-50
                    text-emerald-700
                    text-[10px]
                    font-bold
                ">

                    <span class="
                        w-1.5
                        h-1.5
                        rounded-full
                        bg-emerald-500
                    "></span>

                    SUCCESS

                </span>

            `;

        }


        if (status === "FAILURE") {

            return `

                <span class="
                    inline-flex
                    items-center
                    gap-2
                    px-2.5
                    py-1
                    rounded-full
                    bg-rose-50
                    text-rose-700
                    text-[10px]
                    font-bold
                ">

                    <span class="
                        w-1.5
                        h-1.5
                        rounded-full
                        bg-rose-500
                    "></span>

                    FAILURE

                </span>

            `;

        }


        return `

            <span class="
                inline-flex
                items-center
                gap-2
                px-2.5
                py-1
                rounded-full
                bg-amber-50
                text-amber-700
                text-[10px]
                font-bold
            ">

                <span class="
                    w-1.5
                    h-1.5
                    rounded-full
                    bg-amber-500
                "></span>

                ${escapeHtml(
                    status || "UNKNOWN"
                )}

            </span>

        `;

    }



    // =========================================
    // TIME
    // =========================================

    function formatAuditTime(timestamp) {

        if (!timestamp) {

            return "-";

        }


        const date =
            new Date(timestamp);


        if (isNaN(date.getTime())) {

            return "-";

        }


        return date.toLocaleString(
            "en-GB",
            {
                day: "2-digit",
                month: "short",
                year: "numeric",
                hour: "2-digit",
                minute: "2-digit"
            }
        );

    }



    // =========================================
    // HTML SAFETY
    // =========================================

    function escapeHtml(value) {

        return String(value ?? "")
            .replaceAll("&", "&amp;")
            .replaceAll("<", "&lt;")
            .replaceAll(">", "&gt;")
            .replaceAll('"', "&quot;")
            .replaceAll("'", "&#039;");

    }



    // =========================================
    // SEARCH EVENTS
    // =========================================

    document
        .getElementById("searchInput")
        .addEventListener(
            "input",
            applyFilters
        );


    document
        .getElementById("statusFilter")
        .addEventListener(
            "change",
            applyFilters
        );



    // =========================================
    // PAGE LOAD
    // =========================================

    document.addEventListener(
        "DOMContentLoaded",
        () => {

            loadAuditLogs();

        }
    );

</script>


<script src="../assets/js/logout.js"></script>


</body>

</html>

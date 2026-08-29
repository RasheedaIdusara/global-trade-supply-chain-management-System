<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>GlobalTrade - Supplier Management</title>

    <!-- Tailwind CSS -->
    <script src="https://cdn.tailwindcss.com"></script>

    <!-- FontAwesome -->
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
                            600: '#2563eb',
                            700: '#1d4ed8'

                        }

                    }

                }

            }

        }

    </script>

</head>


<body class="bg-slate-100 text-slate-800 font-sans antialiased min-h-screen flex">


<!-- ========================================================= -->
<!-- SIDEBAR -->
<!-- ========================================================= -->

<aside class="w-64 bg-white border-r border-slate-200
              flex flex-col shrink-0 hidden md:flex min-h-screen">

    <div>

        <!-- Logo -->

        <div class="h-16 flex items-center gap-3 px-6
                    border-b border-slate-100">

            <div class="w-8 h-8 rounded-lg bg-blue-600
                        flex items-center justify-center
                        text-white font-bold text-sm">

                <i class="fa-solid fa-boxes-packing"></i>

            </div>


            <div>

                <h1 class="font-extrabold text-sm
                           tracking-wider text-slate-900">

                    GLOBALTRADE

                </h1>

                <p class="text-[9px] text-blue-600
                          font-bold uppercase tracking-widest">

                    Global Trade Portal

                </p>

            </div>

        </div>


        <!-- Logged User -->

        <div class="p-4 mx-4 my-4 bg-slate-50
                    border border-slate-200/80 rounded-2xl">

            <p class="text-[10px] uppercase
                      font-bold text-slate-400">

                Logged in as

            </p>


            <p class="text-xs font-bold
                      text-slate-800 mt-0.5">

                Vendor Dashboard

            </p>


            <div class="flex items-center gap-1.5
                        mt-1 text-[10px]
                        font-bold text-emerald-600">

                <span class="w-1.5 h-1.5
                             rounded-full
                             bg-emerald-500">
                </span>

                ALL ACCESS

            </div>

        </div>

    </div>


    <!-- Logout -->

    <div class="mt-auto p-4 border-t border-slate-100">

        <button onclick="logout();"
                class="w-full flex items-center
                       gap-3 px-4 py-2.5
                       rounded-xl text-xs
                       font-bold text-slate-600
                       hover:bg-red-50
                       hover:text-red-600
                       transition-all">

            <i class="fa-solid fa-right-from-bracket"></i>

            Logout

        </button>

    </div>

</aside>



<!-- ========================================================= -->
<!-- MAIN CONTENT -->
<!-- ========================================================= -->

<div class="flex-1 flex flex-col min-w-0">


    <!-- ===================================================== -->
    <!-- TOP NAVBAR -->
    <!-- ===================================================== -->

    <header class="h-16 bg-white
                   border-b border-slate-200
                   px-8 flex items-center
                   justify-between sticky top-0 z-10">


        <div>

            <h2 class="text-sm font-bold text-slate-800">

                Supplier Management

            </h2>

            <p class="text-[11px] text-slate-400">

                Manage registered suppliers
                and supplier information

            </p>

        </div>


        <div class="flex items-center gap-3">


            <!-- Dashboard -->

            <a href="supplier-dashboard.jsp"
               class="px-3 py-1.5 rounded-lg
                      text-xs font-semibold
                      bg-slate-100 text-slate-600
                      hover:bg-slate-200
                      transition-all
                      flex items-center gap-1.5">

                <i class="fa-solid fa-gauge
                          text-slate-400">
                </i>

                Dashboard

            </a>


            <!-- User -->

            <div class="w-8 h-8 rounded-full
                        bg-slate-200
                        text-slate-600
                        font-bold
                        flex items-center
                        justify-center
                        text-xs ml-2">

                SD

            </div>

        </div>

    </header>



    <!-- ===================================================== -->
    <!-- PAGE BODY -->
    <!-- ===================================================== -->

    <main class="p-8 space-y-6 overflow-y-auto">


        <!-- Breadcrumb -->

        <div class="text-xs text-slate-400
                    font-medium flex items-center gap-2">

            <a href="supplier-dashboard.jsp"
               class="hover:text-slate-600">

                Dashboard

            </a>

            <span>&rsaquo;</span>

            <span class="text-slate-600
                         font-semibold">

                Suppliers

            </span>

        </div>



        <!-- ================================================= -->
        <!-- PAGE HEADER -->
        <!-- ================================================= -->

        <div class="flex flex-col sm:flex-row
                    sm:items-center
                    justify-between gap-4">


            <div>

                <h3 class="text-xl font-extrabold
                           text-slate-900
                           tracking-tight">

                    Supplier Management

                </h3>

                <p class="text-xs text-slate-500 mt-1">

                    Register suppliers, manage supplier
                    information and monitor supplier status.

                </p>

            </div>



            <div class="flex items-center gap-3">


                <!-- Performance -->

                <a href="vendor-performance.jsp"
                   class="bg-white
                          border border-slate-300
                          hover:bg-slate-50
                          text-slate-700
                          font-bold px-4 py-2.5
                          rounded-xl text-xs
                          flex items-center gap-2
                          shadow-sm transition-all">

                    <i class="fa-solid fa-chart-line
                              text-blue-600">
                    </i>

                    Vendor Performance

                </a>



                <!-- Register -->

                <button onclick="toggleSupplierModal(true)"
                        class="bg-blue-600
                               hover:bg-blue-700
                               text-white font-bold
                               px-4 py-2.5
                               rounded-xl text-xs
                               flex items-center gap-2
                               shadow-md
                               shadow-blue-500/20
                               transition-all">

                    <i class="fa-solid fa-plus"></i>

                    Register New Supplier

                </button>

            </div>

        </div>



        <!-- ================================================= -->
        <!-- STAT CARDS -->
        <!-- ================================================= -->

        <div class="grid grid-cols-1
                    sm:grid-cols-2
                    lg:grid-cols-4 gap-4">


            <!-- Total -->

            <div class="bg-white p-5
                        rounded-2xl
                        border border-slate-200/80
                        shadow-sm flex items-center
                        justify-between">

                <div>

                    <p class="text-[11px]
                              font-bold text-slate-400
                              uppercase tracking-wider">

                        Total Suppliers

                    </p>

                    <p id="totalSuppliers"
                       class="text-2xl font-black
                              text-slate-900 mt-1">

                        12

                    </p>

                </div>


                <div class="w-10 h-10 rounded-xl
                            bg-blue-50 text-blue-600
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-handshake"></i>

                </div>

            </div>



            <!-- Active -->

            <div class="bg-white p-5
                        rounded-2xl
                        border border-slate-200/80
                        shadow-sm flex items-center
                        justify-between">

                <div>

                    <p class="text-[11px]
                              font-bold text-slate-400
                              uppercase tracking-wider">

                        Active Suppliers

                    </p>

                    <p id="activeSuppliers"
                       class="text-2xl font-black
                              text-emerald-600 mt-1">

                        10

                    </p>

                </div>


                <div class="w-10 h-10 rounded-xl
                            bg-emerald-50
                            text-emerald-600
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-circle-check"></i>

                </div>

            </div>



            <!-- Inactive -->

            <div class="bg-white p-5
                        rounded-2xl
                        border border-slate-200/80
                        shadow-sm flex items-center
                        justify-between">

                <div>

                    <p class="text-[11px]
                              font-bold text-slate-400
                              uppercase tracking-wider">

                        Inactive Suppliers

                    </p>

                    <p id="inactiveSuppliers"
                       class="text-2xl font-black
                              text-red-500 mt-1">

                        02

                    </p>

                </div>


                <div class="w-10 h-10 rounded-xl
                            bg-red-50 text-red-500
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-circle-xmark"></i>

                </div>

            </div>



            <!-- Performance -->

            <div class="bg-white p-5
                        rounded-2xl
                        border border-slate-200/80
                        shadow-sm flex items-center
                        justify-between">

                <div>

                    <p class="text-[11px]
                              font-bold text-slate-400
                              uppercase tracking-wider">

                        Avg Performance

                    </p>

                    <p class="text-2xl font-black
                              text-amber-500 mt-1">

                        4.8

                        <span class="text-xs
                                     font-semibold
                                     text-slate-400">

                            / 5.0

                        </span>

                    </p>

                </div>


                <div class="w-10 h-10 rounded-xl
                            bg-amber-50
                            text-amber-500
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-star"></i>

                </div>

            </div>

        </div>



        <!-- ================================================= -->
        <!-- SUPPLIER TABLE -->
        <!-- ================================================= -->

        <div class="bg-white rounded-2xl
                    border border-slate-200/80
                    shadow-sm overflow-hidden">


            <!-- Table Header -->

            <div class="p-6 border-b
                        border-slate-100
                        flex flex-col sm:flex-row
                        sm:items-center
                        justify-between gap-4">


                <div>

                    <h4 class="font-bold
                               text-base text-slate-900">

                        Registered Suppliers

                    </h4>

                    <p class="text-xs
                              text-slate-400 mt-0.5">

                        Suppliers currently registered
                        in the procurement database.

                    </p>

                </div>



                <!-- Search -->

                <div class="relative w-full sm:w-64">

                    <input type="text"
                           id="searchSupplier"
                           onkeyup="searchSuppliers()"
                           placeholder="Search suppliers..."

                           class="w-full bg-slate-50
                                  border border-slate-200
                                  rounded-xl px-4 py-2 pl-9
                                  text-xs text-slate-700
                                  focus:outline-none
                                  focus:border-blue-600
                                  focus:bg-white">

                    <i class="fa-solid
                              fa-magnifying-glass
                              absolute left-3 top-2.5
                              text-slate-400 text-xs">
                    </i>

                </div>

            </div>



            <!-- Table -->

            <div class="overflow-x-auto">

                <table class="w-full text-left
                              text-xs text-slate-600">


                    <thead class="bg-slate-50/80
                                  text-slate-400
                                  font-bold uppercase
                                  text-[10px]
                                  tracking-wider
                                  border-b
                                  border-slate-100">

                    <tr>

                        <th class="p-4 pl-6">
                            SUPPLIER
                        </th>

                        <th class="p-4">
                            EMAIL
                        </th>

                        <th class="p-4">
                            CONTACT
                        </th>

                        <th class="p-4">
                            COUNTRY
                        </th>

                        <th class="p-4">
                            STATUS
                        </th>

                        <th class="p-4 text-center">
                            ACTION
                        </th>

                    </tr>

                    </thead>



                    <tbody id="supplierTable"
                           class="divide-y
                                  divide-slate-100
                                  font-medium">
                    </tbody>

                </table>

            </div>

        </div>

    </main>

</div>



<!-- ========================================================= -->
<!-- REGISTER SUPPLIER MODAL -->
<!-- ========================================================= -->

<div id="supplierModal"
     class="fixed inset-0
            bg-slate-900/40
            backdrop-blur-sm
            z-50 hidden
            items-center justify-center
            p-4">


    <div class="bg-white
                rounded-2xl
                border border-slate-200
                shadow-2xl
                w-full max-w-lg
                overflow-hidden">


        <!-- Modal Header -->

        <div class="p-6
                    border-b border-slate-100
                    flex items-center
                    justify-between">


            <div>

                <h3 class="font-bold
                           text-slate-900 text-base">

                    Register New Supplier

                </h3>

                <p class="text-[11px]
                          text-slate-400 mt-1">

                    Enter supplier company
                    and contact details.

                </p>

            </div>


            <button onclick="toggleSupplierModal(false)"
                    class="text-slate-400
                           hover:text-slate-600">

                <i class="fa-solid fa-xmark text-lg"></i>

            </button>

        </div>



        <!-- ================================================= -->
        <!-- FORM -->
        <!-- ================================================= -->

        <form id="registerSupplierForm"
              onsubmit="handleSupplierRegistration(event)"
              class="p-6 space-y-4">


            <!-- Company -->

            <div>

                <label class="block text-xs
                              font-bold
                              uppercase
                              tracking-wider
                              text-slate-700 mb-1">

                    Company / Supplier Name

                </label>


                <input type="text"
                       name="companyName"
                       required
                       placeholder="e.g. Nexus Industrial Supplies"

                       class="w-full bg-slate-50
                              border border-slate-300
                              rounded-xl px-4 py-2.5
                              text-xs text-slate-800
                              focus:bg-white
                              focus:outline-none
                              focus:border-blue-600">

            </div>



            <!-- Email -->

            <div>

                <label class="block text-xs
                              font-bold
                              uppercase
                              tracking-wider
                              text-slate-700 mb-1">

                    Email Address

                </label>


                <input type="email"
                       name="email"
                       required
                       placeholder="supplier@company.com"

                       class="w-full bg-slate-50
                              border border-slate-300
                              rounded-xl px-4 py-2.5
                              text-xs text-slate-800
                              focus:bg-white
                              focus:outline-none
                              focus:border-blue-600">

            </div>



            <!-- Contact -->

            <div>

                <label class="block text-xs
                              font-bold
                              uppercase
                              tracking-wider
                              text-slate-700 mb-1">

                    Contact Number

                </label>


                <input type="text"
                       name="contact"
                       required
                       placeholder="+94 77 123 4567"

                       class="w-full bg-slate-50
                              border border-slate-300
                              rounded-xl px-4 py-2.5
                              text-xs text-slate-800
                              focus:bg-white
                              focus:outline-none
                              focus:border-blue-600">

            </div>



            <!-- Country -->

            <div>

                <label class="block text-xs
                              font-bold
                              uppercase
                              tracking-wider
                              text-slate-700 mb-1">

                    Country

                </label>


                <select id="supplierCountry"
                        name="countryId"
                        required
                        class="w-full bg-slate-50
               border border-slate-300
               rounded-xl px-4 py-2.5
               text-xs text-slate-800
               focus:bg-white
               focus:outline-none
               focus:border-blue-600">

                    <option value="">
                        Loading countries...
                    </option>

                </select>

            </div>



            <!-- Information -->

            <div class="bg-blue-50
                        border border-blue-100
                        rounded-xl p-3">

                <div class="flex items-start gap-2">

                    <i class="fa-solid fa-circle-info
                              text-blue-600
                              text-xs mt-0.5">
                    </i>

                    <p class="text-[11px]
                              text-blue-700
                              leading-relaxed">

                        New suppliers will be registered
                        with <strong>ACTIVE</strong> status
                        by default.

                    </p>

                </div>

            </div>



            <!-- Buttons -->

            <div class="pt-4
                        flex justify-end gap-3">


                <button type="button"
                        onclick="toggleSupplierModal(false)"

                        class="px-4 py-2.5
                               rounded-xl
                               border border-slate-300
                               text-xs font-bold
                               text-slate-600
                               hover:bg-slate-50">

                    Cancel

                </button>


                <button type="submit"

                        class="px-5 py-2.5
                               rounded-xl
                               bg-blue-600
                               text-xs font-bold
                               text-white
                               hover:bg-blue-700
                               shadow-md
                               shadow-blue-500/20">

                    <i class="fa-solid fa-plus mr-1"></i>

                    Register Supplier

                </button>

            </div>

        </form>

    </div>

</div>



<!-- ========================================================= -->
<!-- STATUS MODAL -->
<!-- ========================================================= -->

<div id="statusModal"
     class="fixed inset-0
            bg-slate-900/40
            backdrop-blur-sm
            z-50 hidden
            items-center justify-center
            p-4">


    <div class="bg-white
                rounded-2xl
                border border-slate-200
                shadow-2xl
                w-full max-w-sm
                overflow-hidden">


        <!-- Header -->

        <div class="p-6
                    border-b border-slate-100
                    flex items-center
                    justify-between">

            <div>

                <h3 class="font-bold
                           text-slate-900">

                    Change Supplier Status

                </h3>

                <p id="statusSupplierCode"
                   class="text-[11px]
                          text-slate-400 mt-1">

                    SUP0001

                </p>

            </div>


            <button onclick="closeStatusModal()"
                    class="text-slate-400
                           hover:text-slate-600">

                <i class="fa-solid fa-xmark text-lg"></i>

            </button>

        </div>



        <!-- Status Options -->

        <div class="p-6">


            <p class="text-xs font-semibold
                      text-slate-600 mb-3">

                Select new status

            </p>


            <div class="space-y-3">


                <!-- Active -->

                <label class="flex items-center
                              gap-3 p-3
                              border border-slate-200
                              rounded-xl
                              cursor-pointer
                              hover:bg-emerald-50
                              hover:border-emerald-200">

                    <input type="radio"
                           name="newSupplierStatus"
                           value="ACTIVE"
                           class="w-4 h-4
                                  text-emerald-600">

                    <div>

                        <p class="text-xs
                                  font-bold
                                  text-emerald-700">

                            ACTIVE

                        </p>

                        <p class="text-[10px]
                                  text-slate-400">

                            Supplier is available
                            for procurement.

                        </p>

                    </div>

                </label>



                <!-- Inactive -->

                <label class="flex items-center
                              gap-3 p-3
                              border border-slate-200
                              rounded-xl
                              cursor-pointer
                              hover:bg-red-50
                              hover:border-red-200">

                    <input type="radio"
                           name="newSupplierStatus"
                           value="INACTIVE"
                           class="w-4 h-4
                                  text-red-600">

                    <div>

                        <p class="text-xs
                                  font-bold
                                  text-red-700">

                            INACTIVE

                        </p>

                        <p class="text-[10px]
                                  text-slate-400">

                            Supplier is temporarily
                            unavailable.

                        </p>

                    </div>

                </label>

            </div>



            <!-- Buttons -->

            <div class="flex
                        justify-end gap-3
                        mt-6">


                <button type="button"
                        onclick="closeStatusModal()"

                        class="px-4 py-2.5
                               rounded-xl
                               border border-slate-300
                               text-xs font-bold
                               text-slate-600
                               hover:bg-slate-50">

                    Cancel

                </button>


                <button type="button"
                        onclick="saveStatus()"

                        class="px-5 py-2.5
                               rounded-xl
                               bg-blue-600
                               text-xs font-bold
                               text-white
                               hover:bg-blue-700">

                    Update Status

                </button>

            </div>

        </div>

    </div>

</div>



<%--<!-- ========================================================= -->--%>
<%--<!-- JAVASCRIPT -->--%>
<%--<!-- ========================================================= -->--%>

<%--<script>--%>


<%--    /* =========================================================--%>
<%--       STATUS CHANGE--%>
<%--       ========================================================= */--%>

<%--    let selectedSupplierCode = null;--%>



<%--    function changeStatus(supplierCode) {--%>

<%--        selectedSupplierCode =--%>
<%--            supplierCode;--%>


<%--        document.getElementById(--%>
<%--            "statusSupplierCode"--%>
<%--        ).textContent =--%>
<%--            supplierCode;--%>


<%--        const radios =--%>
<%--            document.querySelectorAll(--%>
<%--                'input[name="newSupplierStatus"]'--%>
<%--            );--%>


<%--        radios.forEach(function(radio) {--%>

<%--            radio.checked = false;--%>

<%--        });--%>


<%--        const modal =--%>
<%--            document.getElementById(--%>
<%--                "statusModal"--%>
<%--            );--%>


<%--        modal.classList.remove("hidden");--%>

<%--        modal.classList.add("flex");--%>

<%--    }--%>

<%--    /* =========================================================--%>
<%--       CLOSE STATUS MODAL--%>
<%--       ========================================================= */--%>

<%--    function closeStatusModal() {--%>

<%--        const modal =--%>
<%--            document.getElementById(--%>
<%--                "statusModal"--%>
<%--            );--%>


<%--        modal.classList.add("hidden");--%>

<%--        modal.classList.remove("flex");--%>

<%--        selectedSupplierCode = null;--%>

<%--    }--%>



<%--    /* =========================================================--%>
<%--       SEARCH SUPPLIERS--%>
<%--       ========================================================= */--%>

<%--    function searchSuppliers() {--%>

<%--        const input =--%>
<%--            document.getElementById(--%>
<%--                "searchSupplier"--%>
<%--            );--%>


<%--        const filter =--%>
<%--            input.value.toLowerCase();--%>


<%--        const rows =--%>
<%--            document.querySelectorAll(--%>
<%--                "#supplierTable tr"--%>
<%--            );--%>


<%--        rows.forEach(function(row) {--%>

<%--            const text =--%>
<%--                row.textContent.toLowerCase();--%>


<%--            row.style.display =--%>
<%--                text.includes(filter)--%>
<%--                    ? ""--%>
<%--                    : "none";--%>

<%--        });--%>

<%--    }--%>

<%--</script>--%>
<script src="../assets/js/suppliermanagement.js"></script>
<script src="../assets/js/logout.js"></script>


</body>

</html>


<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>GlobalTrade - Warehouse Management</title>

    <!-- Tailwind -->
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


<body class="bg-slate-100 text-slate-800
             font-sans antialiased
             min-h-screen flex">


<!-- ========================================================= -->
<!-- SIDEBAR -->
<!-- ========================================================= -->

<aside class="w-64 bg-white border-r border-slate-200
              flex flex-col shrink-0
              hidden md:flex min-h-screen">

    <!-- Logo -->

    <div class="h-16 flex items-center gap-3 px-6
                border-b border-slate-100">

        <div class="w-8 h-8 rounded-lg
                    bg-blue-600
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
                      font-bold uppercase
                      tracking-widest">

                Global Trade Portal

            </p>

        </div>

    </div>


    <!-- Logged User -->

    <div class="p-4 mx-4 my-4
                bg-slate-50
                border border-slate-200/80
                rounded-2xl">

        <p class="text-[10px]
                  uppercase font-bold
                  text-slate-400">

            Logged in as

        </p>


        <p class="text-xs font-bold
                  text-slate-800 mt-0.5">

            Warehouse Management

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


    <!-- Navigation -->

    <nav class="px-4 space-y-1">

        <a href="warehouse-dashboard.jsp"
           class="flex items-center gap-3
                  px-4 py-2.5
                  rounded-xl
                  text-xs font-semibold
                  text-slate-500
                  hover:bg-slate-50
                  hover:text-slate-800
                  transition-all">

            <i class="fa-solid fa-gauge w-4"></i>

            Dashboard

        </a>

    </nav>


    <!-- Logout -->

    <div class="mt-auto p-4
                border-t border-slate-100">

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
<!-- MAIN -->
<!-- ========================================================= -->

<div class="flex-1 flex flex-col min-w-0">


    <!-- ===================================================== -->
    <!-- TOP NAVBAR -->
    <!-- ===================================================== -->

    <header class="h-16 bg-white
                   border-b border-slate-200
                   px-8 flex items-center
                   justify-between
                   sticky top-0 z-10">

        <div>

            <h2 class="text-sm font-bold
                       text-slate-800">

                Warehouse Management

            </h2>

            <p class="text-[11px]
                      text-slate-400">

                Manage warehouses and monitor
                inventory locations

            </p>

        </div>


        <div class="flex items-center gap-3">

            <a href="warehouse-dashboard.jsp"
               class="px-3 py-1.5
                      rounded-lg text-xs
                      font-semibold
                      bg-slate-100
                      text-slate-600
                      hover:bg-slate-200
                      transition-all
                      flex items-center gap-1.5">

                <i class="fa-solid fa-gauge
                          text-slate-400">
                </i>

                Dashboard

            </a>


            <div class="w-8 h-8
                        rounded-full
                        bg-slate-200
                        text-slate-600
                        font-bold
                        flex items-center
                        justify-center
                        text-xs ml-2">

                WH

            </div>

        </div>

    </header>



    <!-- ===================================================== -->
    <!-- PAGE BODY -->
    <!-- ===================================================== -->

    <main class="p-8 space-y-6
                 overflow-y-auto">


        <!-- Breadcrumb -->

        <div class="text-xs text-slate-400
                    font-medium
                    flex items-center gap-2">

            <a href="warehouse-dashboard.jsp"
               class="hover:text-slate-600">

                Dashboard

            </a>

            <span>&rsaquo;</span>

            <span class="text-slate-600
                         font-semibold">

                Warehouses

            </span>

        </div>



        <!-- ================================================= -->
        <!-- PAGE HEADER -->
        <!-- ================================================= -->

        <div class="flex flex-col
                    sm:flex-row
                    sm:items-center
                    justify-between
                    gap-4">

            <div>

                <h3 class="text-xl
                           font-extrabold
                           text-slate-900
                           tracking-tight">

                    Warehouse Management

                </h3>

                <p class="text-xs
                          text-slate-500 mt-1">

                    Manage global warehouse locations
                    and inventory facilities.

                </p>

            </div>


            <!-- ADD BUTTON -->

            <button onclick="openWarehouseModal()"
                    class="bg-blue-600
                           hover:bg-blue-700
                           text-white
                           font-bold
                           px-4 py-2.5
                           rounded-xl
                           text-xs
                           flex items-center
                           gap-2
                           shadow-sm
                           transition-all">

                <i class="fa-solid fa-plus"></i>

                Add Warehouse

            </button>

        </div>



        <!-- ================================================= -->
        <!-- STAT CARDS -->
        <!-- ================================================= -->

        <div class="grid grid-cols-1
                    sm:grid-cols-2
                    lg:grid-cols-3 gap-4">


            <!-- TOTAL -->

            <div class="bg-white p-5
                        rounded-2xl
                        border border-slate-200/80
                        shadow-sm
                        flex items-center
                        justify-between">

                <div>

                    <p class="text-[11px]
                              font-bold
                              text-slate-400
                              uppercase
                              tracking-wider">

                        Total Warehouses

                    </p>

                    <p id="totalWarehouses"
                       class="text-2xl
                              font-black
                              text-slate-900
                              mt-1">

                        0

                    </p>

                </div>


                <div class="w-10 h-10
                            rounded-xl
                            bg-blue-50
                            text-blue-600
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-warehouse"></i>

                </div>

            </div>



            <!-- ACTIVE -->

            <div class="bg-white p-5
                        rounded-2xl
                        border border-slate-200/80
                        shadow-sm
                        flex items-center
                        justify-between">

                <div>

                    <p class="text-[11px]
                              font-bold
                              text-slate-400
                              uppercase
                              tracking-wider">

                        Active Warehouses

                    </p>

                    <p id="activeWarehouses"
                       class="text-2xl
                              font-black
                              text-emerald-600
                              mt-1">

                        0

                    </p>

                </div>


                <div class="w-10 h-10
                            rounded-xl
                            bg-emerald-50
                            text-emerald-600
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-circle-check"></i>

                </div>

            </div>



            <!-- INACTIVE -->

            <div class="bg-white p-5
                        rounded-2xl
                        border border-slate-200/80
                        shadow-sm
                        flex items-center
                        justify-between">

                <div>

                    <p class="text-[11px]
                              font-bold
                              text-slate-400
                              uppercase
                              tracking-wider">

                        Inactive Warehouses

                    </p>

                    <p id="inactiveWarehouses"
                       class="text-2xl
                              font-black
                              text-slate-500
                              mt-1">

                        0

                    </p>

                </div>


                <div class="w-10 h-10
                            rounded-xl
                            bg-slate-100
                            text-slate-500
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-circle-minus"></i>

                </div>

            </div>

        </div>



        <!-- ================================================= -->
        <!-- WAREHOUSE TABLE -->
        <!-- ================================================= -->

        <div class="bg-white
                    rounded-2xl
                    border border-slate-200/80
                    shadow-sm
                    overflow-hidden">


            <!-- TABLE HEADER -->

            <div class="p-6
                        border-b
                        border-slate-100
                        flex flex-col
                        sm:flex-row
                        sm:items-center
                        justify-between
                        gap-4">

                <div>

                    <h4 class="font-bold
                               text-base
                               text-slate-900">

                        Registered Warehouses

                    </h4>

                    <p class="text-xs
                              text-slate-400
                              mt-0.5">

                        All warehouse facilities
                        registered in GlobalTrade.

                    </p>

                </div>


                <!-- SEARCH -->

                <div class="relative
                            w-full sm:w-64">

                    <input type="text"
                           id="searchWarehouse"
                           onkeyup="searchWarehouses()"
                           placeholder="Search warehouses..."

                           class="w-full
                                  bg-slate-50
                                  border
                                  border-slate-200
                                  rounded-xl
                                  px-4 py-2
                                  pl-9
                                  text-xs
                                  text-slate-700
                                  focus:outline-none
                                  focus:border-blue-600
                                  focus:bg-white">

                    <i class="fa-solid
                              fa-magnifying-glass
                              absolute left-3 top-2.5
                              text-slate-400
                              text-xs">
                    </i>

                </div>

            </div>



            <!-- TABLE -->

            <div class="overflow-x-auto">

                <table class="w-full
                              text-left
                              text-xs
                              text-slate-600">

                    <thead class="bg-slate-50/80
                                  text-slate-400
                                  font-bold
                                  uppercase
                                  text-[10px]
                                  tracking-wider
                                  border-b
                                  border-slate-100">

                    <tr>

                        <th class="p-4 pl-6">
                            WAREHOUSE
                        </th>

                        <th class="p-4">
                            COUNTRY
                        </th>

                        <th class="p-4">
                            LOCATION
                        </th>

                        <th class="p-4">
                            STATUS
                        </th>

                        <th class="p-4 text-right">
                            ACTION
                        </th>

                    </tr>

                    </thead>


                    <tbody id="warehouseTable"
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
<!-- ADD WAREHOUSE MODAL -->
<!-- ========================================================= -->

<div id="warehouseModal"
     class="fixed inset-0
            bg-slate-900/40
            backdrop-blur-sm
            hidden
            items-center
            justify-center
            z-50
            p-4">


    <div class="bg-white
                w-full max-w-md
                rounded-2xl
                shadow-xl
                overflow-hidden">


        <!-- MODAL HEADER -->

        <div class="px-6 py-5
                    border-b
                    border-slate-100
                    flex items-center
                    justify-between">

            <div>

                <h3 class="font-bold
                           text-slate-900">

                    Add Warehouse

                </h3>

                <p class="text-[11px]
                          text-slate-400 mt-1">

                    Register a new warehouse facility.

                </p>

            </div>


            <button onclick="closeWarehouseModal()"
                    class="w-8 h-8
                           rounded-lg
                           bg-slate-100
                           text-slate-500
                           hover:bg-slate-200">

                <i class="fa-solid fa-xmark"></i>

            </button>

        </div>



        <!-- FORM -->

        <form id="warehouseForm"
              onsubmit="addWarehouse(event)"
              class="p-6 space-y-4">

            <!-- NAME -->

            <div>

                <label class="block
                              text-[11px]
                              font-bold
                              text-slate-600
                              mb-1.5">

                    Warehouse Name

                </label>

                <input type="text"
                       id="warehouseName"
                       required
                       maxlength="45"
                       placeholder="Colombo Main Warehouse"

                       class="w-full
                              border
                              border-slate-200
                              rounded-xl
                              px-3 py-2.5
                              text-xs
                              focus:outline-none
                              focus:border-blue-600">

            </div>



            <!-- COUNTRY -->

            <div>

                <label class="block
                              text-[11px]
                              font-bold
                              text-slate-600
                              mb-1.5">

                    Country

                </label>

                <select id="warehouseCountry"
                        required

                        class="w-full
                               border
                               border-slate-200
                               rounded-xl
                               px-3 py-2.5
                               text-xs
                               bg-white
                               focus:outline-none
                               focus:border-blue-600">

                    <option value="">
                        Select Country
                    </option>

                </select>

            </div>



            <!-- LOCATION -->

            <div>

                <label class="block
                              text-[11px]
                              font-bold
                              text-slate-600
                              mb-1.5">

                    Location

                </label>

                <input type="text"
                       id="warehouseLocation"
                       required
                       maxlength="45"
                       placeholder="Colombo"

                       class="w-full
                              border
                              border-slate-200
                              rounded-xl
                              px-3 py-2.5
                              text-xs
                              focus:outline-none
                              focus:border-blue-600">

            </div>



            <!-- STATUS -->

            <div>

                <label class="block
                              text-[11px]
                              font-bold
                              text-slate-600
                              mb-1.5">

                    Status

                </label>

            </div>



            <!-- BUTTONS -->

            <div class="flex gap-3 pt-3">

                <button type="button"
                        onclick="closeWarehouseModal()"

                        class="flex-1
                               px-4 py-2.5
                               rounded-xl
                               text-xs
                               font-bold
                               text-slate-600
                               bg-slate-100
                               hover:bg-slate-200">

                    Cancel

                </button>


                <button type="submit"

                        class="flex-1
                               px-4 py-2.5
                               rounded-xl
                               text-xs
                               font-bold
                               text-white
                               bg-blue-600
                               hover:bg-blue-700">

                    Add Warehouse

                </button>

            </div>

        </form>

    </div>

</div>



<!-- ========================================================= -->
<!-- JAVASCRIPT -->
<!-- ========================================================= -->

<script src="../assets/js/warehouse-management.js"></script>

<script src="../assets/js/logout.js"></script>


</body>

</html>

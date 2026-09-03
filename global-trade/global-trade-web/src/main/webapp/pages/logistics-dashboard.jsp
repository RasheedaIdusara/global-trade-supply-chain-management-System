<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>GlobalTrade - Shipment Management</title>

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


<body class="bg-slate-100 text-slate-800
             font-sans antialiased
             min-h-screen flex">


<!-- ========================================================= -->
<!-- SIDEBAR -->
<!-- ========================================================= -->

<aside class="w-64 bg-white border-r border-slate-200
              flex flex-col shrink-0
              hidden md:flex min-h-screen">


    <!-- LOGO -->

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



    <!-- LOGGED USER -->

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

            Logistics Management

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



    <!-- NAVIGATION -->

    <nav class="px-4 space-y-1">


        <!-- DASHBOARD -->

        <a href="index.html"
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



        <!-- SUPPLIERS -->

        <a href="supplier-management.html"
           class="flex items-center gap-3
                  px-4 py-2.5
                  rounded-xl
                  text-xs font-semibold
                  text-slate-500
                  hover:bg-slate-50
                  hover:text-slate-800
                  transition-all">

            <i class="fa-solid fa-handshake w-4"></i>

            Suppliers

        </a>



        <!-- VENDOR PERFORMANCE -->

        <a href="vendor-performance.html"
           class="flex items-center gap-3
                  px-4 py-2.5
                  rounded-xl
                  text-xs font-semibold
                  text-slate-500
                  hover:bg-slate-50
                  hover:text-slate-800
                  transition-all">

            <i class="fa-solid fa-chart-line w-4"></i>

            Vendor Performance

        </a>



        <!-- WAREHOUSES -->

        <a href="warehouse-management.html"
           class="flex items-center gap-3
                  px-4 py-2.5
                  rounded-xl
                  text-xs font-semibold
                  text-slate-500
                  hover:bg-slate-50
                  hover:text-slate-800
                  transition-all">

            <i class="fa-solid fa-warehouse w-4"></i>

            Warehouses

        </a>



        <!-- ACTIVE -->

        <a href="shipment-management.html"
           class="flex items-center gap-3
                  px-4 py-2.5
                  rounded-xl
                  text-xs font-bold
                  bg-blue-50
                  text-blue-700">

            <i class="fa-solid fa-truck-fast w-4"></i>

            Shipments

        </a>

    </nav>



    <!-- LOGOUT -->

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

                Shipment Management

            </h2>

            <p class="text-[11px]
                      text-slate-400">

                Monitor and update supply chain shipments

            </p>

        </div>



        <div class="flex items-center gap-3">


            <a href="index.html"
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

                LG

            </div>

        </div>

    </header>



    <!-- ===================================================== -->
    <!-- PAGE BODY -->
    <!-- ===================================================== -->

    <main class="p-8 space-y-6
                 overflow-y-auto">


        <!-- BREADCRUMB -->

        <div class="text-xs text-slate-400
                    font-medium
                    flex items-center gap-2">

            <a href="index.html"
               class="hover:text-slate-600">

                Dashboard

            </a>

            <span>&rsaquo;</span>

            <span class="text-slate-600
                         font-semibold">

                Shipments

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

                    Shipment Management

                </h3>

                <p class="text-xs
                          text-slate-500 mt-1">

                    Monitor shipment progress and update
                    delivery status.

                </p>

            </div>


            <!-- REFRESH BUTTON -->

            <button onclick="loadShipments()"
                    class="bg-white
                           border border-slate-200
                           hover:bg-slate-50
                           text-slate-700
                           font-bold
                           px-4 py-2.5
                           rounded-xl
                           text-xs
                           flex items-center
                           gap-2
                           shadow-sm
                           transition-all">

                <i class="fa-solid fa-rotate-right"></i>

                Refresh

            </button>

        </div>



        <!-- ================================================= -->
        <!-- STAT CARDS -->
        <!-- ================================================= -->

        <div class="grid grid-cols-1
                    sm:grid-cols-2
                    lg:grid-cols-4 gap-4">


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

                        Total Shipments

                    </p>

                    <p id="totalShipments"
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

                    <i class="fa-solid fa-truck-fast"></i>

                </div>

            </div>



            <!-- CREATED -->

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

                        Created

                    </p>

                    <p id="createdShipments"
                       class="text-2xl
                              font-black
                              text-blue-600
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

                    <i class="fa-solid fa-box"></i>

                </div>

            </div>



            <!-- IN TRANSIT -->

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

                        In Transit

                    </p>

                    <p id="transitShipments"
                       class="text-2xl
                              font-black
                              text-amber-600
                              mt-1">

                        0

                    </p>

                </div>


                <div class="w-10 h-10
                            rounded-xl
                            bg-amber-50
                            text-amber-600
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-route"></i>

                </div>

            </div>



            <!-- DELIVERED -->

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

                        Delivered

                    </p>

                    <p id="deliveredShipments"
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

        </div>



        <!-- ================================================= -->
        <!-- SHIPMENT TABLE -->
        <!-- ================================================= -->

        <div class="bg-white
                    rounded-2xl
                    border border-slate-200/80
                    shadow-sm
                    overflow-hidden">


            <!-- HEADER -->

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

                        Registered Shipments

                    </h4>

                    <p class="text-xs
                              text-slate-400
                              mt-0.5">

                        Monitor and update shipment status.

                    </p>

                </div>



                <!-- SEARCH -->

                <div class="relative
                            w-full sm:w-64">

                    <input type="text"
                           id="searchShipment"
                           onkeyup="searchShipments()"
                           placeholder="Search shipments..."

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
                            SHIPMENT
                        </th>

                        <th class="p-4">
                            PURCHASE ORDER
                        </th>

                        <th class="p-4">
                            CARRIER
                        </th>

                        <th class="p-4">
                            DATE
                        </th>

                        <th class="p-4">
                            STATUS
                        </th>

                    </tr>

                    </thead>



                    <tbody id="shipmentTable"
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
<!-- JAVASCRIPT -->
<!-- ========================================================= -->

<script src="../assets/js/logistics-dashboard.js"></script>

<script src="../assets/js/logout.js"></script>


</body>

</html>
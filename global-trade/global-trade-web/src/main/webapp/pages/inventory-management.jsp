<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>GlobalTrade - Inventory Management</title>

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


<!-- =========================================================
     SIDEBAR
========================================================= -->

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


    <!-- NAVIGATION -->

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


        <a href="warehouse-management.jsp"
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


        <a href="inventory-management.jsp"
           class="flex items-center gap-3
                  px-4 py-2.5
                  rounded-xl
                  text-xs font-bold
                  bg-blue-50
                  text-blue-600">

            <i class="fa-solid fa-boxes-stacked w-4"></i>

            Inventory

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



<!-- =========================================================
     MAIN
========================================================= -->

<div class="flex-1 flex flex-col min-w-0">


    <!-- =====================================================
         TOP NAVBAR
    ===================================================== -->

    <header class="h-16 bg-white
                   border-b border-slate-200
                   px-8 flex items-center
                   justify-between
                   sticky top-0 z-10">

        <div>

            <h2 class="text-sm font-bold
                       text-slate-800">

                Inventory Management

            </h2>

            <p class="text-[11px]
                      text-slate-400">

                Monitor warehouse stock and manage
                inventory levels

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



    <!-- =====================================================
         PAGE BODY
    ===================================================== -->

    <main class="p-8 space-y-6
                 overflow-y-auto">


        <!-- BREADCRUMB -->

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

                Inventory

            </span>

        </div>



        <!-- =================================================
             PAGE HEADER
        ================================================= -->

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

                    Inventory Management

                </h3>

                <p class="text-xs
                          text-slate-500 mt-1">

                    Monitor stock levels and manage
                    warehouse inventory.

                </p>

            </div>


            <button onclick="openOrderModal()"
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

                <i class="fa-solid fa-cart-plus"></i>

                Create Purchase Order & Shipments

            </button>

        </div>



        <!-- =================================================
             CURRENT WAREHOUSE
        ================================================= -->

        <div class="bg-white
                    rounded-2xl
                    border border-slate-200/80
                    shadow-sm
                    p-5
                    flex items-center
                    justify-between">

            <div class="flex items-center gap-4">

                <div class="w-11 h-11
                            rounded-xl
                            bg-blue-50
                            text-blue-600
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-warehouse"></i>

                </div>


                <div>

                    <p class="text-[10px]
                              uppercase
                              font-bold
                              text-slate-400
                              tracking-wider">

                        Current Warehouse

                    </p>


                    <p id="warehouseName"
                       class="text-sm
                              font-extrabold
                              text-slate-900">

                        Loading...

                    </p>


                    <p id="warehouseCode"
                       class="text-[10px]
                              text-slate-400
                              mt-0.5">

                        -

                    </p>

                </div>

            </div>


            <span class="px-3 py-1
                         rounded-full
                         bg-emerald-100
                         text-emerald-700
                         text-[10px]
                         font-bold">

                ACTIVE

            </span>

        </div>



        <!-- =================================================
             STATISTICS
        ================================================= -->

        <div class="grid grid-cols-1
                    sm:grid-cols-2
                    lg:grid-cols-4 gap-4">


            <!-- TOTAL ITEMS -->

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

                        Total Items

                    </p>

                    <p id="totalItems"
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

                    <i class="fa-solid fa-boxes-stacked"></i>

                </div>

            </div>


            <!-- TOTAL STOCK -->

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

                        Total Stock

                    </p>

                    <p id="totalStock"
                       class="text-2xl
                              font-black
                              text-slate-900
                              mt-1">

                        0

                    </p>

                </div>


                <div class="w-10 h-10
                            rounded-xl
                            bg-indigo-50
                            text-indigo-600
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-cubes"></i>

                </div>

            </div>


            <!-- LOW STOCK -->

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

                        Low Stock

                    </p>

                    <p id="lowStock"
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

                    <i class="fa-solid fa-triangle-exclamation"></i>

                </div>

            </div>


            <!-- OUT OF STOCK -->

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

                        Out of Stock

                    </p>

                    <p id="outOfStock"
                       class="text-2xl
                              font-black
                              text-red-600
                              mt-1">

                        0

                    </p>

                </div>


                <div class="w-10 h-10
                            rounded-xl
                            bg-red-50
                            text-red-600
                            flex items-center
                            justify-center">

                    <i class="fa-solid fa-box-open"></i>

                </div>

            </div>

        </div>



        <!-- =================================================
             INVENTORY TABLE
        ================================================= -->

        <div class="bg-white
                    rounded-2xl
                    border border-slate-200/80
                    shadow-sm
                    overflow-hidden">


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

                        Warehouse Inventory

                    </h4>

                    <p class="text-xs
                              text-slate-400
                              mt-0.5">

                        Current stock available
                        in this warehouse.

                    </p>

                </div>


                <!-- SEARCH -->

                <div class="relative
                            w-full sm:w-64">

                    <input type="text"
                           id="searchInventory"
                           onkeyup="searchInventory()"
                           placeholder="Search inventory..."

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
                            PRODUCT
                        </th>

                        <th class="p-4">
                            CATEGORY
                        </th>

                        <th class="p-4">
                            QUANTITY
                        </th>

                        <th class="p-4">
                            REORDER LEVEL
                        </th>

                        <th class="p-4">
                            STATUS
                        </th>

                        <th class="p-4 text-right">
                            ACTION
                        </th>

                    </tr>

                    </thead>


                    <tbody id="inventoryTable"
                           class="divide-y
                                  divide-slate-100
                                  font-medium">

                    </tbody>

                </table>

            </div>

        </div>

    </main>

</div>



<!-- =========================================================
     CREATE PURCHASE ORDER MODAL
========================================================= -->

<div id="orderModal"
     class="fixed inset-0
            bg-slate-900/40
            backdrop-blur-sm
            hidden
            items-center
            justify-center
            z-50
            p-4">


    <div class="bg-white
                w-full max-w-3xl
                rounded-2xl
                shadow-xl
                overflow-hidden
                max-h-[90vh]
                overflow-y-auto">


        <!-- MODAL HEADER -->

        <div class="px-6 py-5
                    border-b
                    border-slate-100
                    flex items-center
                    justify-between">

            <div>

                <h3 class="font-bold
                           text-slate-900">

                    Create Purchase

                </h3>

                <p class="text-[11px]
                          text-slate-400 mt-1">

                    Order stock from an approved supplier.

                </p>

            </div>


            <button onclick="closeOrderModal()"
                    class="w-8 h-8
                           rounded-lg
                           bg-slate-100
                           text-slate-500
                           hover:bg-slate-200">

                <i class="fa-solid fa-xmark"></i>

            </button>

        </div>



        <!-- FORM -->

        <form id="purchaseOrderForm"
              onsubmit="createPurchaseOrder(event)"
              class="p-6 space-y-5">


            <!-- DESTINATION -->

            <div class="bg-blue-50
                        border border-blue-100
                        rounded-xl
                        p-4">

                <p class="text-[10px]
                          uppercase
                          font-bold
                          text-blue-500
                          tracking-wider">

                    Destination Warehouse

                </p>


                <div class="flex items-center gap-3 mt-2">

                    <div class="w-9 h-9
                                rounded-lg
                                bg-white
                                text-blue-600
                                flex items-center
                                justify-center">

                        <i class="fa-solid fa-warehouse"></i>

                    </div>


                    <div>

                        <p id="orderWarehouseName"
                           class="text-xs
                                  font-bold
                                  text-slate-900">

                            Loading...

                        </p>

                        <p id="orderWarehouseCode"
                           class="text-[10px]
                                  text-slate-400">

                            -

                        </p>

                    </div>

                </div>

            </div>



            <!-- SUPPLIER -->

            <div>

                <label class="block
                              text-[11px]
                              font-bold
                              text-slate-600
                              mb-1.5">

                    Supplier

                </label>


                <select id="orderSupplier"
                        onchange="loadSupplierProducts()"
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
                        Select Supplier
                    </option>

                </select>

            </div>



            <!-- =================================================
                 SUPPLIER PRODUCTS
            ================================================= -->

            <div class="border
                        border-slate-200
                        rounded-xl
                        overflow-hidden">


                <div class="px-4 py-3
                            bg-slate-50
                            border-b
                            border-slate-200">

                    <h4 class="text-xs
                               font-bold
                               text-slate-800">

                        Supplier Products

                    </h4>

                    <p class="text-[10px]
                              text-slate-400
                              mt-0.5">

                        Available products, prices and
                        delivery lead times.

                    </p>

                </div>


                <div class="overflow-x-auto">

                    <table class="w-full
                                  text-left
                                  text-xs">

                        <thead class="bg-white
                                      text-[10px]
                                      uppercase
                                      font-bold
                                      text-slate-400">

                        <tr>

                            <th class="p-3">
                                PRODUCT
                            </th>

                            <th class="p-3">
                                CODE
                            </th>

                            <th class="p-3">
                                UNIT PRICE
                            </th>

                            <!-- NEW -->

                            <th class="p-3">
                                LEAD TIME
                            </th>

                            <th class="p-3">
                                ACTION
                            </th>

                        </tr>

                        </thead>


                        <tbody id="supplierProductsTable"
                               class="divide-y
                                      divide-slate-100">

                        <tr>

                            <td colspan="5"
                                class="p-8
                                       text-center
                                       text-slate-400">

                                <i class="fa-solid
                                          fa-box-open
                                          text-xl
                                          mb-2">
                                </i>

                                <p class="text-xs">

                                    Select a supplier
                                    to view products.

                                </p>

                            </td>

                        </tr>

                        </tbody>

                    </table>

                </div>

            </div>



            <!-- =================================================
                 SELECTED PRODUCT
            ================================================= -->

            <div class="grid
                        grid-cols-1
                        sm:grid-cols-4
                        gap-4">


                <!-- PRODUCT -->

                <div>

                    <label class="block
                                  text-[11px]
                                  font-bold
                                  text-slate-600
                                  mb-1.5">

                        Selected Product

                    </label>

                    <input type="text"
                           id="selectedProduct"
                           readonly
                           placeholder="Select product"

                           class="w-full
                                  border
                                  border-slate-200
                                  bg-slate-50
                                  rounded-xl
                                  px-3 py-2.5
                                  text-xs
                                  focus:outline-none">

                </div>



                <!-- QUANTITY -->

                <div>

                    <label class="block
                                  text-[11px]
                                  font-bold
                                  text-slate-600
                                  mb-1.5">

                        Quantity

                    </label>

                    <input type="number"
                           id="orderQuantity"
                           min="1"
                           required
                           placeholder="500"

                           class="w-full
                                  border
                                  border-slate-200
                                  rounded-xl
                                  px-3 py-2.5
                                  text-xs
                                  focus:outline-none
                                  focus:border-blue-600">

                </div>



                <!-- UNIT PRICE -->

                <div>

                    <label class="block
                                  text-[11px]
                                  font-bold
                                  text-slate-600
                                  mb-1.5">

                        Unit Price

                    </label>

                    <input type="number"
                           id="orderUnitPrice"
                           step="0.01"
                           readonly
                           placeholder="0.00"

                           class="w-full
                                  border
                                  border-slate-200
                                  bg-slate-50
                                  rounded-xl
                                  px-3 py-2.5
                                  text-xs
                                  focus:outline-none">

                </div>



                <!-- NEW: LEAD TIME -->

                <div>

                    <label class="block
                                  text-[11px]
                                  font-bold
                                  text-slate-600
                                  mb-1.5">

                        Lead Time

                    </label>

                    <input type="text"
                           id="orderLeadTime"
                           readonly
                           placeholder="Select product"

                           class="w-full
                                  border
                                  border-slate-200
                                  bg-slate-50
                                  rounded-xl
                                  px-3 py-2.5
                                  text-xs
                                  focus:outline-none">

                </div>

            </div>

            <!-- =================================================
     CARRIER
================================================= -->

            <div>

                <label class="block
                  text-[11px]
                  font-bold
                  text-slate-600
                  mb-1.5">

                    Carrier

                </label>


                <select id="orderCarrier"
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
                        Select Carrier
                    </option>

                </select>

            </div>



            <!-- BUTTONS -->

            <div class="flex gap-3 pt-3">

                <button type="button"
                        onclick="closeOrderModal()"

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

                    <i class="fa-solid fa-cart-plus mr-1"></i>

                    Create Purchase Order & Shipment

                </button>

            </div>

        </form>

    </div>

</div>



<!-- JAVASCRIPT -->

<script src="../assets/js/inventory-management.js"></script>

<script src="../assets/js/logout.js"></script>


</body>

</html>

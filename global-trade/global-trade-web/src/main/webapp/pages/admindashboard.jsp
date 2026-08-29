<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GlobalTrade - Admin Dashboard</title>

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

<body class="bg-slate-100 text-slate-800 min-h-screen">

<!-- MOBILE HEADER -->
<header class="md:hidden bg-white border-b border-slate-200 px-4 py-3 flex items-center justify-between">
    <div class="flex items-center gap-2">
        <div class="w-9 h-9 rounded-lg bg-brand-600 text-white flex items-center justify-center">
            <i class="fa-solid fa-boxes-packing"></i>
        </div>
        <div>
            <h1 class="font-extrabold text-sm">GLOBALTRADE</h1>
            <p class="text-[9px] text-slate-400 uppercase">Admin Portal</p>
        </div>
    </div>

    <button onclick="toggleMobileMenu()"
            class="w-9 h-9 rounded-lg bg-slate-100 text-slate-600">
        <i class="fa-solid fa-bars"></i>
    </button>
</header>

<div class="min-h-screen flex">

    <!-- SIDEBAR -->
    <aside id="sidebar"
           class="w-64 bg-white border-r border-slate-200 flex flex-col
                  fixed md:static inset-y-0 left-0 z-40
                  -translate-x-full md:translate-x-0 transition-transform duration-200">

        <!-- LOGO -->
        <div class="h-16 px-5 border-b border-slate-100 flex items-center gap-3">
            <div class="w-9 h-9 rounded-lg bg-brand-600 text-white flex items-center justify-center">
                <i class="fa-solid fa-boxes-packing"></i>
            </div>
            <div>
                <h1 class="font-extrabold text-sm tracking-wide">GLOBALTRADE</h1>
                <p class="text-[9px] text-brand-600 uppercase font-bold tracking-widest">
                    Admin Portal
                </p>
            </div>
        </div>

        <!-- ADMIN INFO -->
        <div class="mx-4 mt-4 p-3 rounded-xl bg-slate-50 border border-slate-200">
            <p class="text-[10px] uppercase text-slate-400 font-bold">Logged in as</p>
            <p class="text-sm font-bold text-slate-800 mt-1">System Administrator</p>
            <span class="inline-block mt-1 text-[10px] font-bold text-emerald-600">
                ● ALL ACCESS
            </span>
        </div>

        <!-- NAVIGATION -->
        <nav class="px-3 mt-5 space-y-1 text-sm font-medium">

            <a href="admindashboard.jsp"
               class="flex items-center gap-3 px-3 py-2.5 rounded-lg bg-brand-50 text-brand-700 font-semibold">
                <i class="fa-solid fa-chart-line w-4"></i>
                Dashboard
            </a>

            <a href="usersmanagement.jsp"
               class="flex items-center gap-3 px-3 py-2.5 rounded-lg text-slate-600 hover:bg-slate-50 hover:text-brand-700">
                <i class="fa-solid fa-users w-4"></i>
                User Management
            </a>

            <a href="#shipments"
               class="flex items-center gap-3 px-3 py-2.5 rounded-lg text-slate-600 hover:bg-slate-50 hover:text-brand-700">
                <i class="fa-solid fa-truck-fast w-4"></i>
                Shipments
            </a>

            <a href="#inventory"
               class="flex items-center gap-3 px-3 py-2.5 rounded-lg text-slate-600 hover:bg-slate-50 hover:text-brand-700">
                <i class="fa-solid fa-boxes-stacked w-4"></i>
                Inventory
            </a>

            <a href="supplier-dashboard.jsp"
               class="flex items-center gap-3 px-3 py-2.5 rounded-lg text-slate-600 hover:bg-slate-50 hover:text-brand-700">
                <i class="fa-solid fa-handshake w-4"></i>
                Suppliers
            </a>

            <a href="#audit"
               class="flex items-center gap-3 px-3 py-2.5 rounded-lg text-slate-600 hover:bg-slate-50 hover:text-brand-700">
                <i class="fa-solid fa-clipboard-list w-4"></i>
                Audit Logs
            </a>
        </nav>

        <!-- LOGOUT -->
        <div class="mt-auto p-4 border-t border-slate-100">
            <button onclick="logout();"
               class="flex items-center gap-3 px-3 py-2.5 rounded-lg
                      text-slate-500 hover:bg-rose-50 hover:text-rose-600 text-sm font-semibold">
                <i class="fa-solid fa-right-from-bracket"></i>
                Logout
            </button>
        </div>
    </aside>

    <!-- MAIN -->
    <main class="flex-1 min-w-0">

        <!-- TOP BAR -->
        <header class="h-16 bg-white border-b border-slate-200 px-5 md:px-8
                       flex items-center justify-between sticky top-0 z-20">

            <div>
                <h2 class="font-bold text-slate-900">Admin Dashboard</h2>
                <p class="text-[11px] text-slate-400">
                    Global Trade Management System
                </p>
            </div>

            <div class="flex items-center gap-3">
                <span class="hidden sm:inline-flex items-center gap-2
                             text-[11px] font-semibold text-emerald-600">
                    <span class="w-2 h-2 rounded-full bg-emerald-500"></span>
                    System Online
                </span>

                <div class="w-9 h-9 rounded-full bg-slate-200 flex items-center justify-center
                            text-xs font-bold text-slate-600">
                    AD
                </div>
            </div>
        </header>

        <!-- CONTENT -->
        <section class="p-5 md:p-8 space-y-6">

            <!-- PAGE INTRO -->
            <div>
                <h3 class="text-lg font-bold text-slate-900">Welcome, Administrator</h3>
                <p class="text-sm text-slate-500 mt-1">
                    Monitor and manage the GlobalTrade supply chain system.
                </p>
            </div>

            <!-- STAT CARDS -->
            <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">

                <div class="bg-white rounded-xl border border-slate-200 p-5">
                    <div class="flex items-center justify-between">
                        <p class="text-xs font-semibold text-slate-500">Active Shipments</p>
                        <div class="w-9 h-9 rounded-lg bg-blue-50 text-blue-600 flex items-center justify-center">
                            <i class="fa-solid fa-truck"></i>
                        </div>
                    </div>
                    <p class="text-2xl font-extrabold text-slate-900 mt-3">42</p>
                    <p class="text-[11px] text-slate-400 mt-1">Currently in transit</p>
                </div>

                <div class="bg-white rounded-xl border border-slate-200 p-5">
                    <div class="flex items-center justify-between">
                        <p class="text-xs font-semibold text-slate-500">Low Stock Items</p>
                        <div class="w-9 h-9 rounded-lg bg-amber-50 text-amber-600 flex items-center justify-center">
                            <i class="fa-solid fa-box-open"></i>
                        </div>
                    </div>
                    <p class="text-2xl font-extrabold text-slate-900 mt-3">08</p>
                    <p class="text-[11px] text-amber-600 mt-1">Requires attention</p>
                </div>

                <div class="bg-white rounded-xl border border-slate-200 p-5">
                    <div class="flex items-center justify-between">
                        <p class="text-xs font-semibold text-slate-500">Pending Customs</p>
                        <div class="w-9 h-9 rounded-lg bg-purple-50 text-purple-600 flex items-center justify-center">
                            <i class="fa-solid fa-file-circle-check"></i>
                        </div>
                    </div>
                    <p class="text-2xl font-extrabold text-slate-900 mt-3">03</p>
                    <p class="text-[11px] text-slate-400 mt-1">Awaiting clearance</p>
                </div>

                <div class="bg-white rounded-xl border border-slate-200 p-5">
                    <div class="flex items-center justify-between">
                        <p class="text-xs font-semibold text-slate-500">Active Suppliers</p>
                        <div class="w-9 h-9 rounded-lg bg-emerald-50 text-emerald-600 flex items-center justify-center">
                            <i class="fa-solid fa-handshake"></i>
                        </div>
                    </div>
                    <p class="text-2xl font-extrabold text-slate-900 mt-3">12</p>
                    <p class="text-[11px] text-slate-400 mt-1">Registered suppliers</p>
                </div>

            </div>

            <!-- QUICK ACCESS -->
            <div>
                <div class="flex items-center justify-between mb-3">
                    <h3 class="font-bold text-sm text-slate-800">Quick Access</h3>
                    <span class="text-[11px] text-slate-400">Admin modules</span>
                </div>

                <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">

                    <a href="user-management.html"
                       class="bg-white border border-slate-200 rounded-xl p-4 hover:border-brand-500 hover:shadow-sm transition">
                        <i class="fa-solid fa-users text-brand-600"></i>
                        <h4 class="font-bold text-sm mt-3">User Management</h4>
                        <p class="text-xs text-slate-400 mt-1">
                            Register users and manage account status.
                        </p>
                    </a>

                    <a href="#shipments"
                       class="bg-white border border-slate-200 rounded-xl p-4 hover:border-brand-500 hover:shadow-sm transition">
                        <i class="fa-solid fa-truck-fast text-blue-600"></i>
                        <h4 class="font-bold text-sm mt-3">Shipments</h4>
                        <p class="text-xs text-slate-400 mt-1">
                            Monitor shipment status and carriers.
                        </p>
                    </a>

                    <a href="#inventory"
                       class="bg-white border border-slate-200 rounded-xl p-4 hover:border-brand-500 hover:shadow-sm transition">
                        <i class="fa-solid fa-boxes-stacked text-amber-600"></i>
                        <h4 class="font-bold text-sm mt-3">Inventory</h4>
                        <p class="text-xs text-slate-400 mt-1">
                            Monitor stock and warehouse inventory.
                        </p>
                    </a>

                    <a href="#audit"
                       class="bg-white border border-slate-200 rounded-xl p-4 hover:border-brand-500 hover:shadow-sm transition">
                        <i class="fa-solid fa-clipboard-list text-purple-600"></i>
                        <h4 class="font-bold text-sm mt-3">Audit Logs</h4>
                        <p class="text-xs text-slate-400 mt-1">
                            Review system actions recorded by interceptors.
                        </p>
                    </a>

                </div>
            </div>

            <!-- RECENT ACTIVITY -->
            <div class="bg-white rounded-xl border border-slate-200 overflow-hidden">

                <div class="px-5 py-4 border-b border-slate-100 flex items-center justify-between">
                    <div>
                        <h3 class="font-bold text-sm text-slate-800">Recent Activity</h3>
                        <p class="text-[11px] text-slate-400 mt-0.5">
                            Latest system operations
                        </p>
                    </div>

                    <a href="#audit"
                       class="text-xs font-semibold text-brand-600 hover:text-brand-700">
                        View Audit Logs
                    </a>
                </div>

                <div class="overflow-x-auto">
                    <table class="w-full text-left text-xs">
                        <thead class="bg-slate-50 border-b border-slate-100">
                        <tr>
                            <th class="px-5 py-3 font-bold text-slate-500">Action</th>
                            <th class="px-5 py-3 font-bold text-slate-500">User</th>
                            <th class="px-5 py-3 font-bold text-slate-500">Module</th>
                            <th class="px-5 py-3 font-bold text-slate-500">Time</th>
                            <th class="px-5 py-3 font-bold text-slate-500">Status</th>
                        </tr>
                        </thead>

                        <tbody class="divide-y divide-slate-100">
                        <tr class="hover:bg-slate-50">
                            <td class="px-5 py-3 font-semibold text-slate-700">Created Shipment</td>
                            <td class="px-5 py-3">Logistics Officer</td>
                            <td class="px-5 py-3">Shipments</td>
                            <td class="px-5 py-3 text-slate-400">18:40</td>
                            <td class="px-5 py-3">
                                <span class="px-2 py-1 rounded bg-emerald-50 text-emerald-600 font-bold">
                                    SUCCESS
                                </span>
                            </td>
                        </tr>

                        <tr class="hover:bg-slate-50">
                            <td class="px-5 py-3 font-semibold text-slate-700">Updated Inventory</td>
                            <td class="px-5 py-3">Warehouse Manager</td>
                            <td class="px-5 py-3">Inventory</td>
                            <td class="px-5 py-3 text-slate-400">18:45</td>
                            <td class="px-5 py-3">
                                <span class="px-2 py-1 rounded bg-emerald-50 text-emerald-600 font-bold">
                                    SUCCESS
                                </span>
                            </td>
                        </tr>

                        <tr class="hover:bg-slate-50">
                            <td class="px-5 py-3 font-semibold text-slate-700">Customs Update</td>
                            <td class="px-5 py-3">Customs Officer</td>
                            <td class="px-5 py-3">Customs</td>
                            <td class="px-5 py-3 text-slate-400">18:50</td>
                            <td class="px-5 py-3">
                                <span class="px-2 py-1 rounded bg-amber-50 text-amber-600 font-bold">
                                    PENDING
                                </span>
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
        document.getElementById('sidebar').classList.toggle('-translate-x-full');
    }
</script>
<script src="../assets/js/logout.js"></script>

</body>
</html>

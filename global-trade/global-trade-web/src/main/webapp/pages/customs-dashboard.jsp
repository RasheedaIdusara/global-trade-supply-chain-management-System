<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>GlobalTrade - Customs Management</title>

    <script src="https://cdn.tailwindcss.com"></script>

    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

    <style>

        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Inter, system-ui, -apple-system, BlinkMacSystemFont,
            "Segoe UI", sans-serif;
            background: #f1f5f9;
            color: #0f172a;
        }

        .sidebar {
            width: 230px;
            position: fixed;
            left: 0;
            top: 0;
            bottom: 0;
            background: #ffffff;
            border-right: 1px solid #e2e8f0;
        }

        .main {
            margin-left: 230px;
        }

        .topbar {
            height: 59px;
            background: white;
            border-bottom: 1px solid #e2e8f0;
        }

        .nav-item {
            display: flex;
            align-items: center;
            gap: 13px;
            padding: 10px 15px;
            margin: 4px 14px;
            border-radius: 11px;
            color: #475569;
            font-size: 13px;
            text-decoration: none;
        }

        .nav-item:hover {
            background: #f1f5f9;
        }

        .nav-item.active {
            background: #eff6ff;
            color: #2563eb;
            font-weight: 600;
        }

        .nav-item i {
            width: 16px;
            text-align: center;
        }

        .content {
            padding: 30px;
        }

        .card {
            background: white;
            border: 1px solid #e2e8f0;
            border-radius: 15px;
            box-shadow: 0 1px 2px rgba(15, 23, 42, 0.03);
        }

        .table-header {
            background: #f8fafc;
            border-top: 1px solid #eef2f7;
            border-bottom: 1px solid #eef2f7;
        }

        .table-header th {
            padding: 13px 22px;
            text-align: left;
            font-size: 10px;
            color: #718096;
            font-weight: 600;
            letter-spacing: .04em;
            text-transform: uppercase;
        }

        .table-body td {
            padding: 16px 22px;
            font-size: 12px;
            border-bottom: 1px solid #f1f5f9;
        }

        .status-badge {
            display: inline-flex;
            align-items: center;
            gap: 6px;
            padding: 5px 10px;
            border-radius: 999px;
            font-size: 10px;
            font-weight: 600;
        }

        .status-pending {
            background: #fff7ed;
            color: #ea580c;
        }

        .status-cleared {
            background: #ecfdf5;
            color: #059669;
        }

        .status-review {
            background: #eff6ff;
            color: #2563eb;
        }

        .status-rejected {
            background: #fef2f2;
            color: #dc2626;
        }

        .btn-primary {
            background: #2563eb;
            color: white;
            border: none;
            padding: 8px 13px;
            border-radius: 8px;
            font-size: 11px;
            font-weight: 600;
            cursor: pointer;
        }

        .btn-primary:hover {
            background: #1d4ed8;
        }

        .btn-primary:disabled {
            opacity: .5;
            cursor: not-allowed;
        }

        .btn-refresh {
            background: white;
            border: 1px solid #dbe3ee;
            color: #334155;
            padding: 9px 15px;
            border-radius: 10px;
            font-size: 12px;
            font-weight: 600;
            cursor: pointer;
        }

        .btn-refresh:hover {
            background: #f8fafc;
        }

        .status-select {
            border: 1px solid #dbe3ee;
            border-radius: 8px;
            padding: 7px 10px;
            font-size: 11px;
            color: #334155;
            background: white;
            outline: none;
        }

        .status-select:focus {
            border-color: #2563eb;
        }

        .empty-row {
            text-align: center;
            padding: 35px !important;
            color: #94a3b8;
        }

        @media (max-width: 900px) {

            .sidebar {
                width: 190px;
            }

            .main {
                margin-left: 190px;
            }

            .content {
                padding: 20px;
            }
        }

        @media (max-width: 700px) {

            .sidebar {
                display: none;
            }

            .main {
                margin-left: 0;
            }

            .content {
                padding: 15px;
            }

            .table-wrapper {
                overflow-x: auto;
            }

            table {
                min-width: 750px;
            }
        }

    </style>
</head>

<body>

<!-- ========================================================= -->
<!-- SIDEBAR -->
<!-- ========================================================= -->

<aside class="sidebar">

    <!-- LOGO -->

    <div style="
        height:59px;
        display:flex;
        align-items:center;
        padding:0 22px;
        border-bottom:1px solid #e2e8f0;
    ">

        <div style="
            width:30px;
            height:30px;
            border-radius:7px;
            background:#2563eb;
            color:white;
            display:flex;
            align-items:center;
            justify-content:center;
            margin-right:10px;
        ">
            <i class="fa-solid fa-boxes-stacked"></i>
        </div>

        <div>
            <div style="
                font-size:14px;
                font-weight:800;
                line-height:14px;
            ">
                GLOBALTRADE
            </div>

            <div style="
                font-size:8px;
                color:#2563eb;
                font-weight:700;
                letter-spacing:.12em;
            ">
                GLOBAL TRADE PORTAL
            </div>
        </div>

    </div>


    <!-- LOGIN CARD -->

    <div style="padding:14px;">

        <div style="
            background:#f8fafc;
            border:1px solid #e2e8f0;
            border-radius:15px;
            padding:15px;
        ">

            <div style="
                font-size:9px;
                color:#94a3b8;
                font-weight:600;
            ">
                LOGGED IN AS
            </div>

            <div style="
                font-size:11px;
                font-weight:700;
                margin-top:4px;
            ">
                Customs Management
            </div>

            <div style="
                font-size:10px;
                color:#059669;
                font-weight:600;
                margin-top:4px;
            ">
                <span style="font-size:8px;">●</span>
                ALL ACCESS
            </div>

        </div>

    </div>


    <!-- NAVIGATION -->

    <nav>

        <a href="logistics-dashboard.jsp" class="nav-item">
            <i class="fa-solid fa-gauge"></i>
            Dashboard
        </a>

        <a href="suppliers.jsp" class="nav-item">
            <i class="fa-solid fa-handshake"></i>
            Suppliers
        </a>

        <a href="supplier-performance.jsp" class="nav-item">
            <i class="fa-solid fa-chart-line"></i>
            Vendor Performance
        </a>

        <a href="warehouses.jsp" class="nav-item">
            <i class="fa-solid fa-warehouse"></i>
            Warehouses
        </a>

        <a href="logistics-dashboard.jsp" class="nav-item">
            <i class="fa-solid fa-truck-fast"></i>
            Shipments
        </a>

        <!-- ACTIVE -->

        <a href="customs-dashboard.jsp"
           class="nav-item active">

            <i class="fa-solid fa-file-shield"></i>
            Customs

        </a>

    </nav>


    <!-- LOGOUT -->

    <div style="
        position:absolute;
        bottom:0;
        left:0;
        right:0;
        border-top:1px solid #eef2f7;
        padding:15px 28px;
    ">

        <a href="#"
           onclick="logout();"
           style="
               text-decoration:none;
               color:#334155;
               font-size:12px;
               font-weight:600;
           ">

            <i class="fa-solid fa-right-from-bracket"
               style="margin-right:10px;color:#2563eb;">
            </i>

            Logout

        </a>

    </div>

</aside>

<!-- MAIN -->
<main class="main">


    <!-- TOP BAR -->

    <header class="topbar"
            style="
                display:flex;
                align-items:center;
                justify-content:space-between;
                padding:0 30px;
            ">

        <div>

            <div style="
                font-size:13px;
                font-weight:700;
            ">
                Customs Management
            </div>

            <div style="
                font-size:9px;
                color:#94a3b8;
                margin-top:2px;
            ">
                Manage customs processing and declarations
            </div>

        </div>


        <div style="
            display:flex;
            align-items:center;
            gap:10px;
        ">

            <span style="
                background:#f1f5f9;
                padding:7px 12px;
                border-radius:9px;
                font-size:10px;
                color:#64748b;
            ">
                <i class="fa-solid fa-shield-halved"></i>
                Customs
            </span>

            <div style="
                width:29px;
                height:29px;
                border-radius:50%;
                background:#e2e8f0;
                display:flex;
                align-items:center;
                justify-content:center;
                font-size:10px;
                font-weight:700;
                color:#64748b;
            ">
                CA
            </div>

        </div>

    </header>


    <!-- CONTENT -->

    <section class="content">


        <!-- BREADCRUMB -->

        <div style="
            font-size:10px;
            color:#94a3b8;
            margin-bottom:22px;
        ">

            Dashboard
            <span style="margin:0 8px;">›</span>

            <span style="color:#64748b;">
                Customs
            </span>

        </div>


        <!-- TITLE -->

        <div style="
            display:flex;
            justify-content:space-between;
            align-items:flex-start;
            margin-bottom:22px;
        ">

            <div>

                <h1 style="
                    font-size:20px;
                    font-weight:800;
                    margin:0;
                ">
                    Customs Management
                </h1>

                <p style="
                    font-size:11px;
                    color:#64748b;
                    margin-top:5px;
                ">
                    Manage shipments and customs processing records.
                </p>

            </div>


            <button class="btn-refresh"
                    onclick="loadAll()">

                <i class="fa-solid fa-rotate-right"></i>

                Refresh

            </button>

        </div>


        <!-- ================================================= -->
        <!-- SMALL STAT CARDS -->
        <!-- ================================================= -->

        <div style="
            display:grid;
            grid-template-columns:repeat(2,1fr);
            gap:14px;
            margin-bottom:22px;
        ">

            <div class="card"
                 style="
                     padding:18px;
                     display:flex;
                     justify-content:space-between;
                     align-items:center;
                 ">

                <div>

                    <div style="
                        font-size:10px;
                        color:#94a3b8;
                        font-weight:600;
                        text-transform:uppercase;
                    ">
                        Waiting for Customs
                    </div>

                    <div id="waitingCount"
                         style="
                             font-size:24px;
                             font-weight:800;
                             margin-top:5px;
                         ">
                        0
                    </div>

                </div>

                <div style="
                    width:38px;
                    height:38px;
                    border-radius:11px;
                    background:#eff6ff;
                    color:#2563eb;
                    display:flex;
                    align-items:center;
                    justify-content:center;
                ">

                    <i class="fa-solid fa-truck-fast"></i>

                </div>

            </div>


            <div class="card"
                 style="
                     padding:18px;
                     display:flex;
                     justify-content:space-between;
                     align-items:center;
                 ">

                <div>

                    <div style="
                        font-size:10px;
                        color:#94a3b8;
                        font-weight:600;
                        text-transform:uppercase;
                    ">
                        Customs Records
                    </div>

                    <div id="recordsCount"
                         style="
                             font-size:24px;
                             font-weight:800;
                             margin-top:5px;
                         ">
                        0
                    </div>

                </div>

                <div style="
                    width:38px;
                    height:38px;
                    border-radius:11px;
                    background:#ecfdf5;
                    color:#059669;
                    display:flex;
                    align-items:center;
                    justify-content:center;
                ">

                    <i class="fa-solid fa-file-circle-check"></i>

                </div>

            </div>

        </div>


        <!-- ================================================= -->
        <!-- CUSTOMS SHIPMENTS -->
        <!-- ================================================= -->

        <div class="card"
             style="margin-bottom:22px;">

            <div style="
                padding:22px;
                display:flex;
                justify-content:space-between;
                align-items:center;
            ">

                <div>

                    <h2 style="
                        margin:0;
                        font-size:15px;
                        font-weight:800;
                    ">
                        Customs Shipments
                    </h2>

                    <p style="
                        margin:4px 0 0;
                        font-size:10px;
                        color:#94a3b8;
                    ">
                        Shipments waiting to be added to customs processing.
                    </p>

                </div>

            </div>


            <div class="table-wrapper">

                <table style="
                    width:100%;
                    border-collapse:collapse;
                ">

                    <thead class="table-header">

                    <tr>

                        <th>Shipment</th>

                        <th>Purchase Order</th>

                        <th>Warehouse</th>

                        <th>Carrier</th>

                        <th>Date</th>

                        <th>Status</th>

                        <th>Action</th>

                    </tr>

                    </thead>

                    <tbody id="customsShipmentsTable"
                           class="table-body">

                    </tbody>

                </table>

            </div>

        </div>


        <!-- ================================================= -->
        <!-- CUSTOMS RECORDS -->
        <!-- ================================================= -->

        <div class="card">

            <div style="
                padding:22px;
                display:flex;
                justify-content:space-between;
                align-items:center;
            ">

                <div>

                    <h2 style="
                        margin:0;
                        font-size:15px;
                        font-weight:800;
                    ">
                        Customs Records
                    </h2>

                    <p style="
                        margin:4px 0 0;
                        font-size:10px;
                        color:#94a3b8;
                    ">
                        View and update customs processing status.
                    </p>

                </div>

            </div>


            <div class="table-wrapper">

                <table style="
                    width:100%;
                    border-collapse:collapse;
                ">

                    <thead class="table-header">

                    <tr>

                        <th>ID</th>

                        <th>Shipment</th>

                        <th>Document</th>

                        <th>Declaration Date</th>

                        <th>Duty Amount</th>

                        <th>Status</th>

                        <th>Action</th>

                    </tr>

                    </thead>


                    <tbody id="customsRecordsTable"
                           class="table-body">

                    </tbody>

                </table>

            </div>

        </div>


    </section>

</main>


<script src="../assets/js/customs.js"></script>
<script src="../assets/js/logout.js"></script>
</body>

</html>
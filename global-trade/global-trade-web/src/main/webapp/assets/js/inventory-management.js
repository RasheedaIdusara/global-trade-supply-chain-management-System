const API_BASE_URL = "/global-trade-web/api";

let inventoryData = [];
let supplierData = [];
let supplierProductsData = [];

let selectedProductCode = null;
let selectedSupplierCode = null;
let selectedProductLeadTime = null;


/* =========================================================
   PAGE LOAD
========================================================= */

document.addEventListener("DOMContentLoaded", function () {

    loadWarehouse();
    loadSuppliers();
    loadCarriers();


    const warehouseCode = getWarehouseCodeFromUrl();

    // if (warehouseCode) {
    //     loadPurchaseOrders(warehouseCode);
    // }

});


/* =========================================================
   GET WAREHOUSE CODE
========================================================= */

function getWarehouseCodeFromUrl() {

    const params =
        new URLSearchParams(window.location.search);

    return params.get("warehouseCode");

}

//Load Carrier
async function loadCarriers() {

    const select =
        document.getElementById(
            "orderCarrier"
        );


    if (!select) {
        return;
    }


    try {

        const response =
            await fetch(
                `${API_BASE_URL}/purchase-orders/getcarriers`,
                {
                    method: "GET",
                    headers: {
                        "Content-Type":
                            "application/json"
                    },
                    credentials: "include"
                }
            );


        if (!response.ok) {

            throw new Error(
                `Failed to load carriers. HTTP ${response.status}`
            );

        }


        const carriers =
            await response.json();


        select.innerHTML = `
            <option value="">
                Select Carrier
            </option>
        `;


        carriers.forEach(function (carrier) {

            const option =
                document.createElement("option");


            option.value =
                carrier.carrierId;


            option.textContent =
                carrier.companyName ||
                carrier.carrierName ||
                `Carrier ${carrier.carrierId}`;


            select.appendChild(option);

        });


    } catch (error) {

        console.error(
            "Carrier loading error:",
            error
        );


        select.innerHTML = `
            <option value="">
                Unable to load carriers
            </option>
        `;
    }
}


/* =========================================================
   LOAD CURRENT WAREHOUSE
========================================================= */

async function loadWarehouse() {

    const warehouseCode =
        getWarehouseCodeFromUrl();

    if (!warehouseCode) {

        document.getElementById("warehouseName")
            .textContent = "No warehouse selected";

        document.getElementById("warehouseCode")
            .textContent = "-";

        return;
    }

    try {

        const response =
            await fetch(
                `${API_BASE_URL}/warehouses/${encodeURIComponent(
                    warehouseCode
                )}`,
                {
                    method: "GET",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    credentials: "include"
                }
            );

        if (!response.ok) {

            throw new Error(
                `Failed to load warehouse. HTTP ${response.status}`
            );

        }

        const warehouse =
            await response.json();

        console.log("Current warehouse:", warehouse);


        document.getElementById("warehouseName")
            .textContent =
            warehouse.warehouseName ||
            "Unknown Warehouse";


        document.getElementById("warehouseCode")
            .textContent =
            warehouse.warehouseCode ||
            warehouseCode;


        document.getElementById("orderWarehouseName")
            .textContent =
            warehouse.warehouseName ||
            "Unknown Warehouse";


        document.getElementById("orderWarehouseCode")
            .textContent =
            warehouse.warehouseCode ||
            warehouseCode;


        loadInventory(warehouseCode);

    } catch (error) {

        console.error(
            "Warehouse loading error:",
            error
        );

        document.getElementById("warehouseName")
            .textContent =
            "Unable to load warehouse";

    }

}


/* =========================================================
   LOAD INVENTORY
========================================================= */

async function loadInventory(warehouseCode) {

    try {

        const response =
            await fetch(
                `${API_BASE_URL}/inventory/warehouse/${encodeURIComponent(
                    warehouseCode
                )}`,
                {
                    method: "GET",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    credentials: "include"
                }
            );

        if (!response.ok) {

            throw new Error(
                `Failed to load inventory. HTTP ${response.status}`
            );

        }

        inventoryData =
            await response.json();

        console.log(
            "Inventory data:",
            inventoryData
        );

        renderInventory(inventoryData);

        updateInventoryStatistics(
            inventoryData
        );

    } catch (error) {

        console.error(
            "Inventory loading error:",
            error
        );

        showInventoryError(
            "Unable to load inventory information."
        );

    }

}


/* =========================================================
   RENDER INVENTORY
========================================================= */

function renderInventory(data) {

    const table =
        document.getElementById(
            "inventoryTable"
        );

    if (!table) {
        return;
    }

    table.innerHTML = "";

    if (!data || data.length === 0) {

        table.innerHTML = `

            <tr>

                <td colspan="6"
                    class="p-10 text-center">

                    <div class="text-slate-400">

                        <i class="fa-solid
                                  fa-box-open
                                  text-3xl mb-3">
                        </i>

                        <p class="font-semibold">
                            No inventory found
                        </p>

                        <p class="text-xs mt-1">
                            No products are currently
                            stored in this warehouse.
                        </p>

                    </div>

                </td>

            </tr>

        `;

        return;
    }


    data.forEach(function (item) {

        const productCode =
            item.productCode ||
            item.productsCode ||
            item.product?.productCode ||
            "-";


        const productName =
            item.productName ||
            item.product?.productName ||
            productCode;


        const category =
            item.categoryName ||
            item.product?.category?.name ||
            "-";


        const quantity =
            Number(item.quantityLevel || 0);


        const reorderLevel =
            Number(
                item.reorderLevel ??
                item.reorder_level ??
                0
            );


        let status =
            "IN STOCK";

        let statusClass =
            "bg-emerald-100 text-emerald-700";

        let dotClass =
            "bg-emerald-600";


        if (quantity === 0) {

            status =
                "OUT OF STOCK";

            statusClass =
                "bg-red-100 text-red-700";

            dotClass =
                "bg-red-600";

        } else if (
            reorderLevel > 0 &&
            quantity <= reorderLevel
        ) {

            status =
                "LOW STOCK";

            statusClass =
                "bg-amber-100 text-amber-700";

            dotClass =
                "bg-amber-600";

        }


        const row =
            document.createElement("tr");


        row.className =
            "hover:bg-slate-50/60 transition-colors";


        row.innerHTML = `

            <!-- PRODUCT -->

            <td class="p-4 pl-6">

                <div class="flex items-center gap-3">

                    <div class="w-9 h-9
                                rounded-lg
                                bg-blue-100
                                text-blue-700
                                flex items-center
                                justify-center">

                        <i class="fa-solid fa-box"></i>

                    </div>


                    <div>

                        <p class="font-bold
                                  text-slate-900">

                            ${escapeHtml(productName)}

                        </p>

                        <p class="text-[10px]
                                  text-slate-400">

                            ${escapeHtml(productCode)}

                        </p>

                    </div>

                </div>

            </td>


            <!-- CATEGORY -->

            <td class="p-4">

                ${escapeHtml(category)}

            </td>


            <!-- QUANTITY -->

            <td class="p-4">

                <span class="font-bold
                             text-slate-800">

                    ${quantity}

                </span>

            </td>


            <!-- REORDER -->

            <td class="p-4">

                ${reorderLevel}

            </td>


            <!-- STATUS -->

            <td class="p-4">

                <span class="inline-flex
                             items-center
                             gap-1.5
                             px-2.5 py-1
                             rounded-full
                             text-[10px]
                             font-bold
                             ${statusClass}">

                    <span class="w-1.5 h-1.5
                                 rounded-full
                                 ${dotClass}">
                    </span>

                    ${status}

                </span>

            </td>


            <!-- ACTION -->

            <td class="p-4 text-right">

                ${
            quantity <= reorderLevel
                ? `

                        <button
                            onclick="openOrderForProduct(
                                '${escapeHtml(productCode)}'
                            )"

                            class="px-3 py-1.5
                                   rounded-lg
                                   text-[10px]
                                   font-bold
                                   text-blue-600
                                   bg-blue-50
                                   hover:bg-blue-100">

                            <i class="fa-solid
                                      fa-cart-plus
                                      mr-1">
                            </i>

                            Order

                        </button>

                    `
                : `

                        <span class="text-[10px]
                                     text-slate-400">

                            Stock Available

                        </span>

                    `
        }

            </td>

        `;


        table.appendChild(row);

    });

}

/* =========================================================
   INVENTORY STATISTICS
========================================================= */

function updateInventoryStatistics(data) {

    if (!data) {
        data = [];
    }


    /* =====================================================
       TOTAL ITEMS
       Number of different products
    ===================================================== */

    const totalItems =
        data.length;


    /* =====================================================
       TOTAL STOCK
       Sum of all product quantities
    ===================================================== */

    const totalStock =
        data.reduce(
            function (total, item) {

                return total +
                    Number(
                        item.quantityLevel || 0
                    );

            },
            0
        );


    /* =====================================================
       LOW STOCK
    ===================================================== */

    const lowStock =
        data.filter(
            function (item) {

                const quantity =
                    Number(
                        item.quantityLevel || 0
                    );

                const reorderLevel =
                    Number(
                        item.reorderLevel || 0
                    );

                return (
                    quantity > 0 &&
                    reorderLevel > 0 &&
                    quantity <= reorderLevel
                );

            }
        ).length;


    /* =====================================================
       OUT OF STOCK
    ===================================================== */

    const outOfStock =
        data.filter(
            function (item) {

                return Number(
                    item.quantityLevel || 0
                ) === 0;

            }
        ).length;


    /* =====================================================
       UPDATE UI
    ===================================================== */

    const totalItemsElement =
        document.getElementById(
            "totalItems"
        );


    const totalStockElement =
        document.getElementById(
            "totalStock"
        );


    const lowStockElement =
        document.getElementById(
            "lowStock"
        );


    const outOfStockElement =
        document.getElementById(
            "outOfStock"
        );


    if (totalItemsElement) {

        totalItemsElement.textContent =
            totalItems;

    }


    if (totalStockElement) {

        totalStockElement.textContent =
            totalStock;

    }


    if (lowStockElement) {

        lowStockElement.textContent =
            lowStock;

    }


    if (outOfStockElement) {

        outOfStockElement.textContent =
            outOfStock;

    }

}


/* =========================================================
   LOAD SUPPLIERS
========================================================= */

async function loadSuppliers() {

    const select =
        document.getElementById(
            "orderSupplier"
        );

    if (!select) {
        return;
    }

    try {

        const response =
            await fetch(
                `${API_BASE_URL}/suppliers/getsuppliers`,
                {
                    method: "GET",
                    headers: {
                        "Content-Type":
                            "application/json"
                    },
                    credentials: "include"
                }
            );

        if (!response.ok) {

            throw new Error(
                `Failed to load suppliers. HTTP ${response.status}`
            );

        }

        supplierData =
            await response.json();

        console.log(
            "Supplier data:",
            supplierData
        );

        select.innerHTML = `
            <option value="">
                Select Supplier
            </option>
        `;

        supplierData.forEach(function (supplier) {

            const option =
                document.createElement("option");

            const supplierCode =
                supplier.supplierCode;

            const supplierName =
                supplier.companyName;

            option.value =
                supplierCode;

            option.textContent =
                `${supplierName} (${supplierCode})`;

            select.appendChild(option);

        });

    } catch (error) {

        console.error(
            "Supplier loading error:",
            error
        );

        select.innerHTML = `
            <option value="">
                Unable to load suppliers
            </option>
        `;
    }

}


/* =========================================================
   LOAD SUPPLIER PRODUCTS
========================================================= */

async function loadSupplierProducts() {

    const supplierSelect =
        document.getElementById(
            "orderSupplier"
        );


    const table =
        document.getElementById(
            "supplierProductsTable"
        );


    if (!supplierSelect || !table) {
        return;
    }


    const supplierCode =
        supplierSelect.value;


    selectedSupplierCode =
        supplierCode;


    selectedProductCode =
        null;


    selectedProductLeadTime =
        null;


    /* RESET SELECTED PRODUCT */

    document.getElementById(
        "selectedProduct"
    ).value = "";


    document.getElementById(
        "orderUnitPrice"
    ).value = "";


    document.getElementById(
        "orderLeadTime"
    ).value = "";


    if (!supplierCode) {

        table.innerHTML = `

            <tr>

                <td colspan="5"
                    class="p-8
                           text-center
                           text-slate-400">

                    Select a supplier
                    to view products.

                </td>

            </tr>

        `;

        return;
    }


    table.innerHTML = `

        <tr>

            <td colspan="5"
                class="p-8
                       text-center
                       text-slate-400">

                <i class="fa-solid
                          fa-spinner
                          fa-spin
                          mr-1">
                </i>

                Loading supplier products...

            </td>

        </tr>

    `;


    try {

        const response =
            await fetch(
                `${API_BASE_URL}/supplier-products/supplier/${encodeURIComponent(
                    supplierCode
                )}`,
                {
                    method: "GET",
                    headers: {
                        "Content-Type":
                            "application/json"
                    },
                    credentials: "include"
                }
            );


        if (!response.ok) {

            throw new Error(
                `Failed to load supplier products. HTTP ${response.status}`
            );

        }


        supplierProductsData =
            await response.json();


        console.log(
            "Supplier products:",
            supplierProductsData
        );


        renderSupplierProducts(
            supplierProductsData
        );


    } catch (error) {

        console.error(
            "Supplier products loading error:",
            error
        );


        table.innerHTML = `

            <tr>

                <td colspan="5"
                    class="p-8
                           text-center
                           text-red-400">

                    Unable to load supplier products.

                </td>

            </tr>

        `;

    }

}


/* =========================================================
   RENDER SUPPLIER PRODUCTS
========================================================= */

function renderSupplierProducts(data) {

    const table =
        document.getElementById(
            "supplierProductsTable"
        );


    if (!table) {
        return;
    }


    table.innerHTML = "";


    if (!data || data.length === 0) {

        table.innerHTML = `

            <tr>

                <td colspan="5"
                    class="p-8
                           text-center
                           text-slate-400">

                    No products available
                    for this supplier.

                </td>

            </tr>

        `;

        return;
    }


    data.forEach(function (item) {

        const product =
            item.product || {};


        const productCode =
            item.productCode ||
            product.productCode ||
            item.productsCode ||
            "-";


        const productName =
            item.productName ||
            product.productName ||
            product.name ||
            productCode;


        const unitPrice =
            Number(
                item.unitPrice ??
                item.price ??
                0
            );


        /*
         * NEW
         *
         * Supports both:
         *
         * leadTimeDays
         *
         * and
         *
         * lead_time_days
         */

        const leadTimeDays =
            Number(
                item.leadTimeDays ??
                item.lead_time_days ??
                0
            );


        const row =
            document.createElement("tr");


        row.className =
            "hover:bg-slate-50";


        row.innerHTML = `

            <!-- PRODUCT -->

            <td class="p-3">

                <p class="font-bold
                          text-slate-800">

                    ${escapeHtml(productName)}

                </p>

            </td>


            <!-- CODE -->

            <td class="p-3
                       text-slate-500">

                ${escapeHtml(productCode)}

            </td>


            <!-- PRICE -->

            <td class="p-3
                       font-bold
                       text-slate-800">

                $${unitPrice.toFixed(2)}

            </td>


            <!-- LEAD TIME -->

            <td class="p-3">

                <span class="inline-flex
                             items-center
                             gap-1.5
                             px-2.5 py-1
                             rounded-full
                             bg-indigo-50
                             text-indigo-700
                             text-[10px]
                             font-bold">

                    <i class="fa-solid
                              fa-clock">
                    </i>

                    ${
            leadTimeDays > 0
                ? `${leadTimeDays} days`
                : "Not specified"
        }

                </span>

            </td>


            <!-- ACTION -->

            <td class="p-3">

                <button
                    type="button"

                    onclick="selectSupplierProduct(
                        '${escapeHtml(productCode)}',
                        '${escapeHtml(productName)}',
                        '${unitPrice}',
                        '${leadTimeDays}'
                    )"

                    class="px-3 py-1.5
                           rounded-lg
                           text-[10px]
                           font-bold
                           text-blue-600
                           bg-blue-50
                           hover:bg-blue-100">

                    Select

                </button>

            </td>

        `;


        table.appendChild(row);

    });

}


/* =========================================================
   SELECT SUPPLIER PRODUCT
========================================================= */

function selectSupplierProduct(
    productCode,
    productName,
    unitPrice,
    leadTimeDays
) {

    selectedProductCode =
        productCode;


    selectedProductLeadTime =
        Number(leadTimeDays || 0);


    document.getElementById(
        "selectedProduct"
    ).value =
        productName;


    document.getElementById(
        "orderUnitPrice"
    ).value =
        Number(unitPrice).toFixed(2);


    document.getElementById(
        "orderLeadTime"
    ).value =
        selectedProductLeadTime > 0
            ? `${selectedProductLeadTime} days`
            : "Not specified";


    console.log(
        "Selected supplier product:",
        {
            productCode,
            productName,
            unitPrice,
            leadTimeDays
        }
    );

}


/* =========================================================
   OPEN PURCHASE ORDER MODAL
========================================================= */

function openOrderModal() {

    const modal =
        document.getElementById(
            "orderModal"
        );


    if (!modal) {
        return;
    }


    modal.classList.remove(
        "hidden"
    );


    modal.classList.add(
        "flex"
    );

}


/* =========================================================
   CLOSE PURCHASE ORDER MODAL
========================================================= */

function closeOrderModal() {

    const modal =
        document.getElementById(
            "orderModal"
        );


    if (!modal) {
        return;
    }


    modal.classList.add(
        "hidden"
    );


    modal.classList.remove(
        "flex"
    );


    const form =
        document.getElementById(
            "purchaseOrderForm"
        );


    if (form) {
        form.reset();
    }


    selectedProductCode =
        null;


    selectedSupplierCode =
        null;


    selectedProductLeadTime =
        null;


    document.getElementById(
        "supplierProductsTable"
    ).innerHTML = `

        <tr>

            <td colspan="5"
                class="p-8
                       text-center
                       text-slate-400">

                Select a supplier
                to view products.

            </td>

        </tr>

    `;

}


/* =========================================================
   ORDER PRODUCT DIRECTLY FROM INVENTORY
========================================================= */

function openOrderForProduct(productCode) {

    openOrderModal();


    /*
     * Store the product temporarily.
     *
     * User still selects the supplier.
     */

    selectedProductCode =
        productCode;


    console.log(
        "Ordering product:",
        productCode
    );

}


/* =========================================================
   CREATE PURCHASE ORDER
========================================================= */

async function createPurchaseOrder(event) {

    event.preventDefault();

    const warehouseCode =
        getWarehouseCodeFromUrl();

    const supplierCode =
        document.getElementById(
            "orderSupplier"
        ).value;

    const quantity =
        Number(
            document.getElementById(
                "orderQuantity"
            ).value
        );

    const carrierId =
        Number(
            document.getElementById(
                "orderCarrier"
            ).value
        );

    const unitPrice =
        Number(
            document.getElementById(
                "orderUnitPrice"
            ).value
        );


    /* =====================================================
       VALIDATION
    ===================================================== */

    if (!warehouseCode) {

        alert(
            "Warehouse information is missing."
        );

        return;
    }


    if (!supplierCode) {

        alert(
            "Please select a supplier."
        );

        return;
    }

    if (!carrierId) {

        alert(
            "Please select a carrier."
        );

        return;
    }


    if (!selectedProductCode) {

        alert(
            "Please select a product."
        );

        return;
    }


    if (!quantity || quantity <= 0) {

        alert(
            "Please enter a valid quantity."
        );

        return;
    }


    if (!unitPrice || unitPrice <= 0) {

        alert(
            "Invalid product price."
        );

        return;
    }


    /* =====================================================
       REQUEST BODY
       Must match PurchaseOrderRequestDTO
    ===================================================== */

    const purchaseOrder = {

        supplierCode:
        supplierCode,

        productCode:
        selectedProductCode,

        quantity:
        quantity,

        warehouseCode:
        warehouseCode,

        carrierId:
        carrierId

    };


    console.log(
        "Creating purchase order:",
        purchaseOrder
    );


    try {

        const response =
            await fetch(
                `${API_BASE_URL}/purchase-orders/create`,
                {
                    method: "POST",

                    headers: {
                        "Content-Type":
                            "application/json"
                    },

                    credentials: "include",

                    body:
                        JSON.stringify(
                            purchaseOrder
                        )
                }
            );


        if (!response.ok) {

            const errorText =
                await response.text();

            throw new Error(
                errorText ||
                `HTTP ${response.status}`
            );
        }


        const result =
            await response.json();

        console.log(
            "Purchase order created:",
            result
        );


        alert(
            "Purchase order created successfully!"
        );


        closeOrderModal();


        /* RELOAD INVENTORY */

        loadInventory(
            warehouseCode
        );


    } catch (error) {

        console.error(
            "Purchase order error:",
            error
        );


        alert(
            "Unable to create purchase order."
        );

    }

}

function showInventoryError(message) {

    const table =
        document.getElementById(
            "inventoryTable"
        );


    if (!table) {
        return;
    }


    table.innerHTML = `

        <tr>

            <td colspan="6"
                class="p-10
                       text-center
                       text-red-500">

                <i class="fa-solid
                          fa-triangle-exclamation
                          text-xl mb-2">
                </i>

                <p class="font-semibold">

                    ${escapeHtml(message)}

                </p>

            </td>

        </tr>

    `;

}


/* =========================================================
   HTML ESCAPE
========================================================= */

function escapeHtml(value) {

    if (
        value === null ||
        value === undefined
    ) {

        return "";

    }


    return String(value)

        .replace(
            /&/g,
            "&amp;"
        )

        .replace(
            /</g,
            "&lt;"
        )

        .replace(
            />/g,
            "&gt;"
        )

        .replace(
            /"/g,
            "&quot;"
        )

        .replace(
            /'/g,
            "&#039;"
        );

}

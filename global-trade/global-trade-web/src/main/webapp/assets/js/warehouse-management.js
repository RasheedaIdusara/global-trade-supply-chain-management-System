const API_BASE_URL = "/global-trade-web/api";

let warehouseData = [];
let countryData = [];


/* =========================================================
   PAGE LOAD
   ========================================================= */

document.addEventListener(
    "DOMContentLoaded",
    function () {

        loadCountries();

        loadWarehouses();

    }
);


/* =========================================================
   LOAD COUNTRIES
   ========================================================= */

async function loadCountries() {

    const select =
        document.getElementById(
            "warehouseCountry"
        );


    try {

        const response = await fetch(
            `${API_BASE_URL}/countries`,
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
                "Failed to load countries."
            );

        }


        const countries =
            await response.json();


        select.innerHTML = `

            <option value="">
                Select Country
            </option>

        `;


        countries.forEach(function (country) {

            const option =
                document.createElement("option");

            option.value =
                country.id;

            option.textContent =
                country.name;

            select.appendChild(option);

        });


    } catch (error) {

        console.error(
            "Country loading error:",
            error
        );


        select.innerHTML = `

            <option value="">
                Unable to load countries
            </option>

        `;

    }

}


/* =========================================================
   LOAD WAREHOUSES
   ========================================================= */

async function loadWarehouses() {

    try {

        const response =
            await fetch(
                `${API_BASE_URL}/warehouses/all`,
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
                `Failed to load warehouses. HTTP ${response.status}`
            );

        }


        warehouseData =
            await response.json();


        console.log(
            "Warehouse data:",
            warehouseData
        );


        renderWarehouses(
            warehouseData
        );


        updateWarehouseStatistics(
            warehouseData
        );


    } catch (error) {

        console.error(
            "Warehouse loading error:",
            error
        );


        showWarehouseError(
            "Unable to load warehouse information."
        );

    }

}


/* =========================================================
   RENDER WAREHOUSES
   ========================================================= */

function renderWarehouses(data) {

    const table =
        document.getElementById(
            "warehouseTable"
        );


    if (!table) {

        return;

    }


    table.innerHTML = "";


    /* =====================================================
       NO DATA
       ===================================================== */

    if (!data || data.length === 0) {

        table.innerHTML = `

            <tr>

                <td colspan="5"
                    class="p-10 text-center">

                    <div class="text-slate-400">

                        <i class="fa-solid
                                  fa-warehouse
                                  text-3xl mb-3">
                        </i>

                        <p class="font-semibold">

                            No warehouses found

                        </p>

                        <p class="text-xs mt-1">

                            Add a warehouse to get started.

                        </p>

                    </div>

                </td>

            </tr>

        `;

        return;

    }


    /* =====================================================
       CREATE TABLE ROWS
       ===================================================== */

    data.forEach(
        function (warehouse) {

            const code =
                warehouse.warehouseCode || "-";


            const name =
                warehouse.warehouseName ||
                "Unknown Warehouse";


            const location =
                warehouse.location || "-";


            const status =
                warehouse.status || "INACTIVE";


            /*
             * Country can come as:
             *
             * country.name
             *
             * or
             *
             * countryName
             *
             */

            const countryName =
                warehouse.country?.name ||
                warehouse.countryName ||
                "-";


            const statusStyle =
                getWarehouseStatusStyle(
                    status
                );


            const row =
                document.createElement("tr");


            row.className =
                "hover:bg-slate-50/60 " +
                "transition-colors";


            row.innerHTML = `

                <!-- =====================================
                     WAREHOUSE
                ====================================== -->

                <td class="p-4 pl-6">

                    <div class="flex items-center gap-3">

                        <div class="w-9 h-9
                                    rounded-lg
                                    bg-blue-100
                                    text-blue-700
                                    font-bold
                                    flex items-center
                                    justify-center">

                            <i class="fa-solid
                                      fa-warehouse">
                            </i>

                        </div>


                        <div>

                            <p class="font-bold
                                      text-slate-900">

                                ${escapeHtml(name)}

                            </p>


                            <p class="text-[10px]
                                      text-slate-400">

                                ${escapeHtml(code)}

                            </p>

                        </div>

                    </div>

                </td>


                <!-- =====================================
                     COUNTRY
                ====================================== -->

                <td class="p-4">

                    <span class="px-2.5 py-1
                                 rounded-md
                                 text-[10px]
                                 font-bold
                                 bg-slate-100
                                 text-slate-700">

                        ${escapeHtml(countryName)}

                    </span>

                </td>


                <!-- =====================================
                     LOCATION
                ====================================== -->

                <td class="p-4">

                    <div class="flex
                                items-center
                                gap-2">

                        <i class="fa-solid
                                  fa-location-dot
                                  text-slate-400">
                        </i>

                        <span>

                            ${escapeHtml(location)}

                        </span>

                    </div>

                </td>


                <!-- =====================================
                     STATUS
                ====================================== -->

                <td class="p-4">

                    <span class="inline-flex
                                 items-center
                                 gap-1.5
                                 px-2.5 py-1
                                 rounded-full
                                 text-[10px]
                                 font-bold
                                 ${statusStyle.className}">

                        <span class="w-1.5 h-1.5
                                     rounded-full
                                     ${statusStyle.dot}">
                        </span>

                        ${escapeHtml(status)}

                    </span>

                </td>


                <!-- =====================================
                     ACTION
                ====================================== -->

                <td class="p-4 text-right">

                    <button
                        onclick="viewInventory('${warehouse.warehouseCode}')"

                        class="px-3 py-1.5
                               rounded-lg
                               text-[10px]
                               font-bold
                               text-blue-600
                               bg-blue-50
                               hover:bg-blue-100
                               transition-all">

                        <i class="fa-solid
                                  fa-boxes-stacked
                                  mr-1">
                        </i>

                        View Inventory

                    </button>

                </td>

            `;


            table.appendChild(row);

        }
    );

}

function viewInventory(warehouseCode) {

    if (!warehouseCode) {

        alert("Warehouse code is missing.");

        return;
    }

    window.location.href =
        "inventory-management.jsp?warehouseCode="
        + encodeURIComponent(warehouseCode);
}


/* =========================================================
   WAREHOUSE STATISTICS
   ========================================================= */

function updateWarehouseStatistics(data) {

    const total =
        data
            ? data.length
            : 0;


    const active =
        data
            ? data.filter(
                function (warehouse) {

                    return String(
                        warehouse.status || ""
                    ).toUpperCase() === "ACTIVE";

                }
            ).length
            : 0;


    const inactive =
        total - active;


    const totalElement =
        document.getElementById(
            "totalWarehouses"
        );


    const activeElement =
        document.getElementById(
            "activeWarehouses"
        );


    const inactiveElement =
        document.getElementById(
            "inactiveWarehouses"
        );


    if (totalElement) {

        totalElement.textContent =
            total;

    }


    if (activeElement) {

        activeElement.textContent =
            active;

    }


    if (inactiveElement) {

        inactiveElement.textContent =
            inactive;

    }

}


/* =========================================================
   SEARCH WAREHOUSES
   ========================================================= */

function searchWarehouses() {

    const input =
        document.getElementById(
            "searchWarehouse"
        );


    if (!input) {

        return;

    }


    const filter =
        input.value
            .toLowerCase()
            .trim();


    const rows =
        document.querySelectorAll(
            "#warehouseTable tr"
        );


    rows.forEach(
        function (row) {

            const text =
                row.textContent
                    .toLowerCase();


            row.style.display =
                text.includes(filter)
                    ? ""
                    : "none";

        }
    );

}


/* =========================================================
   OPEN MODAL
   ========================================================= */

function openWarehouseModal() {

    const modal =
        document.getElementById(
            "warehouseModal"
        );


    if (!modal) {

        return;

    }


    modal.classList.remove("hidden");

    modal.classList.add("flex");

}


/* =========================================================
   CLOSE MODAL
   ========================================================= */

function closeWarehouseModal() {

    const modal =
        document.getElementById(
            "warehouseModal"
        );


    if (!modal) {

        return;

    }


    modal.classList.add("hidden");

    modal.classList.remove("flex");


    const form =
        document.getElementById(
            "warehouseForm"
        );


    if (form) {

        form.reset();

    }

}


/* =========================================================
   ADD WAREHOUSE
   ========================================================= */

async function addWarehouse(event) {

    event.preventDefault();


    /* =====================================================
       GET FORM VALUES
       ===================================================== */


    const warehouseName =
        document.getElementById(
            "warehouseName"
        ).value.trim();


    const countryId =
        document.getElementById(
            "warehouseCountry"
        ).value;


    const location =
        document.getElementById(
            "warehouseLocation"
        ).value.trim();


    /* =====================================================
       BASIC VALIDATION
       ===================================================== */

    if (
        !warehouseName ||
        !countryId ||
        !location
    ) {

        alert(
            "Please fill all warehouse fields."
        );

        return;

    }


    /* =====================================================
       REQUEST BODY
       ===================================================== */

    const warehouse = {

        warehouseName:
        warehouseName,

        country: {

            id:
                Number(countryId)

        },

        location:
        location,


    };


    console.log(
        "Adding warehouse:",
        warehouse
    );


    try {

        const response =
            await fetch(
                `${API_BASE_URL}/warehouses/register`,
                {
                    method: "POST",

                    headers: {
                        "Content-Type":
                            "application/json"
                    },

                    credentials: "include",

                    body:
                        JSON.stringify(
                            warehouse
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


        alert(
            "Warehouse added successfully!"
        );


        closeWarehouseModal();


        await loadWarehouses();


    } catch (error) {

        console.error(
            "Add warehouse error:",
            error
        );


        alert(
            "Unable to add warehouse."
        );

    }

}


/* =========================================================
   VIEW WAREHOUSE INVENTORY
   ========================================================= */

function viewWarehouseInventory(
    warehouseCode
) {

    if (!warehouseCode) {

        return;

    }


    window.location.href =
        `inventory-management.jsp?warehouseCode=${encodeURIComponent(
            warehouseCode
        )}`;

}


/* =========================================================
   STATUS STYLE
   ========================================================= */

function getWarehouseStatusStyle(status) {

    const normalized =
        String(status)
            .toUpperCase();


    if (normalized === "ACTIVE") {

        return {

            className:
                "bg-emerald-100 text-emerald-800",

            dot:
                "bg-emerald-600"

        };

    }


    return {

        className:
            "bg-slate-100 text-slate-600",

        dot:
            "bg-slate-500"

    };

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


/* =========================================================
   ERROR
   ========================================================= */

function showWarehouseError(message) {

    const table =
        document.getElementById(
            "warehouseTable"
        );


    if (!table) {

        return;

    }


    table.innerHTML = `

        <tr>

            <td colspan="5"
                class="p-10 text-center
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

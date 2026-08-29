const API_BASE_URL = "/global-trade-web/api";

let selectedSupplierCode = null;

document.addEventListener("DOMContentLoaded", function () {

    loadSuppliers();
    loadCountries();

});


/* =========================================================
   LOAD ALL SUPPLIERS
   ========================================================= */

async function loadSuppliers() {

    try {

        const response = await fetch(
            `${API_BASE_URL}/suppliers/getsuppliers`,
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
                "Failed to load suppliers."
            );

        }

        const suppliers =
            await response.json();

        renderSuppliers(suppliers);

        updateSupplierStats(suppliers);

    } catch (error) {

        console.error(
            "Supplier loading error:",
            error
        );

        showSupplierError(
            "Unable to load suppliers."
        );

    }

}


/* =========================================================
   RENDER SUPPLIERS
   ========================================================= */

function renderSuppliers(suppliers) {

    const table =
        document.getElementById(
            "supplierTable"
        );

    table.innerHTML = "";


    if (!suppliers || suppliers.length === 0) {

        table.innerHTML = `

            <tr>

                <td colspan="6"
                    class="p-8 text-center">

                    <div class="text-slate-400">

                        <i class="fa-solid fa-box-open
                                  text-3xl mb-3">
                        </i>

                        <p class="font-semibold">
                            No suppliers found
                        </p>

                        <p class="text-xs mt-1">
                            Register a new supplier
                            to get started.
                        </p>

                    </div>

                </td>

            </tr>

        `;

        return;
    }


    suppliers.forEach(function (supplier) {

        const initials =
            getInitials(
                supplier.companyName
            );

        const statusClass =
            supplier.status === "ACTIVE"
                ? "bg-emerald-100 text-emerald-800"
                : "bg-red-100 text-red-800";

        const dotClass =
            supplier.status === "ACTIVE"
                ? "bg-emerald-600"
                : "bg-red-600";


        const row = document.createElement("tr");

        row.className =
            "hover:bg-slate-50/60 transition-colors";


        row.innerHTML = `

            <!-- SUPPLIER -->

            <td class="p-4 pl-6">

                <div class="flex items-center gap-3">

                    <div class="w-9 h-9
                                rounded-lg
                                bg-blue-100
                                text-blue-700
                                font-bold
                                flex items-center
                                justify-center">

                        ${initials}

                    </div>

                    <div>

                        <p class="font-bold
                                  text-slate-900">

                            ${escapeHtml(
            supplier.companyName
        )}

                        </p>

                        <p class="text-[10px]
                                  text-slate-400">

                            ${escapeHtml(
            supplier.supplierCode
        )}

                        </p>

                    </div>

                </div>

            </td>


            <!-- EMAIL -->

            <td class="p-4">

                <p class="text-slate-800">

                    ${escapeHtml(
            supplier.email
        )}

                </p>

            </td>


            <!-- CONTACT -->

            <td class="p-4">

                ${escapeHtml(
            supplier.contact
        )}

            </td>


            <!-- COUNTRY -->

            <td class="p-4">

                <span class="px-2.5 py-1
                             rounded-md
                             text-[10px]
                             font-bold
                             bg-slate-100
                             text-slate-700">

                    ${
            supplier.country
                ? escapeHtml(
                    supplier.country.name
                )
                : "-"
        }

                </span>

            </td>


            <!-- STATUS -->

            <td class="p-4">

                <span class="inline-flex
                             items-center gap-1.5
                             px-2.5 py-0.5
                             rounded-full
                             text-[11px]
                             font-bold
                             ${statusClass}">

                    <span class="w-1.5 h-1.5
                                 rounded-full
                                 ${dotClass}">
                    </span>

                    ${escapeHtml(
            supplier.status
        )}

                </span>

            </td>


            <!-- ACTION -->

            <td class="p-4 text-center">

                <div class="flex
                            items-center
                            justify-center
                            gap-2">

                    <button
                        onclick="changeStatus(
                            '${escapeHtml(
            supplier.supplierCode
        )}'
                        )"

                        class="bg-amber-50
                               hover:bg-amber-100
                               text-amber-700
                               font-bold
                               px-3 py-1.5
                               rounded-lg
                               text-[11px]">

                        <i class="fa-solid fa-pen"></i>

                        Status

                    </button>


                    <a
                        href="vendor-performance.jsp"

                        class="bg-blue-50
                               hover:bg-blue-100
                               text-blue-700
                               font-bold
                               px-3 py-1.5
                               rounded-lg
                               text-[11px]">

                        <i class="fa-solid fa-chart-simple"></i>

                        Performance

                    </a>

                </div>

            </td>

        `;


        table.appendChild(row);

    });

}


/* =========================================================
   SUPPLIER STATISTICS
   ========================================================= */

function updateSupplierStats(suppliers) {

    const total =
        suppliers.length;

    const active =
        suppliers.filter(
            supplier =>
                supplier.status === "ACTIVE"
        ).length;

    const inactive =
        suppliers.filter(
            supplier =>
                supplier.status === "INACTIVE"
        ).length;


    document.getElementById(
        "totalSuppliers"
    ).textContent = total;


    document.getElementById(
        "activeSuppliers"
    ).textContent = active;


    document.getElementById(
        "inactiveSuppliers"
    ).textContent = inactive;

}


/* =========================================================
   LOAD COUNTRIES
   ========================================================= */

async function loadCountries() {

    const select =
        document.getElementById(
            "supplierCountry"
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
   REGISTER SUPPLIER
   ========================================================= */

async function handleSupplierRegistration(event) {

    event.preventDefault();


    const form =
        document.getElementById(
            "registerSupplierForm"
        );


    const formData =
        new FormData(form);


    const request = {

        companyName:
            formData.get("companyName"),

        email:
            formData.get("email"),

        contact:
            formData.get("contact"),

        countryId:
            Number(
                formData.get("countryId")
            )

    };


    try {

        const response =
            await fetch(
                `${API_BASE_URL}/suppliers/register`,
                {

                    method: "POST",

                    headers: {

                        "Content-Type":
                            "application/json"

                    },

                    credentials: "include",

                    body:
                        JSON.stringify(request)

                }
            );


        const data =
            await response.json();


        if (!response.ok) {

            throw new Error(
                data.message ||
                "Supplier registration failed."
            );

        }


        alert(
            "Supplier registered successfully!"
        );


        form.reset();

        toggleSupplierModal(false);


        // Reload table

        await loadSuppliers();


    } catch (error) {

        console.error(
            "Registration error:",
            error
        );


        alert(
            error.message
        );

    }

}


/* =========================================================
   CHANGE SUPPLIER STATUS
   ========================================================= */

function changeStatus(supplierCode) {

    selectedSupplierCode =
        supplierCode;


    document.getElementById(
        "statusSupplierCode"
    ).textContent =
        supplierCode;


    const radios =
        document.querySelectorAll(
            'input[name="newSupplierStatus"]'
        );


    radios.forEach(function (radio) {

        radio.checked = false;

    });


    const modal =
        document.getElementById(
            "statusModal"
        );


    modal.classList.remove("hidden");

    modal.classList.add("flex");

}


/* =========================================================
   SAVE STATUS
   ========================================================= */

async function saveStatus() {

    if (!selectedSupplierCode) {

        return;

    }


    const selected =
        document.querySelector(
            'input[name="newSupplierStatus"]:checked'
        );


    if (!selected) {

        alert(
            "Please select a status."
        );

        return;

    }


    const status =
        selected.value;


    try {

        const response =
            await fetch(

                `${API_BASE_URL}/suppliers/` +
                `${encodeURIComponent(
                    selectedSupplierCode
                )}/status`,

                {

                    method: "PUT",

                    headers: {

                        "Content-Type":
                            "application/json"

                    },

                    credentials: "include",

                    body:
                        JSON.stringify({
                            status: status
                        })

                }

            );


        const data =
            await response.json();


        if (!response.ok) {

            throw new Error(
                data.message ||
                "Status update failed."
            );

        }


        alert(
            "Supplier status updated successfully!"
        );


        closeStatusModal();


        await loadSuppliers();


    } catch (error) {

        console.error(
            "Status update error:",
            error
        );


        alert(
            error.message
        );

    }

}


/* =========================================================
   MODAL
   ========================================================= */

function toggleSupplierModal(show) {

    const modal =
        document.getElementById(
            "supplierModal"
        );


    if (show) {

        modal.classList.remove(
            "hidden"
        );

        modal.classList.add(
            "flex"
        );

    } else {

        modal.classList.add(
            "hidden"
        );

        modal.classList.remove(
            "flex"
        );

    }

}


/* =========================================================
   CLOSE STATUS MODAL
   ========================================================= */

function closeStatusModal() {

    const modal =
        document.getElementById(
            "statusModal"
        );


    modal.classList.add(
        "hidden"
    );

    modal.classList.remove(
        "flex"
    );


    selectedSupplierCode =
        null;

}


/* =========================================================
   SEARCH
   ========================================================= */

function searchSuppliers() {

    const input =
        document.getElementById(
            "searchSupplier"
        );


    const filter =
        input.value.toLowerCase();


    const rows =
        document.querySelectorAll(
            "#supplierTable tr"
        );


    rows.forEach(function (row) {

        const text =
            row.textContent.toLowerCase();


        row.style.display =
            text.includes(filter)
                ? ""
                : "none";

    });

}


/* =========================================================
   HELPERS
   ========================================================= */

function getInitials(name) {

    if (!name) {

        return "SP";

    }


    return name
        .split(" ")
        .filter(word => word.length > 0)
        .slice(0, 2)
        .map(word =>
            word.charAt(0).toUpperCase()
        )
        .join("");

}


function escapeHtml(value) {

    if (value === null ||
        value === undefined) {

        return "";

    }


    return String(value)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");

}


function showSupplierError(message) {

    const table =
        document.getElementById(
            "supplierTable"
        );


    table.innerHTML = `

        <tr>

            <td colspan="6"
                class="p-8 text-center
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

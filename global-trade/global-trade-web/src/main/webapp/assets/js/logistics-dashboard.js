/* =========================================================
   API
========================================================= */

const API_BASE_URL =
    "/global-trade-web/api";


/* =========================================================
   DATA
========================================================= */

let shipments = [];


/* =========================================================
   PAGE LOAD
========================================================= */

document.addEventListener(
    "DOMContentLoaded",
    function () {

        loadShipments();

    }
);


/* =========================================================
   LOAD SHIPMENTS
========================================================= */

async function loadShipments() {

    try {

        const response =
            await fetch(
                `${API_BASE_URL}/Shipments/all`,
                {
                    method: "GET",
                    credentials: "include"
                }
            );


        if (!response.ok) {

            throw new Error(
                `HTTP ${response.status}`
            );

        }


        shipments =
            await response.json();


        console.log(
            "Shipments loaded:",
            shipments
        );


        renderShipments(
            shipments
        );


        updateStatistics(
            shipments
        );


    } catch (error) {

        console.error(
            "Failed to load shipments:",
            error
        );


        shipments = [];


        renderShipments([]);


        updateStatistics([]);


        alert(
            "Unable to load shipments."
        );

    }

}


/* =========================================================
   RENDER SHIPMENTS
========================================================= */

function renderShipments(data) {

    const table =
        document.getElementById(
            "shipmentTable"
        );


    table.innerHTML = "";


    if (!data ||
        data.length === 0) {

        table.innerHTML = `

            <tr>

                <td colspan="5"
                    class="p-8
                           text-center
                           text-slate-400">

                    <div class="flex
                                flex-col
                                items-center
                                gap-2">

                        <i class="fa-solid
                                  fa-truck-fast
                                  text-2xl
                                  text-slate-300">
                        </i>

                        <p class="text-xs
                                  font-semibold">

                            No shipments found.

                        </p>

                    </div>

                </td>

            </tr>

        `;

        return;

    }


    data.forEach(
        function (shipment) {

            const row =
                document.createElement(
                    "tr"
                );


            row.className =
                "hover:bg-slate-50 transition";


            row.innerHTML = `

                <!-- SHIPMENT -->

                <td class="p-4 pl-6">

                    <div class="flex
                                items-center
                                gap-3">

                        <div class="w-8 h-8
                                    rounded-lg
                                    bg-blue-50
                                    text-blue-600
                                    flex
                                    items-center
                                    justify-center">

                            <i class="fa-solid
                                      fa-truck">
                            </i>

                        </div>


                        <div>

                            <p class="font-bold
                                      text-slate-800">

                                ${escapeHtml(
                shipment.shipmentCode
            )}

                            </p>

                            <p class="text-[10px]
                                      text-slate-400">

                                Shipment

                            </p>

                        </div>

                    </div>

                </td>


                <!-- PURCHASE ORDER -->

                <td class="p-4">

                    <span class="font-bold
                                 text-slate-700">

                        ${escapeHtml(
                shipment.purchaseOrderCode
            )}

                    </span>

                </td>


                <!-- CARRIER -->

                <td class="p-4">

                    <span class="font-semibold
                                 text-slate-700">

                        ${escapeHtml(
                shipment.carrierName
            )}

                    </span>

                </td>


                <!-- DATE -->

                <td class="p-4">

                    ${escapeHtml(
                shipment.shipmentDate || "-"
            )}

                </td>


                <!-- STATUS -->

                <td class="p-4">

                    ${getStatusControl(
                shipment
            )}

                </td>

            `;


            table.appendChild(row);

        }
    );

}


/* =========================================================
   STATUS CONTROL
========================================================= */

function getStatusControl(
    shipment
) {

    const status =
        shipment.status;

    return `

        <div class="flex
                    items-center
                    gap-2">

            ${getStatusBadge(status)}

            <select

                class="border
                       border-slate-200
                       rounded-lg
                       px-2 py-1
                       text-[10px]
                       font-bold
                       bg-white
                       text-slate-600
                       focus:outline-none
                       focus:border-blue-600"

                onchange="
                    changeShipmentStatus(
                        '${escapeHtml(shipment.shipmentCode)}',
                        this.value,
                        '${escapeHtml(status)}'
                    )
                "
            >

                <option value="">
                    Change
                </option>

                <option value="CREATED"
                    ${status === "CREATED"
        ? "disabled"
        : ""}>

                    CREATED

                </option>

                <option value="PICKED_UP"
                    ${status === "PICKED_UP"
        ? "disabled"
        : ""}>

                    PICKED UP

                </option>

                <option value="IN_TRANSIT"
                    ${status === "IN_TRANSIT"
        ? "disabled"
        : ""}>

                    IN TRANSIT

                </option>

                <option value="CUSTOMS"
                    ${status === "CUSTOMS"
        ? "disabled"
        : ""}>

                    CUSTOMS

                </option>

                <option value="DELIVERED"
                    ${status === "DELIVERED"
        ? "disabled"
        : ""}>

                    DELIVERED

                </option>

            </select>

        </div>

    `;

}


/* =========================================================
   STATUS BADGE
========================================================= */

function getStatusBadge(status) {

    if (status === "CREATED") {

        return `

            <span class="inline-flex
                         items-center
                         gap-1.5
                         px-2.5 py-1
                         rounded-full
                         bg-blue-50
                         text-blue-700
                         text-[10px]
                         font-bold">

                <span class="w-1.5 h-1.5
                             rounded-full
                             bg-blue-500">
                </span>

                CREATED

            </span>

        `;

    }


    if (status === "PICKED_UP") {

        return `

            <span class="inline-flex
                         items-center
                         gap-1.5
                         px-2.5 py-1
                         rounded-full
                         bg-indigo-50
                         text-indigo-700
                         text-[10px]
                         font-bold">

                <span class="w-1.5 h-1.5
                             rounded-full
                             bg-indigo-500">
                </span>

                PICKED UP

            </span>

        `;

    }


    if (status === "IN_TRANSIT") {

        return `

            <span class="inline-flex
                         items-center
                         gap-1.5
                         px-2.5 py-1
                         rounded-full
                         bg-amber-50
                         text-amber-700
                         text-[10px]
                         font-bold">

                <span class="w-1.5 h-1.5
                             rounded-full
                             bg-amber-500">
                </span>

                IN TRANSIT

            </span>

        `;

    }


    if (status === "CUSTOMS") {

        return `

            <span class="inline-flex
                         items-center
                         gap-1.5
                         px-2.5 py-1
                         rounded-full
                         bg-purple-50
                         text-purple-700
                         text-[10px]
                         font-bold">

                <span class="w-1.5 h-1.5
                             rounded-full
                             bg-purple-500">
                </span>

                CUSTOMS

            </span>

        `;

    }


    if (status === "DELIVERED") {

        return `

            <span class="inline-flex
                         items-center
                         gap-1.5
                         px-2.5 py-1
                         rounded-full
                         bg-emerald-50
                         text-emerald-700
                         text-[10px]
                         font-bold">

                <span class="w-1.5 h-1.5
                             rounded-full
                             bg-emerald-500">
                </span>

                DELIVERED

            </span>

        `;

    }


    return `

        <span class="inline-flex
                     items-center
                     px-2.5 py-1
                     rounded-full
                     bg-slate-100
                     text-slate-600
                     text-[10px]
                     font-bold">

            ${escapeHtml(
        status || "UNKNOWN"
    )}

        </span>

    `;

}


/* =========================================================
   CHANGE SHIPMENT STATUS
========================================================= */

async function changeShipmentStatus(
    shipmentCode,
    newStatus,
    oldStatus
) {

    /* -----------------------------------------
       Validate selected status
    ----------------------------------------- */

    if (!newStatus) {

        return;

    }


    /* -----------------------------------------
       Prevent same status update
    ----------------------------------------- */

    if (newStatus === oldStatus) {

        return;

    }


    /* -----------------------------------------
       Confirm update
    ----------------------------------------- */

    const confirmed =
        confirm(
            `Change shipment status from ${oldStatus} to ${newStatus}?`
        );


    if (!confirmed) {

        renderShipments(shipments);

        return;

    }


    console.log(
        "Updating shipment status:",
        {
            shipmentId: shipmentCode,
            oldStatus: oldStatus,
            newStatus: newStatus
        }
    );


    try {

        /* -------------------------------------
           PUT REQUEST
        ------------------------------------- */

        const response =
            await fetch(
                `${API_BASE_URL}/Shipments/${encodeURIComponent(shipmentCode)}/status`,
                {

                    method: "PUT",

                    headers: {

                        "Content-Type":
                            "application/json"

                    },

                    credentials: "include",

                    body: JSON.stringify({

                        status: newStatus

                    })

                }
            );


        /* -------------------------------------
           HANDLE ERROR
        ------------------------------------- */

        if (!response.ok) {

            const errorData =
                await response.json()
                    .catch(
                        function () {

                            return null;

                        }
                    );


            console.error(
                "Status update failed:",
                errorData
            );


            throw new Error(
                errorData?.message ||
                `HTTP ${response.status}`
            );

        }


        /* -------------------------------------
           SUCCESS RESPONSE
        ------------------------------------- */

        const result =
            await response.json();


        console.log(
            "Status update successful:",
            result
        );


        /* -------------------------------------
           SUCCESS MESSAGE
        ------------------------------------- */

        alert(
            "Shipment status updated successfully."
        );


        /* -------------------------------------
           LOAD LATEST DATA
        ------------------------------------- */

        await loadShipments();


    } catch (error) {

        console.error(
            "Shipment status update error:",
            error
        );


        alert(
            error.message ||
            "Unable to update shipment status."
        );


        /* -------------------------------------
           RESTORE ORIGINAL DATA
        ------------------------------------- */

        renderShipments(
            shipments
        );

    }

}


/* =========================================================
   STATISTICS
========================================================= */

function updateStatistics(data) {

    const total =
        data.length;


    const created =
        data.filter(
            function (shipment) {

                return shipment.status === "CREATED";

            }
        ).length;


    const transit =
        data.filter(
            function (shipment) {

                return shipment.status === "IN_TRANSIT";

            }
        ).length;


    const delivered =
        data.filter(
            function (shipment) {

                return shipment.status === "DELIVERED";

            }
        ).length;


    document.getElementById(
        "totalShipments"
    ).textContent =
        total;


    document.getElementById(
        "createdShipments"
    ).textContent =
        created;


    document.getElementById(
        "transitShipments"
    ).textContent =
        transit;


    document.getElementById(
        "deliveredShipments"
    ).textContent =
        delivered;

}


/* =========================================================
   SEARCH
========================================================= */

function searchShipments() {

    const search =
        document.getElementById(
            "searchShipment"
        )
            .value
            .toLowerCase()
            .trim();


    /*
     * Empty search
     */

    if (!search) {

        renderShipments(
            shipments
        );

        return;

    }


    /*
     * Filter shipments
     */

    const filtered =
        shipments.filter(
            function (shipment) {

                return (

                    String(
                        shipment.shipmentCode || ""
                    )
                        .toLowerCase()
                        .includes(search)


                    ||


                    String(
                        shipment.purchaseOrderCode || ""
                    )
                        .toLowerCase()
                        .includes(search)


                    ||


                    String(
                        shipment.carrierName || ""
                    )
                        .toLowerCase()
                        .includes(search)


                    ||


                    String(
                        shipment.status || ""
                    )
                        .toLowerCase()
                        .includes(search)

                );

            }
        );


    renderShipments(
        filtered
    );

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


const API_BASE = "/global-trade-web/api/customs";


// =========================================================
// PAGE LOAD
// =========================================================

document.addEventListener("DOMContentLoaded", () => {

    loadAll();

});


// =========================================================
// LOAD EVERYTHING
// =========================================================

async function loadAll() {

    await Promise.all([
        loadCustomsShipments(),
        loadCustomsRecords()
    ]);

}


// =========================================================
// LOAD SHIPMENTS WAITING FOR CUSTOMS
// GET /customs/shipments
// =========================================================

async function loadCustomsShipments() {

    const table =
        document.getElementById("customsShipmentsTable");

    table.innerHTML = `
        <tr>
            <td colspan="7" class="empty-row">
                Loading shipments...
            </td>
        </tr>
    `;

    try {

        const response = await fetch(
            `${API_BASE}/shipments`,
            {
                method: "GET",
                credentials: "include",
                headers: {
                    "Accept": "application/json"
                }
            }
        );


        if (!response.ok) {

            throw new Error(
                `Failed to load shipments (${response.status})`
            );

        }


        const shipments =
            await response.json();


        document.getElementById("waitingCount")
            .textContent = shipments.length;


        if (!shipments.length) {

            table.innerHTML = `
                <tr>
                    <td colspan="7"
                        class="empty-row">

                        No shipments are waiting for customs.

                    </td>
                </tr>
            `;

            return;
        }


        table.innerHTML =
            shipments.map(shipment => `

                <tr>

                    <td>

                        <div style="
                            display:flex;
                            align-items:center;
                            gap:10px;
                        ">

                            <div style="
                                width:32px;
                                height:32px;
                                border-radius:9px;
                                background:#eff6ff;
                                color:#2563eb;
                                display:flex;
                                align-items:center;
                                justify-content:center;
                            ">

                                <i class="fa-solid fa-truck-fast"></i>

                            </div>

                            <div>

                                <div style="
                                    font-weight:700;
                                    color:#0f172a;
                                ">
                                    ${escapeHtml(
                shipment.shipmentCode
            )}
                                </div>

                                <div style="
                                    font-size:9px;
                                    color:#94a3b8;
                                    margin-top:2px;
                                ">
                                    Shipment
                                </div>

                            </div>

                        </div>

                    </td>


                    <td>
                        <strong>
                            ${escapeHtml(
                shipment.purchaseOrderCode || "-"
            )}
                        </strong>
                    </td>


                    <td>

                        <div style="
                            font-weight:600;
                        ">
                            ${escapeHtml(
                shipment.warehouseCode || "-"
            )}
                        </div>

                        <div style="
                            font-size:9px;
                            color:#94a3b8;
                            margin-top:2px;
                        ">
                            ${escapeHtml(
                shipment.warehouseName || ""
            )}
                        </div>

                    </td>


                    <td>
                        ${escapeHtml(
                shipment.carrierName || "-"
            )}
                    </td>


                    <td>
                        ${escapeHtml(
                shipment.shipmentDate || "-"
            )}
                    </td>


                    <td>

                        <span class="status-badge status-review">

                            <span>●</span>

                            ${escapeHtml(
                shipment.status || "CUSTOMS"
            )}

                        </span>

                    </td>


                    <td>

                        <button
                            class="btn-primary"
                            onclick="addToCustoms(
                                '${escapeJs(
                shipment.shipmentCode
            )}'
                            )">

                            <i class="fa-solid fa-plus"></i>

                            Add to Customs

                        </button>

                    </td>

                </tr>

            `).join("");


    } catch (error) {

        console.error(
            "Customs shipments error:",
            error
        );

        table.innerHTML = `
            <tr>
                <td colspan="7"
                    class="empty-row"
                    style="color:#dc2626;">

                    Failed to load customs shipments.

                </td>
            </tr>
        `;

    }

}


// =========================================================
// ADD SHIPMENT TO CUSTOMS
// POST /customs/{shipmentCode}/add
// =========================================================

async function addToCustoms(shipmentCode) {

    if (!shipmentCode) {
        return;
    }


    const confirmed =
        confirm(
            `Add shipment ${shipmentCode} to customs processing?`
        );


    if (!confirmed) {
        return;
    }


    try {

        const response =
            await fetch(
                `${API_BASE}/${encodeURIComponent(
                    shipmentCode
                )}/add`,
                {
                    method: "POST",
                    credentials: "include",
                    headers: {
                        "Accept": "application/json"
                    }
                }
            );


        const data =
            await response.json()
                .catch(() => null);


        if (!response.ok) {

            throw new Error(
                data?.message ||
                "Failed to add shipment to customs."
            );

        }


        alert(
            data?.message ||
            "Shipment added to customs successfully."
        );


        await loadAll();


    } catch (error) {

        console.error(
            "Add customs error:",
            error
        );

        alert(error.message);

    }

}


// =========================================================
// LOAD CUSTOMS RECORDS
// GET /customs/all
// =========================================================

async function loadCustomsRecords() {

    const table =
        document.getElementById(
            "customsRecordsTable"
        );

    table.innerHTML = `
        <tr>
            <td colspan="7"
                class="empty-row">

                Loading customs records...

            </td>
        </tr>
    `;


    try {

        const response =
            await fetch(
                `${API_BASE}/all`,
                {
                    method: "GET",
                    credentials: "include",
                    headers: {
                        "Accept": "application/json"
                    }
                }
            );


        if (!response.ok) {

            throw new Error(
                `Failed to load customs records (${response.status})`
            );

        }


        const records =
            await response.json();


        document.getElementById("recordsCount")
            .textContent = records.length;


        if (!records.length) {

            table.innerHTML = `
                <tr>
                    <td colspan="7"
                        class="empty-row">

                        No customs records found.

                    </td>
                </tr>
            `;

            return;
        }


        table.innerHTML =
            records.map(record => `

                <tr>

                    <td>

                        <strong>
                            #${record.customsId}
                        </strong>

                    </td>


                    <td>

                        <span style="
                            font-weight:700;
                            color:#0f172a;
                        ">

                            ${escapeHtml(
                record.shipmentCode || "-"
            )}

                        </span>

                    </td>


                    <td>

                        <span style="
                            color:#475569;
                        ">

                            ${escapeHtml(
                record.customsDocument || "-"
            )}

                        </span>

                    </td>


                    <td>
                        ${escapeHtml(
                record.declarationDate || "-"
            )}
                    </td>


                    <td>

                        <strong>

                            ${formatDuty(
                record.dutyAmount
            )}

                        </strong>

                    </td>


                    <td>

                        ${createStatusBadge(
                record.customsStatus
            )}

                    </td>


                    <td>

                        <div style="
                            display:flex;
                            align-items:center;
                            gap:7px;
                        ">

                            <select
                                id="status-${record.customsId}"
                                class="status-select">

                                ${getStatusOptions(
                record.customsStatus
            )}

                            </select>


                            <button
                                class="btn-primary"
                                onclick="updateCustomsStatus(
                                    ${record.customsId}
                                )">

                                Change

                            </button>

                        </div>

                    </td>

                </tr>

            `).join("");


    } catch (error) {

        console.error(
            "Customs records error:",
            error
        );

        table.innerHTML = `
            <tr>
                <td colspan="7"
                    class="empty-row"
                    style="color:#dc2626;">

                    Failed to load customs records.

                </td>
            </tr>
        `;

    }

}


// =========================================================
// STATUS OPTIONS
// =========================================================
//
// IMPORTANT:
// Keep these values exactly the same as your
// CustomsStatus enum.
// =========================================================

function getStatusOptions(currentStatus) {

    const statuses = [

        "PENDING",
        "UNDER_REVIEW",
        "CLEARED",
        "REJECTED"

    ];


    // Make sure current value is shown
    // even if it isn't in the list above.

    if (
        currentStatus &&
        !statuses.includes(currentStatus)
    ) {

        statuses.unshift(currentStatus);

    }


    return statuses.map(status => `

        <option
            value="${escapeHtml(status)}"
            ${status === currentStatus ? "selected" : ""}>

            ${escapeHtml(status)}

        </option>

    `).join("");

}


// =========================================================
// UPDATE CUSTOMS STATUS
// PUT /customs/{id}/status
// =========================================================

async function updateCustomsStatus(customsId) {

    const select =
        document.getElementById(
            `status-${customsId}`
        );


    if (!select) {
        return;
    }


    const status =
        select.value;


    if (!status) {

        alert(
            "Please select a customs status."
        );

        return;
    }


    try {

        const response =
            await fetch(
                `${API_BASE}/${customsId}/status`,
                {
                    method: "PUT",

                    credentials: "include",

                    headers: {
                        "Content-Type":
                            "application/json",

                        "Accept":
                            "application/json"
                    },

                    body: JSON.stringify({
                        status: status
                    })
                }
            );


        const data =
            await response.json()
                .catch(() => null);


        if (!response.ok) {

            throw new Error(
                data?.message ||
                "Failed to update customs status."
            );

        }


        alert(
            data?.message ||
            "Customs status updated successfully."
        );


        await loadCustomsRecords();


    } catch (error) {

        console.error(
            "Update customs status error:",
            error
        );

        alert(error.message);

    }

}


// =========================================================
// STATUS BADGE
// =========================================================

function createStatusBadge(status) {

    const value =
        status || "UNKNOWN";


    let cssClass =
        "status-review";


    if (value === "PENDING") {

        cssClass =
            "status-pending";

    } else if (value === "CLEARED") {

        cssClass =
            "status-cleared";

    } else if (value === "REJECTED") {

        cssClass =
            "status-rejected";

    } else if (
        value === "UNDER_REVIEW"
    ) {

        cssClass =
            "status-review";

    }


    return `

        <span class="status-badge ${cssClass}">

            <span>●</span>

            ${escapeHtml(value)}

        </span>

    `;

}


// =========================================================
// DUTY FORMAT
// =========================================================

function formatDuty(value) {

    const amount =
        Number(value);


    if (Number.isNaN(amount)) {

        return "0.00";

    }


    return amount.toFixed(2);

}


// =========================================================
// HTML ESCAPE
// =========================================================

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


// =========================================================
// JS STRING ESCAPE
// =========================================================

function escapeJs(value) {

    if (value === null ||
        value === undefined) {

        return "";

    }


    return String(value)
        .replace(/\\/g, "\\\\")
        .replace(/'/g, "\\'");
}


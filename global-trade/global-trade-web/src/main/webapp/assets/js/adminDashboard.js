document.addEventListener(
    "DOMContentLoaded",
    () => {

        loadRecentActivity();

    }
);

async function loadRecentActivity() {

    const tableBody =
        document.getElementById(
            "recentActivityTableBody"
        );

    if (!tableBody) {
        return;
    }


    try {

        const response = await fetch(
            "/global-trade-web/api/audit-logs/recent?limit=5",
            {
                method: "GET",
                credentials: "include"
            }
        );


        if (!response.ok) {

            throw new Error(
                "Failed to load recent audit logs"
            );
        }


        const logs =
            await response.json();


        tableBody.innerHTML = "";


        if (logs.length === 0) {

            tableBody.innerHTML = `
                <tr>

                    <td colspan="5"
                        class="px-5 py-8
                               text-center
                               text-sm
                               text-slate-400">

                        No recent activity found.

                    </td>

                </tr>
            `;

            return;
        }


        logs.forEach(log => {

            const row =
                document.createElement("tr");

            row.className =
                "hover:bg-slate-50 transition";


            row.innerHTML = `

                <td class="px-5 py-3">

                    <p class="font-semibold
                              text-slate-700">

                        ${escapeHtml(
                formatAction(log.action)
            )}

                    </p>

                    <p class="text-[10px]
                              text-slate-400
                              mt-0.5">

                        ${escapeHtml(
                log.description || ""
            )}

                    </p>

                </td>


                <td class="px-5 py-3">

                    <p class="text-xs
                              font-medium
                              text-slate-600">

                        ${escapeHtml(
                log.email || "-"
            )}

                    </p>

                </td>


                <td class="px-5 py-3">

                    <span class="
                        px-2.5
                        py-1
                        rounded-lg
                        bg-blue-50
                        text-blue-700
                        border
                        border-blue-200
                        text-[10px]
                        font-bold">

                        ${escapeHtml(
                getModuleName(log.action)
            )}

                    </span>

                </td>


                <td class="
                    px-5 py-3
                    text-xs
                    text-slate-400">

                    ${formatAuditTime(
                log.timestamp
            )}

                </td>


                <td class="px-5 py-3">

                    ${createAuditStatusBadge(
                log.status
            )}

                </td>

            `;

            tableBody.appendChild(row);

        });


    } catch (error) {

        console.error(
            "Recent activity error:",
            error
        );


        tableBody.innerHTML = `

            <tr>

                <td colspan="5"
                    class="px-5 py-8
                           text-center
                           text-sm
                           text-rose-500">

                    Failed to load recent activity.

                </td>

            </tr>

        `;
    }
}

function formatAction(action) {

    if (!action) {
        return "-";
    }

    return action
        .toLowerCase()
        .split("_")
        .map(word =>
            word.charAt(0).toUpperCase() +
            word.slice(1)
        )
        .join(" ");
}

function getModuleName(action) {

    if (!action) {
        return "System";
    }

    if (action.includes("CUSTOMS")) {
        return "Customs";
    }

    if (action.includes("SHIPMENT")) {
        return "Shipments";
    }

    if (action.includes("INVENTORY")) {
        return "Inventory";
    }

    if (action.includes("USER")) {
        return "Users";
    }

    if (action.includes("PURCHASE_ORDER")) {
        return "Purchase Orders";
    }

    if (action.includes("SUPPLIER")) {
        return "Suppliers";
    }

    return "System";
}

function createAuditStatusBadge(status) {

    if (status === "SUCCESS") {

        return `
            <span class="
                px-2 py-1
                rounded
                bg-emerald-50
                text-emerald-600
                font-bold">

                SUCCESS

            </span>
        `;
    }


    if (status === "FAILURE") {

        return `
            <span class="
                px-2 py-1
                rounded
                bg-rose-50
                text-rose-600
                font-bold">

                FAILURE

            </span>
        `;
    }


    return `
        <span class="
            px-2 py-1
            rounded
            bg-amber-50
            text-amber-600
            font-bold">

            ${status || "UNKNOWN"}

        </span>
    `;
}

function formatAuditTime(timestamp) {

    if (!timestamp) {
        return "-";
    }

    const date =
        new Date(timestamp);

    if (isNaN(date.getTime())) {
        return "-";
    }

    return date.toLocaleString(
        "en-GB",
        {
            day: "2-digit",
            month: "short",
            year: "numeric",
            hour: "2-digit",
            minute: "2-digit"
        }
    );
}

function escapeHtml(value) {

    return String(value ?? "")
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#039;");
}
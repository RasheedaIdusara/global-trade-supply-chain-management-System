const API_BASE_URL = "/global-trade-web/api";


let performanceData = [];


/* =========================================================
   PAGE LOAD
   ========================================================= */

document.addEventListener(
    "DOMContentLoaded",
    function () {

        loadVendorPerformance();

    }
);


/* =========================================================
   LOAD PERFORMANCE
   ========================================================= */

async function loadVendorPerformance() {

    try {

        const response = await fetch(
            `${API_BASE_URL}/supplier-performance/all`,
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
                `Failed to load supplier performance. HTTP ${response.status}`
            );

        }


        performanceData =
            await response.json();


        console.log(
            "Supplier performance data:",
            performanceData
        );


        renderPerformance(
            performanceData
        );


        updateStatistics(
            performanceData
        );


    } catch (error) {

        console.error(
            "Performance loading error:",
            error
        );


        showPerformanceError(
            "Unable to load supplier performance."
        );

    }

}


/* =========================================================
   RENDER TABLE
   ========================================================= */

function renderPerformance(data) {

    const table =
        document.getElementById(
            "performanceTable"
        );


    if (!table) {

        console.error(
            "performanceTable element not found."
        );

        return;

    }


    table.innerHTML = "";


    /* =====================================================
       NO DATA
       ===================================================== */

    if (!data || data.length === 0) {

        table.innerHTML = `

            <tr>

                <td colspan="7"
                    class="p-10 text-center">

                    <div class="text-slate-400">

                        <i class="fa-solid
                                  fa-chart-simple
                                  text-3xl mb-3">
                        </i>

                        <p class="font-semibold">

                            No performance data found

                        </p>

                        <p class="text-xs mt-1">

                            Supplier performance
                            information will appear here.

                        </p>

                    </div>

                </td>

            </tr>

        `;

        return;

    }


    /* =====================================================
       LOOP THROUGH PERFORMANCE DATA
       ===================================================== */

    data.forEach(function (item) {


        /* =================================================
           DTO VALUES
           ================================================= */

        const supplierCode =
            item.supplierCode || "-";


        const companyName =
            item.companyName || "Unknown Supplier";


        const country =
            item.country || "-";


        const deliveryScore =
            Number(
                item.deliveryScore || 0
            );


        const qualityScore =
            Number(
                item.qualityScore || 0
            );


        const reliabilityScore =
            Number(
                item.reliabilityScore || 0
            );


        const overall =
            Number(
                item.overallScore || 0
            );


        /* =================================================
           PERFORMANCE STATUS
           ================================================= */

        const status =
            getPerformanceStatus(
                overall
            );


        /* =================================================
           SUPPLIER INITIALS
           ================================================= */

        const initials =
            getInitials(
                companyName
            );


        /* =================================================
           CREATE TABLE ROW
           ================================================= */

        const row =
            document.createElement("tr");


        row.className =
            "hover:bg-slate-50/60 transition-colors";


        row.innerHTML = `

            <!-- =========================================
                 SUPPLIER
            ========================================== -->

            <td class="p-4 pl-6">

                <div class="flex items-center gap-3">

                    <!-- INITIALS -->

                    <div class="w-9 h-9
                                rounded-lg
                                bg-blue-100
                                text-blue-700
                                font-bold
                                flex items-center
                                justify-center">

                        ${escapeHtml(initials)}

                    </div>


                    <!-- SUPPLIER INFORMATION -->

                    <div>

                        <p class="font-bold
                                  text-slate-900">

                            ${escapeHtml(
            companyName
        )}

                        </p>


                        <p class="text-[10px]
                                  text-slate-400">

                            ${escapeHtml(
            supplierCode
        )}

                        </p>

                    </div>

                </div>

            </td>


            <!-- =========================================
                 COUNTRY
            ========================================== -->

            <td class="p-4">

                <span class="px-2.5 py-1
                             rounded-md
                             text-[10px]
                             font-bold
                             bg-slate-100
                             text-slate-700">

                    ${escapeHtml(country)}

                </span>

            </td>


            <!-- =========================================
                 DELIVERY
            ========================================== -->

            <td class="p-4">

                <div class="flex
                            items-center
                            gap-2">


                    <!-- PROGRESS BAR -->

                    <div class="w-20
                                h-1.5
                                bg-slate-100
                                rounded-full
                                overflow-hidden">

                        <div class="h-full
                                    bg-emerald-500
                                    rounded-full"

                             style="width:
                                    ${Math.min(
            Math.max(
                deliveryScore,
                0
            ),
            100
        )}%">

                        </div>

                    </div>


                    <!-- PERCENTAGE -->

                    <span class="font-bold
                                 text-slate-700">

                        ${deliveryScore.toFixed(1)}

                    </span>

                </div>

            </td>


            <!-- =========================================
                 QUALITY
            ========================================== -->

            <td class="p-4">

                <div class="flex
                            items-center
                            gap-1.5">

                    <i class="fa-solid
                              fa-star
                              text-amber-400">
                    </i>


                    <span class="font-bold">

                        ${qualityScore.toFixed(1)}

                    </span>

                </div>

            </td>


            <!-- =========================================
                 RELIABILITY
            ========================================== -->

            <td class="p-4">

                <div class="flex
                            items-center
                            gap-1.5">

                    <i class="fa-solid
                              fa-shield-halved
                              text-blue-500">
                    </i>


                    <span class="font-bold">

                        ${reliabilityScore.toFixed(1)}

                    </span>

                </div>

            </td>


            <!-- =========================================
                 OVERALL
            ========================================== -->

            <td class="p-4">

                <span class="text-sm
                             font-black
                             text-slate-900">

                    ${overall.toFixed(1)}

                </span>


                <span class="text-[10px]
                             text-slate-400">

                    / 5.0

                </span>

            </td>


            <!-- =========================================
                 STATUS
            ========================================== -->

            <td class="p-4">

                <span class="inline-flex
                             items-center
                             gap-1.5
                             px-2.5 py-1
                             rounded-full
                             text-[10px]
                             font-bold
                             ${status.className}">


                    <!-- STATUS DOT -->

                    <span class="w-1.5 h-1.5
                                 rounded-full
                                 ${status.dot}">
                    </span>


                    ${status.label}

                </span>

            </td>

        `;


        table.appendChild(row);

    });

}


/* =========================================================
   STATISTICS
   ========================================================= */

function updateStatistics(data) {


    /* =====================================================
       NO DATA
    ===================================================== */

    if (!data || data.length === 0) {

        document.getElementById(
            "totalSuppliers"
        ).textContent = "0";


        document.getElementById(
            "averageRating"
        ).innerHTML = `

            0.0

            <span class="text-xs
                         font-semibold
                         text-slate-400">

                / 5.0

            </span>

        `;


        document.getElementById(
            "averageDelivery"
        ).textContent = "0%";


        document.getElementById(
            "topPerformer"
        ).textContent = "-";


        document.getElementById(
            "topPerformerRating"
        ).textContent = "-";


        return;

    }


    /* =====================================================
       TOTAL SUPPLIERS
    ===================================================== */

    document.getElementById(
        "totalSuppliers"
    ).textContent =
        data.length;


    /* =====================================================
       AVERAGE RATING
    ===================================================== */

    const totalRating =
        data.reduce(
            function (sum, item) {

                return sum +
                    Number(
                        item.overallScore || 0
                    );

            },
            0
        );


    const averageRating =
        totalRating / data.length;


    document.getElementById(
        "averageRating"
    ).innerHTML = `

        ${averageRating.toFixed(1)}

        <span class="text-xs
                     font-semibold
                     text-slate-400">

            / 5.0

        </span>

    `;


    /* =====================================================
       AVERAGE DELIVERY
    ===================================================== */

    const totalDelivery =
        data.reduce(
            function (sum, item) {

                return sum +
                    Math.min(
                        Math.max(
                            (item.deliveryScore / 5) * 100,
                            0
                        ),
                        100
                    );

            },
            0
        );


    const averageDelivery =
        totalDelivery / data.length;


    document.getElementById(
        "averageDelivery"
    ).textContent =
        `${averageDelivery.toFixed(1)}%`;


    /* =====================================================
       TOP PERFORMER
    ===================================================== */

    const topPerformer =
        data.reduce(
            function (best, current) {

                return Number(
                    current.overallScore || 0
                ) >

                Number(
                    best.overallScore || 0
                )

                    ? current
                    : best;

            },
            data[0]
        );


    /* =====================================================
       TOP PERFORMER NAME
       ===================================================== */

    document.getElementById(
        "topPerformer"
    ).textContent =
        topPerformer.companyName || "-";


    /* =====================================================
       TOP PERFORMER RATING
       ===================================================== */

    document.getElementById(
        "topPerformerRating"
    ).textContent =
        `${Number(
            topPerformer.overallScore || 0
        ).toFixed(1)} / 5.0 ★`;

}


/* =========================================================
   PERFORMANCE STATUS
   ========================================================= */

function getPerformanceStatus(score) {

    score = Number(score);


    /* =====================================================
       EXCELLENT
    ===================================================== */

    if (score >= 4.5) {

        return {

            label: "EXCELLENT",

            className:
                "bg-emerald-100 text-emerald-800",

            dot:
                "bg-emerald-600"

        };

    }


    /* =====================================================
       GOOD
    ===================================================== */

    if (score >= 3.5) {

        return {

            label: "GOOD",

            className:
                "bg-blue-100 text-blue-800",

            dot:
                "bg-blue-600"

        };

    }


    /* =====================================================
       AVERAGE
    ===================================================== */

    if (score >= 2.5) {

        return {

            label: "AVERAGE",

            className:
                "bg-amber-100 text-amber-800",

            dot:
                "bg-amber-600"

        };

    }


    /* =====================================================
       NEEDS IMPROVEMENT
    ===================================================== */

    return {

        label: "NEEDS IMPROVEMENT",

        className:
            "bg-red-100 text-red-800",

        dot:
            "bg-red-600"

    };

}


/* =========================================================
   SEARCH
   ========================================================= */

function searchPerformance() {

    const input =
        document.getElementById(
            "searchSupplier"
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
            "#performanceTable tr"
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
   INITIALS
   ========================================================= */

function getInitials(name) {

    if (!name) {

        return "SP";

    }


    return String(name)

        .trim()

        .split(/\s+/)

        .filter(
            function (word) {

                return word.length > 0;

            }
        )

        .slice(0, 2)

        .map(
            function (word) {

                return word
                    .charAt(0)
                    .toUpperCase();

            }
        )

        .join("");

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

function showPerformanceError(message) {

    const table =
        document.getElementById(
            "performanceTable"
        );


    if (!table) {

        return;

    }


    table.innerHTML = `

        <tr>

            <td colspan="7"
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

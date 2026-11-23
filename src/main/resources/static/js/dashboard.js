async function loadSalesPurchaseSummary() {

    try {

        const data =
            await loadJson("/dashboard/sales-purchase");

        document.getElementById("totalSales")
            .textContent =
            formatCurrency(data.totalSales);

        document.getElementById("totalPurchases")
            .textContent =
            formatCurrency(data.totalPurchases);

        document.getElementById("salesDifference")
            .textContent =
            formatCurrency(data.difference);

    } catch (error) {

        console.error(error);
    }
}

async function loadEmployeeAttendanceSummary() {

    try {

        const data =
            await loadJson(
                "/dashboard/employee-attendance"
            );

        document.getElementById("totalEmployees")
            .textContent =
            data.totalEmployees;

        document.getElementById("presentToday")
            .textContent =
            data.presentToday;

        document.getElementById("absentToday")
            .textContent =
            data.absentToday;

        document.getElementById("onLeaveToday")
            .textContent =
            data.onLeaveToday;

    } catch (error) {

        console.error(error);
    }
}

async function loadInventorySummary() {

    try {

        const data =
            await loadJson(
                "/dashboard/inventory-summary"
            );

        document.getElementById("lowStockItems")
            .textContent =
            data.lowStockItems;

    } catch (error) {

        console.error(error);
    }
}

async function loadBranchSales() {

    try {

        const data =
            await loadJson(
                "/sales/branch-wise"
            );

        renderTable(
            "branchSalesTable",
            data
        );

    } catch (error) {

        console.error(error);
    }
}

async function loadMonthlySales() {

    const year =
        document.getElementById("reportYear").value;

    const month =
        document.getElementById("reportMonth").value;

    try {

        const data =
            await loadJson(
                `/sales/monthly?year=${year}&month=${month}`
            );

        document.getElementById("monthlySales")
            .textContent =
            formatCurrency(data);

    } catch (error) {

        console.error(error);
    }
}

document.addEventListener("DOMContentLoaded", function () {

    loadSalesPurchaseSummary();
    loadEmployeeAttendanceSummary();
    loadInventorySummary();
    loadBranchSales();
    loadMonthlySales();

});
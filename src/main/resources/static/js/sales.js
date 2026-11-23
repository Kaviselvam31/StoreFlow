async function loadSales() {

    try {

        const data =
            await loadJson("/sales");

        renderTable(
            "salesTable",
            data
        );

    } catch (error) {

        console.error(error);
    }
}

async function loadDailySales() {

    const date =
        document.getElementById("saleDate").value;

    if (!date) {
        return;
    }

    try {

        const data =
            await loadJson(
                `/sales/daily?date=${date}`
            );

        document.getElementById("dailySales")
            .textContent =
            formatCurrency(data);

    } catch (error) {

        console.error(error);
    }
}

document.addEventListener(
    "DOMContentLoaded",
    function () {

        loadSales();
        loadDailySales();

    }
);
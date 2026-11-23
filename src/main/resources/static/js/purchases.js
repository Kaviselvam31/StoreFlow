async function loadPurchases() {

    try {

        const data =
            await loadJson("/purchase");

        renderTable(
            "purchasesTable",
            data
        );

    } catch (error) {

        console.error(error);
    }
}

async function loadTotalPurchases() {

    try {

        const data =
            await loadJson("/purchase/total");

        document.getElementById("totalPurchases")
            .textContent =
            formatCurrency(data);

    } catch (error) {

        console.error(error);
    }
}

document.addEventListener(
    "DOMContentLoaded",
    function () {

        loadPurchases();
        loadTotalPurchases();

    }
);
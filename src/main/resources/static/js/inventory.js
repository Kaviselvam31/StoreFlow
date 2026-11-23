async function loadInventory() {

    try {

        const data =
            await loadJson("/inventory");

        renderTable(
            "inventoryTable",
            data
        );

    } catch (error) {

        console.error(error);
    }
}

async function loadLowStock() {

    try {

        const data =
            await loadJson("/inventory/low-stock");

        renderTable(
            "lowStockTable",
            data
        );

    } catch (error) {

        console.error(error);
    }
}

document.addEventListener(
    "DOMContentLoaded",
    function () {

        loadInventory();
        loadLowStock();

    }
);
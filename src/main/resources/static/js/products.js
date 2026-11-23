async function loadProducts() {

    try {

        const data =
            await loadJson("/product");

        renderTable(
            "productsTable",
            data
        );

    } catch (error) {

        document.getElementById("productsTable")
            .innerHTML =
            `<div class="message error">${escapeHtml(error.message)}</div>`;
    }
}

document.getElementById("productForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();

        const product = {

            productName:
                document.getElementById("productName").value,

            brand:
                document.getElementById("brand").value,

            categoryId:
                Number(document.getElementById("categoryId").value),

            supplierId:
                Number(document.getElementById("supplierId").value),

            barcode:
                document.getElementById("barcode").value,

            mrp:
                Number(document.getElementById("mrp").value),

            sellingPrice:
                Number(document.getElementById("sellingPrice").value),

            discountPercentage:
                Number(
                    document.getElementById(
                        "discountPercentage"
                    ).value
                ),

            manufactureDate:
                document.getElementById(
                    "manufactureDate"
                ).value || null,

            expiryDate:
                document.getElementById(
                    "expiryDate"
                ).value || null,

            weight:
                document.getElementById("weight").value,

            unit:
                document.getElementById("unit").value,

            description:
                document.getElementById(
                    "description"
                ).value,

            status:
                document.getElementById("status").value
        };

        try {

            const response =
                await apiFetch(
                    "/product",
                    {
                        method: "POST",
                        body: JSON.stringify(product)
                    }
                );

            const data = await response.json();

            if (!response.ok) {
                throw new Error(
                    data.message || "Unable to create product"
                );
            }

            showMessage(
                "productMessage",
                "Product added successfully.",
                "success"
            );

            document.getElementById("productForm")
                .reset();

            document.getElementById("status")
                .value = "ACTIVE";

            loadProducts();

        } catch (error) {

            showMessage(
                "productMessage",
                error.message,
                "error"
            );
        }

    });

document.addEventListener(
    "DOMContentLoaded",
    loadProducts
);
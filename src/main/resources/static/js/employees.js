async function loadEmployees() {

    try {

        const data =
            await loadJson("/employee");

        renderTable(
            "employeesTable",
            data
        );

    } catch (error) {

        console.error(error);
    }
}

document.addEventListener(
    "DOMContentLoaded",
    loadEmployees
);
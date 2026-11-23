async function loadAttendance() {

    try {

        const data =
            await loadJson("/attendance");

        renderTable(
            "attendanceTable",
            data
        );

    } catch (error) {

        console.error(error);
    }
}

document.addEventListener(
    "DOMContentLoaded",
    loadAttendance
);
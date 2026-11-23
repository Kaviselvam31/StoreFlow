async function loadLeaves() {

    try {

        const data =
            await loadJson("/leave-request");

        renderTable(
            "leaveTable",
            data
        );

    } catch (error) {

        console.error(error);
    }
}

document.getElementById("leaveForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();

        const leaveRequest = {

            employeeId:
                Number(
                    document.getElementById(
                        "employeeId"
                    ).value
                ),

            leaveType:
                document.getElementById(
                    "leaveType"
                ).value,

            startDate:
                document.getElementById(
                    "startDate"
                ).value,

            endDate:
                document.getElementById(
                    "endDate"
                ).value,

            reason:
                document.getElementById(
                    "reason"
                ).value,

            status: "PENDING"
        };

        try {

            const response =
                await apiFetch(
                    "/leave-request",
                    {
                        method: "POST",
                        body:
                            JSON.stringify(
                                leaveRequest
                            )
                    }
                );

            const data =
                await response.json();

            if (!response.ok) {

                throw new Error(
                    data.message ||
                    "Unable to submit leave request"
                );
            }

            showMessage(
                "leaveMessage",
                "Leave request submitted successfully.",
                "success"
            );

            document.getElementById(
                "leaveForm"
            ).reset();

            loadLeaves();

        } catch (error) {

            showMessage(
                "leaveMessage",
                error.message,
                "error"
            );
        }

    });

document.addEventListener(
    "DOMContentLoaded",
    loadLeaves
);
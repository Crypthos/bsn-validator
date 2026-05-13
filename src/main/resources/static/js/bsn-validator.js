(function () {
    const input = document.getElementById("bsnInput")
    const button = document.getElementById("validateButton")
    const result = document.getElementById("resultMessage")

    if (!input || !button || !result) return;

    button.addEventListener("click", async () => {
        const bsn = input.value.trim();
        if (!bsn) {
            result.textContent = "Please enter a BSN";
            return;
        }

        try {
            const response = await fetch("/api/bsn/validate", {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify({bsn: bsn})
            });

            const data = await response.json();
            result.textContent = data.valid ? "Geldig BSN" : "Ongeldig BSN"
        } catch (error) {
            console.error("Error validating BSN:", error);
            result.textContent = "Kon BSN niet valideren!";
        }
    });
})();
// Small client-side convenience only; server-side validation remains authoritative.
document.addEventListener("DOMContentLoaded", function () {
    const dateInput = document.querySelector('input[name="appointmentDate"]');
    if (dateInput) {
        const today = new Date();
        const localDate = new Date(today.getTime() - today.getTimezoneOffset() * 60000)
            .toISOString().slice(0, 10);
        dateInput.min = localDate;
    }
});

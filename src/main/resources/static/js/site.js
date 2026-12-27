document.addEventListener("change", (event) => {
    if (event.target.matches("[data-auto-submit]")) {
        event.target.form.requestSubmit();
    }
});

document.addEventListener("click", (event) => {
    const button = event.target.closest("[data-dismiss-alert]");
    if (button) {
        button.parentElement.parentElement.remove();
    }
});

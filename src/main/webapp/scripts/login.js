document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("loginForm");
    const emailInput = document.getElementById("email");
    const passwordInput = document.getElementById("password");
    const emailError = document.getElementById("emailError");
    const passwordError = document.getElementById("passwordError");

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    function validaEmail() {
        const valore = emailInput.value.trim();
        if (valore === "") {
            emailError.textContent = "Inserisci l'indirizzo email.";
            return false;
        }
        if (!emailRegex.test(valore)) {
            emailError.textContent = "Inserisci un indirizzo email valido.";
            return false;
        }
        emailError.textContent = "";
        return true;
    }

    function validaPassword() {
        const valore = passwordInput.value;
        if (valore.trim() === "") {
            passwordError.textContent = "Inserisci la password.";
            return false;
        }
        passwordError.textContent = "";
        return true;
    }

    emailInput.addEventListener("change", validaEmail);
    passwordInput.addEventListener("change", validaPassword);

    form.addEventListener("submit", (event) => {
        const emailValida = validaEmail();
        const passwordValida = validaPassword();

        if (!emailValida || !passwordValida) {
            event.preventDefault();
            if (!emailValida) {
                emailInput.focus();
            } else {
                passwordInput.focus();
            }
        }
    });
});
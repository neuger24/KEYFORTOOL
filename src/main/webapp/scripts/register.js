document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("registerForm");
    const usernameInput = document.getElementById("username");
    const emailInput = document.getElementById("email");
    const nomeInput = document.getElementById("nome");
    const cognomeInput = document.getElementById("cognome");
    const dataInput = document.getElementById("data_di_nascita");
    const passwordInput = document.getElementById("password");
    const confirmPasswordInput = document.getElementById("confirmPassword");
    const termsInput = document.getElementById("terms");

    const usernameError = document.getElementById("usernameError");
    const emailError = document.getElementById("emailError");
    const nomeError = document.getElementById("nomeError");
    const cognomeError = document.getElementById("cognomeError");
    const dataError = document.getElementById("dataError");
    const passwordError = document.getElementById("passwordError");
    const confirmPasswordError = document.getElementById("confirmPasswordError");
    const termsError = document.getElementById("termsError");

    const usernameRegex = /^[a-zA-Z0-9_]{3,20}$/;
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    const nomeRegex = /^[a-zA-ZàèéìòùÀÈÉÌÒÙ' -]{2,50}$/;
    const passwordRegex = /^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d@$!%*?&]{8,}$/;

    function validaUsername() {
        const val = usernameInput.value.trim();
        if (!usernameRegex.test(val)) {
            usernameError.textContent = "Inserisci un username di 3-20 caratteri (lettere, numeri o _).";
            return false;
        }
        usernameError.textContent = "";
        return true;
    }

    function validaEmail() {
        const val = emailInput.value.trim();
        if (!emailRegex.test(val)) {
            emailError.textContent = "Inserisci un indirizzo email valido.";
            return false;
        }
        emailError.textContent = "";
        return true;
    }

    function validaNome() {
        const val = nomeInput.value.trim();
        if (!nomeRegex.test(val)) {
            nomeError.textContent = "Inserisci un nome valido (almeno 2 caratteri).";
            return false;
        }
        nomeError.textContent = "";
        return true;
    }

    function validaCognome() {
        const val = cognomeInput.value.trim();
        if (!nomeRegex.test(val)) {
            cognomeError.textContent = "Inserisci un cognome valido (almeno 2 caratteri).";
            return false;
        }
        cognomeError.textContent = "";
        return true;
    }

    function validaData() {
        if (dataInput.value === "") {
            dataError.textContent = "Seleziona la data di nascita.";
            return false;
        }
        const selezionata = new Date(dataInput.value + "T00:00:00");
        const oggi = new Date();
        oggi.setHours(0, 0, 0, 0);
        if (selezionata >= oggi) {
            dataError.textContent = "La data di nascita deve essere precedente ad oggi.";
            return false;
        }
        dataError.textContent = "";
        return true;
    }

    function validaPassword() {
        const val = passwordInput.value;
        if (!passwordRegex.test(val)) {
            passwordError.textContent = "Minimo 8 caratteri, con almeno una lettera e un numero.";
            return false;
        }
        passwordError.textContent = "";
        return true;
    }

    function validaConfirmPassword() {
        if (confirmPasswordInput.value === "" || confirmPasswordInput.value !== passwordInput.value) {
            confirmPasswordError.textContent = "Le password non coincidono.";
            return false;
        }
        confirmPasswordError.textContent = "";
        return true;
    }

    function validaTerms() {
        if (!termsInput.checked) {
            termsError.textContent = "Devi accettare i termini e le condizioni.";
            return false;
        }
        termsError.textContent = "";
        return true;
    }

    usernameInput.addEventListener("change", validaUsername);
    emailInput.addEventListener("change", validaEmail);
    nomeInput.addEventListener("change", validaNome);
    cognomeInput.addEventListener("change", validaCognome);
    dataInput.addEventListener("change", validaData);
    passwordInput.addEventListener("change", () => {
        validaPassword();
        if (confirmPasswordInput.value !== "") {
            validaConfirmPassword();
        }
    });
    confirmPasswordInput.addEventListener("change", validaConfirmPassword);
    termsInput.addEventListener("change", validaTerms);

    form.addEventListener("submit", (event) => {
        const controlli = [
            { ok: validaUsername(), el: usernameInput },
            { ok: validaEmail(), el: emailInput },
            { ok: validaNome(), el: nomeInput },
            { ok: validaCognome(), el: cognomeInput },
            { ok: validaData(), el: dataInput },
            { ok: validaPassword(), el: passwordInput },
            { ok: validaConfirmPassword(), el: confirmPasswordInput },
            { ok: validaTerms(), el: termsInput }
        ];

        const primoErrore = controlli.find((c) => !c.ok);
        if (primoErrore) {
            event.preventDefault();
            primoErrore.el.focus();
        }
    });
});
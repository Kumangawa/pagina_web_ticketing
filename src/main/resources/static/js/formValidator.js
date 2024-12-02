document.addEventListener("DOMContentLoaded", function () {
    var register_form = document.querySelector("#register_form");
    var firstName = document.querySelector("#firstname");
    var lastName = document.querySelector("#lastname");
    var userName = document.querySelector("#username");
    var password = document.querySelector("#password");
    var password_confirm = document.querySelector("#password_confirm");
    var submitContainer = document.querySelector("#register_submit_container");

    var keys = [
        {
            field: firstName,
            verifierFunc: val => /^[a-zA-Z]+$/.test(val)
        },
        {
            field: lastName,
            verifierFunc: val => /^[a-zA-Z]+$/.test(val)
        },
        {
            field: userName,
            verifierFunc: val => /^[a-zA-Z0-9_]+$/.test(val)
        },
        {
            field: password,
            verifierFunc: val => /^[a-zA-Z0-9_]{8,15}$/.test(val)
        },
        {
            field: password_confirm,
            verifierFunc: val => /^[a-zA-Z0-9_]{8,15}$/.test(val)
        }
    ];

    // Aggiungi gli event listener per ogni campo
    keys.forEach(key => {
        key.field.addEventListener("input", () => validateField(key));
    });

    function validateField(key) {
        // Verifica se il campo corrente è valido
        if (key.verifierFunc(key.field.value)) {
            key.field.classList.add("is-valid");
            key.field.classList.remove("is-invalid");
        } else {
            key.field.classList.add("is-invalid");
            key.field.classList.remove("is-valid");
        }

        // Aggiorna lo stato del bottone in base alla validità di tutti i campi
        if (checkAllVerified() && checkPasswordMatch()) {
            createButton();
        } else {
            removeButton();
        }
    }

    function checkAllVerified() {
        return keys.every(key => key.verifierFunc(key.field.value));
    }

    function checkPasswordMatch() {
        if (password.value !== password_confirm.value) {
            password_confirm.classList.add("is-invalid");
            return false;
        }
        password_confirm.classList.remove("is-invalid");
        return true;
    }

    function createButton() {
        if (!document.querySelector("#register_submit")) {
            var button = document.createElement("input");
            button.id = "register_submit";
            button.type = "submit";
            button.value = "Registrati";
            button.classList.add("btn", "btn-primary");
            submitContainer.appendChild(button);
        }
    }

    function removeButton() {
        var button = document.querySelector("#register_submit");
        if (button) {
            submitContainer.removeChild(button);
        }
    }
});

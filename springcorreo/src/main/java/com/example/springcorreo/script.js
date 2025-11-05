const formulario = document.querySelector(".formulario");

formulario.addEventListener("submit", (e) => {
    const correo = document.querySelector(".correo");
    const password = document.querySelector(".password");
    const mostrarError = document.querySelector(".mostrarError");

    mostrarError.innerHTML = "";

    if (correo.value === "" || password.value === "") {
        e.preventDefault();
        mostrarError.innerHTML = "<p>Por favor, llena todos los campos.</p>";
        return;
    }
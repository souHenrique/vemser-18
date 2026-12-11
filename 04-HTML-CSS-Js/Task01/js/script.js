let tamanhoFonte = 100;

const aumentar = document.getElementById("aumentar-fonte");
const diminuir = document.getElementById("diminuir-fonte");

aumentar?.addEventListener("click", () => {

    if (tamanhoFonte < 200) {
        tamanhoFonte += 10;
        document.documentElement.style.fontSize =
            tamanhoFonte + "%";
    }

});

diminuir?.addEventListener("click", () => {

    if (tamanhoFonte > 100) {
        tamanhoFonte -= 10;
        document.documentElement.style.fontSize =
            tamanhoFonte + "%";
    }

});

const ano = document.getElementById("ano");

if (ano) {
    ano.textContent = new Date().getFullYear();
}

const formulario = document.getElementById("formulario");
const resultado = document.getElementById("resultado");

formulario?.addEventListener("submit", (event) => {

    event.preventDefault();

    if (resultado) {
        resultado.textContent =
            "Formulário validado com sucesso! Nenhum dado foi enviado.";
    }

    formulario.reset();

});

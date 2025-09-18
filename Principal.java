// Cálculo de IMC em JavaScript

// Solicita dados ao usuário
let peso = parseFloat(prompt("Digite seu peso em kg:"));
let altura = parseFloat(prompt("Digite sua altura em metros:"));

// Calcula o IMC
let imc = peso / (altura * altura);

// Mostra o valor do IMC
alert("Seu IMC é: " + imc.toFixed(2));

// Classificação
if (imc < 18.5) {
    alert("Classificação: Abaixo do peso");
} else if (imc < 24.9) {
    alert("Classificação: Peso normal");
} else if (imc < 29.9) {
    alert("Classificação: Sobrepeso");
} else if (imc < 39.9) {
    alert("Classificação: Obesidade");
} else {
    alert("Classificação: Obesidade grave");
}
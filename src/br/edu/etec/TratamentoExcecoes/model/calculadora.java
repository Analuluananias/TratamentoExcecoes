package br.edu.etec.TratamentoExcecoes.model;

public class calculadora {

    // Método para converter texto em número inteiro
    // Pode lançar NumberFormatException caso o texto não seja número
    public int converterParaInteiro(String valor) {
        return Integer.parseInt(valor);
    }

    // Método para dividir dois números
    // Pode lançar ArithmeticException se o divisor for zero
    public int dividir(int a, int b) {
        return a / b;
    }
}

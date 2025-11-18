package br.edu.etec.TratamentoExcecoes;

import br.edu.etec.TratamentoExcecoes.model.calculadora;
import java.util.Scanner;

public class teste {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Criação do objeto da classe Calculadora (POO simples)
        calculadora calc = new calculadora();

        try {
            // Entrada de dados
            System.out.print("Digite o primeiro numero: ");
            String v1 = entrada.nextLine();

            System.out.print("Digite o segundo numero: ");
            String v2 = entrada.nextLine();

            // Conversão usando métodos da classe Calculadora
            int n1 = calc.converterParaInteiro(v1);  // pode gerar NumberFormatException
            int n2 = calc.converterParaInteiro(v2);

            // Chamada da divisão
            int resultado = calc.dividir(n1, n2);    // pode gerar ArithmeticException

            System.out.println("Resultado da divisao: " + resultado);

        } catch (NumberFormatException e) {
            // Trata erro de conversão
            System.out.println("Erro: Digite apenas numeros inteiros.");

        } catch (ArithmeticException e) {
            // Trata divisão por zero
            System.out.println("Erro: Não eh possível dividir por zero.");

        } catch (Exception e) {
            // Trata erros inesperados
            System.out.println("Erro inesperado: " + e.getMessage());

        } finally {
            // Sempre executa no final
            System.out.println("Programa finalizado.");
            entrada.close();
        }
    }
}

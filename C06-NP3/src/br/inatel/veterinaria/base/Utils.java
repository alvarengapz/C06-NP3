package br.inatel.veterinaria.base;

public class Utils {

    public static void calcularIdade(int anoNascimento) {
        int idade = 2026 - anoNascimento;
        System.out.println("tem " + idade + " anos.");
    }
}

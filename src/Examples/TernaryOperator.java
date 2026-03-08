package Examples;

import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) throws Exception{
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o ano de seu nascimento: ");
        int ano = entrada.nextInt();
        int idade = 2026 - ano;

        System.out.println(
            (idade >= 18)
            ? "Maior de 18"
            : "Menor de 18"
        );
    }
}

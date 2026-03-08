package Examples;

import java.util.Scanner;

public class UserWelcome {
    public static void main(String[] args) throws Exception{
        String nome;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite seu nome:");

        entrada.nextLine();
        nome = entrada.nextLine();

        System.out.println("Seja bem vindo: " + nome);
    }
}

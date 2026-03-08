package Examples;

import java.util.Scanner;

public class InputSum {
    public static void main(String[] args) throws  Exception {
        int numeroUm;
        float numeroDois;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        numeroUm = entrada.nextInt();

        System.out.println("Digite um numero float: ");
        numeroDois = entrada.nextFloat();

        System.out.println("A soma das entradas são: " + (numeroUm + numeroDois));
    }
}

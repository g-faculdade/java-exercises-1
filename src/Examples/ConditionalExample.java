package Examples;

import java.util.Scanner;

public class ConditionalExample {
    public static void main(String[] args) throws Exception{
        int valor1 = 5;
        int valor2 = 10;

        Scanner entrada = new Scanner(System.in);

        // Condicionais

        if (valor2 != 10) {
            System.out.println("Valor2 é diferente");
        } else if (valor2 == 10) {
            System.out.println("Valor2 é igual");
        }else {
            System.out.println("Valor indefinido");
        }

        // Switch Case

        switch (valor1) {
            case 1:
                System.out.println("Valor1 = 1");
                break;
            case 2:
                System.out.println("Valor1 = 2");
                break;
            case 3:
                System.out.println("Valor1 = 3");
                break;
            case 4:
                System.out.println("Valor1 = 4");
                break;
            case 5:
                System.out.println("Valor1 = 5");
                break;
            default:
                System.out.println("Nenhum dos valores");
                break;
        }
    }
}

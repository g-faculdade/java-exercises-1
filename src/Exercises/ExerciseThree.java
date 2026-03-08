package Exercises;

import java.util.Scanner;

public class ExerciseThree {
    public static void main(String[] args) {
        int num1 = 0, num2 = 0, result = 1, potentiation = 0;
        String operation = "";

        Scanner input = new Scanner(System.in);

        System.out.println("""
                Operações do programa:
                
                [1] - Soma
                [2] - Divisão
                [3] - Subtração
                [4] - Multiplicação
                [5] - Potenciação
                
                Qual deseja realizar?
                """);

        int option = input.nextInt();

        if (option == 5) {
            System.out.println("Escolha um número: ");
            num1 = input.nextInt();
            System.out.println("Escolha a potência: ");
            potentiation = input.nextInt();

            for (int i = 0; i < potentiation; i++) {
                result *= num1;
            }
            operation = "Potenciação";
            System.out.println("Número: " + num1);
            System.out.println("Potência: " + potentiation);
        } else {
            System.out.println("Escolha o primeiro número: ");
            num1 = input.nextInt();
            System.out.println("Escolha o segundo número: ");
            num2 = input.nextInt();

            switch (option) {
                case 1:
                    result = num1 + num2;
                    operation = "Soma";
                    break;
                case 2:
                    result = num1 / num2;
                    operation = "Divisão";
                    break;
                case 3:
                    result = num1 - num2;
                    operation = "Subtração";
                    break;
                case 4:
                    result = num1 * num2;
                    operation = "Multiplicação";
                    break;
                default:
                    operation = "Opção inválida";
            }

            System.out.println("Número 1: " + num1);
            System.out.println("Número 2: " + num2);
        }

        System.out.println("Operação: " + operation);
        System.out.println("Resultado: " + result);

        input.close();
    }
}
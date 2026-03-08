package Exercises;

import java.util.Scanner;

public class ExerciseOne {
    public static void main(String[] args) {
        int vector[] = {1,2,3,4,5,6,7,8,9,10};

        Scanner input = new Scanner(System.in);

        System.out.println("""
                Exibir números:
                
                [0] = números pares
                [1] = números ímpares
                
                Quais numeros quer exibir?
                """);

        int option = input.nextInt();

        switch (option) {
            case 0:
                System.out.println("\nPares:");
                for (int v : vector) {
                    if (v % 2 == 0) System.out.print(v + " ");
                }
                break;

            case 1:
                System.out.println("\nÍmpares:");
                for (int v : vector) {
                    if (v % 2 != 0) System.out.print(v + " ");
                }
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }

        input.close();
    }
}
package Exercises;

import java.util.Scanner;

public class ExerciseTwo {
    public static void main(String[] args) throws Exception {
        double ipi, value1, value2;
        int code1, qtd1, code2, qtd2;

        Scanner input = new Scanner(System.in);

        System.out.println("Digite a porcentagem de IPI:");
        ipi = input.nextDouble();

        System.out.println("Digite o código do produto 1:");
        code1 = input.nextInt();

        System.out.println("Valor do produto 1:");
        value1 = input.nextDouble();

        System.out.println("Quantidade do produto 1:");
        qtd1 = input.nextInt();

        System.out.println("Digite o código do produto 2:");
        code2 = input.nextInt();

        System.out.println("Valor do produto 2:");
        value2 = input.nextDouble();

        System.out.println("Quantidade do produto 2:");
        qtd2 = input.nextInt();

        double subtotal1 = value1 * qtd1;
        double subtotal2 = value2 * qtd2;
        double total = (subtotal1 + subtotal2) * (1 + ipi / 100);

        System.out.println("\n----- Detalhamento da Compra -----\n");

        System.out.printf("""
               Produto 1:
               
               Código: %d
               Valor unitário: R$ %.2f
               Quantidade: %d
               Subtotal do produto 1: R$ %.2f
               
               """, code1, value1, qtd1, subtotal1);

        System.out.printf("""
                Produto 2:
                
                Código: %d
                Valor unitário: R$ %.2f
                Quantidade: %d
                Subtotal do produto 2: R$ %.2f
                
                """, code2, value2, qtd2, subtotal2);

        System.out.printf("""
                IPI: %.2f%%
                Total a pagar: R$ %.2f
                """, ipi, total);

        input.close();
    }
}

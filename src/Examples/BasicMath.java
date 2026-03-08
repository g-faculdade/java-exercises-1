package Examples;

public class BasicMath {
    public static void main(String[] args) throws Exception{
        int valor1 = 5;
        int valor2 = 10;

        System.out.println("\n----- Calculos Basicos -----");
        System.out.println("Soma = " + (valor1 + valor2));
        System.out.println("Subtração = " + (valor1 - valor2));
        System.out.println("Multiplicação = " + (valor1 * valor2));
        System.out.println("Divisão = " + (valor1 / valor2));
        System.out.println(("Resto da divisão = ") + (valor1 % 2));

        // Incremento Decremento
        System.out.println("\n----- Incrementando valor -----");
        System.out.println("Incremento valor1 = " + valor1++);
        System.out.println("Incremento valor2 = " + ++valor2);
        System.out.println("Valor Real de Valor1 = " + valor1);

        System.out.println("\n----- Decrementando valor -----");
        System.out.println("Decremento valor1 = " + --valor1);
        System.out.println("Decremento valor2 = " + valor2--);
        System.out.println("Valor Real de Valor2 = " + valor2);

        // Solução do porquê acontece essa diferença
        // Essa regra só é valida por que está dentro de um: System.out.println()
        /*
        Se o valor for feito dessa forma: valor++
        Ele não vai printar o valor incrementado,
        pois vai valer como: Exiba o valor primeiro
        depois incremente

        Se o valor for feito dessa forma: ++valor
        Ele vai printar o valor já incrementado
        Pois vai valer como: Exiba o valor
        incrementado
         */
    }
}

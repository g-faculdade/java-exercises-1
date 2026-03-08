package Examples;

public class LoopExamples {
    public static void main(String[] args) throws Exception {
        int valor1 = 5;
        int valor2 = 10;

        System.out.println("----- While -----");

        while (valor1 > 0) {
            System.out.println("Valor1 = " + valor1--);
        }

        System.out.println("----- Do While -----");

        do {
            System.out.println("Valor1 = " + valor1++);
        }while (valor1 <= 5);
    }
}

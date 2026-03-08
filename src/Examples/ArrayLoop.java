package Examples;

public class ArrayLoop {
    public static void main(String[] args) throws Exception{
        int vector[] = {5,8,6,4,2,6,87};

        System.out.println("----- For Comum -----");

        for (int i = 0; i < vector.length; i++) {
            System.out.println("Vetor posição: " + i + " valor = " + vector[i]);
        }

        System.out.println("----- For Each -----");

        for (int v : vector) {
            System.out.println("Vetor valor = " + v);
        }
    }
}

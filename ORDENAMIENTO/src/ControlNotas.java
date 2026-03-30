import java.util.Scanner;

public class ControlNotas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double[] notas = new double[5];

        System.out.println("--- REGISTRO DE NOTAS ---");

        for (int i = 0; i < 5; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = teclado.nextDouble();
        }

        double mayor = notas[0];
        double menor = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > mayor) mayor = notas[i];
            if (notas[i] < menor) menor = notas[i];
        }

        System.out.println("\nMayor: " + mayor);
        System.out.println("Menor: " + menor);

        // Selection Sort
        for (int i = 0; i < notas.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < notas.length; j++) {
                if (notas[j] < notas[min]) {
                    min = j;
                }
            }
            double temp = notas[i];
            notas[i] = notas[min];
            notas[min] = temp;
        }

        System.out.println("\n--- NOTAS ORDENADAS ---");
        for (double n : notas) {
            System.out.print(n + " ");
        }
    }
}

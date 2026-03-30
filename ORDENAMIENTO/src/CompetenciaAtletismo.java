import java.util.Scanner;

public class CompetenciaAtletismo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] puntajes = new int[6];
        int suma = 0;

        System.out.println("--- INGRESO DE PUNTAJES ---");

        for (int i = 0; i < 6; i++) {
            System.out.print("Puntaje " + (i + 1) + ": ");
            puntajes[i] = teclado.nextInt();
            suma += puntajes[i];
        }

        // Insertion Sort (mayor a menor)
        for (int i = 1; i < puntajes.length; i++) {
            int key = puntajes[i];
            int j = i - 1;

            while (j >= 0 && puntajes[j] < key) {
                puntajes[j + 1] = puntajes[j];
                j--;
            }
            puntajes[j + 1] = key;
        }

        System.out.println("\n--- RESULTADOS ---");
        for (int i = 0; i < puntajes.length; i++) {
            System.out.println((i + 1) + "° Lugar: " + puntajes[i]);
        }

        double promedio = (double) suma / 6;
        System.out.println("Promedio: " + promedio);

        // Búsqueda lineal
        System.out.print("\nIngrese puntaje a buscar: ");
        int buscar = teclado.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < puntajes.length; i++) {
            if (puntajes[i] == buscar) {
                System.out.println("Está en el lugar: " + (i + 1));
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ese puntaje");
        }
    }
}
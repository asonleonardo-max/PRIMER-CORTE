import java.util.Scanner;

public class practica {

    public static class Vehiculo {
    
        int chasis;
        String marca;
        double precio;

        public Vehiculo (int chasis, String marca, double precio){

            this.chasis = chasis;
            this.marca = marca;
            this.precio = precio;

        }

    }
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Vehiculo [] vehiculos = new Vehiculo[5];
        
        System.out.println("---REGISTRO DE VEHICULOS---");

        for (int i = 0; i < 5; i++) {

            System.out.println("Producto " + (i + 1) + ":");

            System.out.print("Ingrese Chasis: ");
            int chasis = teclado.nextInt();
            teclado.nextLine();

            System.out.print("Ingrese Marca: ");
            String marca = teclado.nextLine();

            System.out.print("Ingrese Precio: ");
            double precio = teclado.nextDouble();

            vehiculos[i] = new Vehiculo(chasis, marca, precio);
        }
        
        int n = vehiculos.length;

        for (int salto = n / 2; salto > 0; salto /= 2) {

            for (int i = salto; i < n; i++) {

                Vehiculo temp = vehiculos[i];
                int j = i;

                while (j >= salto && vehiculos[j - salto].chasis > temp.chasis) {
                    vehiculos[j] = vehiculos[j - salto];
                    j -= salto;
                }

                vehiculos[j] = temp;
            }
        }

        System.out.println("\n--- INVENTARIO ORDENADO POR CHASIS (Shell Sort) ---");

        for (Vehiculo p : vehiculos) {
            System.out.println("Chasis: " + p.chasis +
                    " | Marca: " + p.marca +
                    " | Precio: " + p.precio);
        }

        System.out.println("\n--- BÚSQUEDA DE CHASIS ---");
        System.out.print("Ingrese el chasis a buscar: ");
        int buscar = teclado.nextInt();

        int inicio = 0;
        int fin = vehiculos.length - 1;
        boolean encontrado = false;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            if (vehiculos[medio].chasis == buscar) {

                System.out.println(">> PRODUCTO ENCONTRADO: "
                        + vehiculos[medio].chasis
                        + " - Marca: " + vehiculos[medio].marca +
                         " - Precio: $" + vehiculos[medio].precio);

                encontrado = true;
                break;
            }

            if (vehiculos[medio].chasis < buscar) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        if (!encontrado) {
            System.out.println("Chasis no encontrado");
        }

        System.out.println("\n---MODELO MAS COSTOSO---");

        for (Vehiculo p : vehiculos) {
            System.out.println("Precio: " + p.precio +
                    " | Marca: " + p.marca);
        }


        teclado.close();   

    }
}

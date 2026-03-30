import java.util.Scanner;

public class TecnoStore {

    public static class Producto {

        int id;
        String nombre;
        double precio;
        int stock;

        public Producto(int id, String nombre, double precio, int stock) {
            this.id = id;
            this.nombre = nombre;
            this.precio = precio;
            this.stock = stock;
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Producto[] productos = new Producto[5];

        System.out.println("--- REGISTRO DE PRODUCTOS ---");

        for (int i = 0; i < 5; i++) {

            System.out.println("Producto " + (i + 1) + ":");

            System.out.print("Ingrese ID: ");
            int id = teclado.nextInt();
            teclado.nextLine();

            System.out.print("Ingrese Nombre: ");
            String nombre = teclado.nextLine();

            System.out.print("Ingrese Precio: ");
            double precio = teclado.nextDouble();

            System.out.print("Ingrese Stock: ");
            int stock = teclado.nextInt();
            teclado.nextLine();

            productos[i] = new Producto(id, nombre, precio, stock);
        }

        // SHELL SORT
        int n = productos.length;

        for (int salto = n / 2; salto > 0; salto /= 2) {

            for (int i = salto; i < n; i++) {

                Producto temp = productos[i];
                int j = i;

                while (j >= salto && productos[j - salto].id > temp.id) {
                    productos[j] = productos[j - salto];
                    j -= salto;
                }

                productos[j] = temp;
            }
        }

        System.out.println("\n--- INVENTARIO ORDENADO POR ID (Shell Sort) ---");

        for (Producto p : productos) {
            System.out.println("ID: " + p.id +
                    " | Nombre: " + p.nombre +
                    " | Precio: " + p.precio +
                    " | Stock: " + p.stock);
        }

        // BUSQUEDA BINARIA
        System.out.println("\n--- BÚSQUEDA DE PRODUCTO ---");
        System.out.print("Ingrese el ID a buscar: ");
        int buscar = teclado.nextInt();

        int inicio = 0;
        int fin = productos.length - 1;
        boolean encontrado = false;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            if (productos[medio].id == buscar) {

                System.out.println(">> PRODUCTO ENCONTRADO: "
                        + productos[medio].nombre
                        + " - Precio: $" + productos[medio].precio
                        + " - Stock: " + productos[medio].stock);

                encontrado = true;
                break;
            }

            if (productos[medio].id < buscar) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        if (!encontrado) {
            System.out.println("Producto no encontrado");
        }

        teclado.close();
    }
}

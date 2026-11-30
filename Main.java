import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // La misma estructura se conserva durante toda la sesión del menú.
        MinHeap monticulo = new MinHeap();
        try (Scanner entrada = new Scanner(System.in)) {
            menu(monticulo, entrada);
        } catch (NoSuchElementException finDeEntrada) {
            System.out.println("\n¡Hasta luego!");
        }
    }

    private static void menu(MinHeap monticulo, Scanner entrada) {
        int opcion;
        do {
            System.out.println("\nMontículo mínimo");
            System.out.println("1. Insertar un número");
            System.out.println("2. Eliminar y ver el mínimo");
            System.out.println("3. Consultar el mínimo (peek)");
            System.out.println("4. Crear un montículo desde un arreglo (heapify)");
            System.out.println("5. Ver el montículo");
            System.out.println("0. Salir");
            opcion = leerEntero(entrada, "Elegí una opción: ");
            switch (opcion) {
                case 1:
                    monticulo.insertar(leerEntero(entrada, "Número entero: "));
                    System.out.println("Listo, se insertó el número.");
                    break;
                case 2:
                    if (monticulo.getMonticulo().isEmpty()) {
                        System.out.println("El montículo está vacío.");
                    } else {
                        System.out.println("Mínimo eliminado: " + monticulo.eliminarMin());
                    }
                    break;
                case 3:
                    if (monticulo.getMonticulo().isEmpty()) {
                        System.out.println("El montículo está vacío.");
                    } else {
                        System.out.println("Mínimo: " + monticulo.peek());
                    }
                    break;
                case 4:
                    cargarArreglo(monticulo, entrada);
                    break;
                case 5:
                    System.out.println("Montículo por índices: " + monticulo.getMonticulo());
                    System.out.println("La primera posición es la cima; el arreglo no está necesariamente ordenado.");
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Esa opción no está en el menú. Probá con una de la lista.");
            }
        } while (opcion != 0);
    }

    private static void cargarArreglo(MinHeap monticulo, Scanner entrada) {
        System.out.println("Esta operación reemplaza el contenido anterior.");
        int cantidad;
        do {
            cantidad = leerEntero(entrada, "Cantidad de números (0 para dejarlo vacío): ");
            if (cantidad < 0) {
                System.out.println("La cantidad no puede ser negativa.");
            }
        } while (cantidad < 0);
        int[] valores = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            valores[i] = leerEntero(entrada, "Número " + (i + 1) + ": ");
        }
        monticulo.heapify(valores);
        System.out.println("Montículo creado: " + monticulo.getMonticulo());
    }

    private static int leerEntero(Scanner entrada, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException error) {
                System.out.println("Escribí un número entero válido, por ejemplo 10.");
            }
        }
    }
}

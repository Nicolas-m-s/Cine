import java.util.Scanner;

public class Cine {
    private static final int FILAS = 5;
    private static final int ASIENTOS_POR_FILA = 5;
    private static boolean[][] asientos = new boolean[FILAS][ASIENTOS_POR_FILA];

    public static void mostrarAsientos() {
        System.out.println("Estado de los asientos (X = ocupado):");
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < ASIENTOS_POR_FILA; j++) {
                System.out.print(asientos[i][j] ? "[X]" : "[ ]");
            }
            System.out.println();
        }
    }

    public static void reservarAsiento(int fila, int asiento) {
        if (fila < 1 || fila > FILAS || asiento < 1 || asiento > ASIENTOS_POR_FILA) {
            System.out.println("Asiento inválido.");
        } else if (asientos[fila - 1][asiento - 1]) {
            System.out.println("Asiento ya ocupado.");
        } else {
            asientos[fila - 1][asiento - 1] = true;
            System.out.println("Asiento reservado: Fila " + fila + ", Asiento " + asiento);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n1. Ver asientos | 2. Reservar | 3. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    mostrarAsientos();
                    break;
                case 2:
                    System.out.print("Fila (1-" + FILAS + "): ");
                    int fila = scanner.nextInt();
                    System.out.print("Asiento (1-" + ASIENTOS_POR_FILA + "): ");
                    int asiento = scanner.nextInt();
                    reservarAsiento(fila, asiento);
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 3);

        scanner.close();
    }
}


import java.util.Scanner;

public class Opciones {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        int opcion;

        System.out.println("\n--------- MENU DE OPCIONES ---------\n");
        System.out.println("1. Nuevo pedido");
        System.out.println("2. Aplicar Descuento");
        System.out.println("3. Cerrar Caja\n");

        System.out.print("\nElija la opcion: ");
        opcion = leer.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Nuevo pedido");
                break;
            case 2:
                System.out.println("Aplicar descuento");
                break;
            case 3:
                System.out.println("Cerrar caja");
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }
}

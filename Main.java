import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Punto 11 (Siniestros)");
        System.out.println("2. Punto 12 (Matriz pares/impares)");
        System.out.print("Seleccione: ");
        int op = sc.nextInt();

        switch (op) {
            case 1:
                Main11.ejecutar();
                break;
            case 2:
                Main12.ejecutar();
                break;
            default:
                System.out.println("Opción inválida");
        }

        sc.close();
    }
}
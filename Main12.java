import java.util.Scanner;

public class Main12 {

    public static void ejecutar() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Tamaño matriz: ");
        int n = sc.nextInt();

        Datos12 d = new Datos12(n);
        Metodos12 m = new Metodos12();

        m.llenar(d);
        m.separar(d);
    }
}
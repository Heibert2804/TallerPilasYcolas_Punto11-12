import java.util.*;

public class Metodos12 {

    Scanner sc = new Scanner(System.in);

    public void llenar(Datos12 d) {
        for (int i = 0; i < d.getN(); i++) {
            for (int j = 0; j < d.getN(); j++) {
                System.out.print("[" + i + "][" + j + "]: ");
                d.setDato(i, j, sc.nextInt());
            }
        }
    }

    public void separar(Datos12 d) {

        Queue<Integer> pares = new LinkedList<>();
        Queue<Integer> impares = new LinkedList<>();

        int[][] m = d.getMatriz();

        for (int i = 0; i < d.getN(); i++) {
            for (int j = 0; j < d.getN(); j++) {

                if ((i + j) % 2 == 0) {
                    pares.add(m[i][j]);
                } else {
                    impares.add(m[i][j]);
                }
            }
        }

        System.out.println("Cola posiciones pares: " + pares);
        System.out.println("Cola posiciones impares: " + impares);
    }
}
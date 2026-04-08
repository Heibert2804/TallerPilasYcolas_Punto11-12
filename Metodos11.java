import java.util.*;

public class Metodos11 {

    Scanner sc = new Scanner(System.in);

    public void llenar(Datos11 d) {
        boolean seguir = true;

        while (seguir) {
            System.out.print("Ingrese siniestro: ");
            d.getPila().push(sc.next());

            System.out.print("¿Seguir? 1=Sí 0=No: ");
            if (sc.nextInt() == 0) seguir = false;
        }
    }

    public void procesar(Datos11 d) {

        Stack<String> pila = d.getPila();
        Stack<String> aux = new Stack<>();
        Queue<String> cola = new LinkedList<>();

        HashMap<String, Integer> conteo = new HashMap<>();

        while (!pila.isEmpty()) {
            String s = pila.pop();

            cola.add(s);
            conteo.put(s, conteo.getOrDefault(s, 0) + 1);

            aux.push(s);
        }

        while (!aux.isEmpty()) {
            pila.push(aux.pop());
        }

        String mayor = "";
        int max = 0;

        for (String key : conteo.keySet()) {
            if (conteo.get(key) > max) {
                max = conteo.get(key);
                mayor = key;
            }
        }

        System.out.println("Cola: " + cola);
        System.out.println("Siniestro más frecuente: " + mayor + " (" + max + ")");
    }
}
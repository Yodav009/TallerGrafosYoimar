package algoritmos;

import java.util.*;

public class RedComputadoras {

    private List<List<Integer>> red;

    public RedComputadoras(int n) {
        red = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            red.add(new ArrayList<>());
        }
    }

    public void agregarConexion(int a, int b) {
        red.get(a).add(b);
        red.get(b).add(a);
    }

    public boolean puedenComunicarse(int origen, int destino) {
        boolean[] visitado = new boolean[red.size()];
        Queue<Integer> cola = new LinkedList<>();

        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            if (actual == destino) return true;

            for (int vecino : red.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        return false;
    }

    public void caminoMasCorto(int origen, int destino) {
        boolean[] visitado = new boolean[red.size()];
        int[] padre = new int[red.size()];
        Arrays.fill(padre, -1);

        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            for (int vecino : red.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    padre[vecino] = actual;
                    cola.add(vecino);
                }
            }
        }

        List<Integer> camino = new ArrayList<>();
        for (int v = destino; v != -1; v = padre[v]) {
            camino.add(v);
        }

        Collections.reverse(camino);
        System.out.println("Camino más corto: " + camino);
    }

    public static void ejecutar() {
        RedComputadoras red = new RedComputadoras(6);

        red.agregarConexion(0,1);
        red.agregarConexion(1,2);
        red.agregarConexion(2,3);
        red.agregarConexion(3,4);
        red.agregarConexion(4,5);

        System.out.println("¿0 se comunica con 5? " + red.puedenComunicarse(0,5));

        red.caminoMasCorto(0,5);
    }
}
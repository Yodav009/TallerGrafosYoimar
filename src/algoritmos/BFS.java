package algoritmos;

import java.util.*;

public class BFS {

    public static void ejecutar() {
        int V = 6;
        List<List<Integer>> grafo = new ArrayList<>();

        for (int i = 0; i < V; i++) grafo.add(new ArrayList<>());

        grafo.get(0).add(1);
        grafo.get(0).add(2);
        grafo.get(1).add(3);
        grafo.get(2).add(3);
        grafo.get(3).add(4);
        grafo.get(4).add(5);

        int origen = 0, destino = 5;

        Queue<Integer> cola = new LinkedList<>();
        int[] padre = new int[V];
        Arrays.fill(padre, -1);

        cola.add(origen);

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            for (int vecino : grafo.get(actual)) {
                if (padre[vecino] == -1) {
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

        System.out.println("Camino más corto:");
        System.out.println(camino);
    }
}
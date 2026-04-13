package algoritmos;

import modelos.Grafo;
import java.util.*;

public class Prim {

    public static void ejecutar(Grafo grafo, int inicio) {
        int V = grafo.getVertices();
        boolean[] visitado = new boolean[V];

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{inicio, 0});

        int costoTotal = 0;

        System.out.println("Aristas seleccionadas:");

        while (!pq.isEmpty()) {
            int[] actual = pq.poll();
            int nodo = actual[0];
            int peso = actual[1];

            if (visitado[nodo]) continue;

            visitado[nodo] = true;
            costoTotal += peso;

            System.out.println("Nodo: " + nodo + " Peso: " + peso);

            for (int[] vecino : grafo.getLista().get(nodo)) {
                if (!visitado[vecino[0]]) {
                    pq.add(vecino);
                }
            }
        }

        System.out.println("Costo total MST (Prim): " + costoTotal);
    }
}
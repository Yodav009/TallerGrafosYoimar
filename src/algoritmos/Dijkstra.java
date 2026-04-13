package algoritmos;

import java.util.*;

public class Dijkstra {

    static class Nodo {
        int vertice, distancia;

        Nodo(int v, int d) {
            this.vertice = v;
            this.distancia = d;
        }
    }

    public static void ejecutar() {

        int V = 5;

        List<List<Nodo>> grafo = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            grafo.add(new ArrayList<>());
        }

        // Grafo dirigido del taller
        grafo.get(0).add(new Nodo(1, 10));
        grafo.get(0).add(new Nodo(4, 3));
        grafo.get(1).add(new Nodo(2, 2));
        grafo.get(1).add(new Nodo(4, 4));
        grafo.get(2).add(new Nodo(3, 9));
        grafo.get(3).add(new Nodo(2, 7));
        grafo.get(4).add(new Nodo(1, 1));
        grafo.get(4).add(new Nodo(2, 8));
        grafo.get(4).add(new Nodo(3, 2));

        int origen = 0;

        int[] dist = new int[V];
        int[] padre = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(padre, -1);

        dist[origen] = 0;

        PriorityQueue<Nodo> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.distancia));
        pq.add(new Nodo(origen, 0));

        while (!pq.isEmpty()) {
            Nodo actual = pq.poll();

            for (Nodo vecino : grafo.get(actual.vertice)) {
                int nuevaDist = dist[actual.vertice] + vecino.distancia;

                if (nuevaDist < dist[vecino.vertice]) {
                    dist[vecino.vertice] = nuevaDist;
                    padre[vecino.vertice] = actual.vertice;
                    pq.add(new Nodo(vecino.vertice, nuevaDist));
                }
            }
        }

        System.out.println("Distancias desde el nodo 0:");

        for (int i = 0; i < V; i++) {
            System.out.print("0 -> " + i + " = " + dist[i] + " | Camino: ");
            imprimirCamino(i, padre);
            System.out.println();
        }
    }

    private static void imprimirCamino(int v, int[] padre) {
        if (v == -1) return;
        imprimirCamino(padre[v], padre);
        System.out.print(v + " ");
    }
}
package algoritmos;

import java.util.*;

public class Kruskal {

    static class Arista {
        int u, v, peso;

        Arista(int u, int v, int peso) {
            this.u = u;
            this.v = v;
            this.peso = peso;
        }
    }

    static int[] parent;

    public static int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    public static void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    public static void ejecutar() {
        List<Arista> aristas = new ArrayList<>();

        // Grafo dado
        aristas.add(new Arista(0,1,6));
        aristas.add(new Arista(0,2,1));
        aristas.add(new Arista(0,3,5));
        aristas.add(new Arista(1,2,2));
        aristas.add(new Arista(1,4,5));
        aristas.add(new Arista(2,3,2));
        aristas.add(new Arista(2,4,6));
        aristas.add(new Arista(3,5,4));
        aristas.add(new Arista(4,5,3));

        aristas.sort(Comparator.comparingInt(a -> a.peso));

        parent = new int[6];
        for (int i = 0; i < 6; i++) parent[i] = i;

        int costo = 0;
        int descartadas = 0;

        System.out.println("Aristas seleccionadas:");

        for (Arista a : aristas) {
            if (find(a.u) != find(a.v)) {
                union(a.u, a.v);
                costo += a.peso;
                System.out.println(a.u + " - " + a.v + " (" + a.peso + ")");
            } else {
                descartadas++;
            }
        }

        System.out.println("Costo MST (Kruskal): " + costo);
        System.out.println("Aristas descartadas: " + descartadas);
    }
}
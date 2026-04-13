package main;

import modelos.Grafo;
import algoritmos.*;

public class Main {
    public static void main(String[] args) {

        Grafo g = new Grafo(6);

        g.agregarArista(0,1,6);
        g.agregarArista(0,2,1);
        g.agregarArista(0,3,5);
        g.agregarArista(1,2,2);
        g.agregarArista(1,4,5);
        g.agregarArista(2,3,2);
        g.agregarArista(2,4,6);
        g.agregarArista(3,5,4);
        g.agregarArista(4,5,3);

        System.out.println("=== PRIM ===");
        Prim.ejecutar(g, 0);

        System.out.println("\n=== KRUSKAL ===");
        Kruskal.ejecutar();

        System.out.println("\n=== BFS ===");
        BFS.ejecutar();

        System.out.println("\n=== DIJKSTRA ===");
        Dijkstra.ejecutar();

        System.out.println("\n=== FLOYD-WARSHALL ===");
        FloydWarshall.ejecutar();

        System.out.println("\n=== WARSHALL ===");
        Warshall.ejecutar();

        System.out.println("\n=== RED DE COMPUTADORAS ===");
        RedComputadoras.ejecutar();
    }
}
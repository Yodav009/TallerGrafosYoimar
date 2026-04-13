package modelos;

import java.util.*;

public class Grafo {
    private int vertices;
    private List<List<int[]>> listaAdyacencia;

    public Grafo(int v) {
        this.vertices = v;
        listaAdyacencia = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            listaAdyacencia.add(new ArrayList<>());
        }
    }

    public void agregarArista(int origen, int destino, int peso) {
        listaAdyacencia.get(origen).add(new int[]{destino, peso});
        listaAdyacencia.get(destino).add(new int[]{origen, peso}); // no dirigido
    }

    public List<List<int[]>> getLista() {
        return listaAdyacencia;
    }

    public int getVertices() {
        return vertices;
    }
}
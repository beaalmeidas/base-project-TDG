package org.graph_theory_proj_unit1;

public class Main {
    public static void main(String[] args) {
        Grafo grafo = new Grafo();
        grafo.adicionarVertices("1", "2", "3", "4", "5", "6");
        grafo.adicionarAresta("1", "3");
        grafo.adicionarAresta("1", "4");
        grafo.adicionarAresta("2", "5");
        grafo.adicionarAresta("3", "5");
        grafo.adicionarAresta("4", "4");

        System.out.println(grafo.exibeMatrizAdjacencia());
        System.out.println(grafo.exibeMatrizIncidencia());

        System.out.println(grafo);
    }
}
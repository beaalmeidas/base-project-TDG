package org.graph_theory_proj_unit1;

public class Main {
    public static void main(String[] args) {
        Grafo grafo = new Grafo();
        grafo.adicionaVertices("1", "2", "3", "4", "5", "6");
        grafo.addAresta("1", "3");
        grafo.addAresta("1", "4");
        grafo.addAresta("2", "5");
        grafo.addAresta("3", "5");
        grafo.addAresta("4", "4");

        System.out.println(grafo.exibeMatrizAdjacencia());
        System.out.println(grafo.exibeMatrizIncidencia());

        System.out.println(grafo);
    }
}
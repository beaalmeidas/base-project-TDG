package org.graph_theory_proj_unit1;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class Grafo {
    private final List<Aresta> arestas;
    private final List<Vertice> vertices;
    private boolean eDirigido;
    private int ordem;
    private int tamanho;
    //private final boolean ePonderado;

    public Grafo() {
        this(false);
    }

    public Grafo(boolean eDirigido) {
        this.eDirigido = eDirigido;
        arestas = new ArrayList<>();
        vertices = new ArrayList<>();
    }


    public void adicionarVertices(String... nomes) {
        for (String nome : nomes) {
            vertices.add(new Vertice(nome));
            ordem++;
        }
    }


    public void adicionarAresta(String nomeVertice1, String nomeVertice2) {
        arestas.add(criaAresta("", nomeVertice1, nomeVertice2));
    }


    public void adicionarAresta(String nomeAresta, String nomeVertice1, String nomeVertice2) {
        arestas.add(criaAresta(nomeAresta, nomeVertice1, nomeVertice2));
    }


    private Aresta criaAresta(String nomeAresta, String nomeVertice1, String nomeVertice2) {
        Vertice v1 = encontraVertice(nomeVertice1).orElseThrow(
                () -> new IllegalArgumentException("Vertice " + nomeVertice1 + " não encontrado."));
        Vertice v2 = encontraVertice(nomeVertice2).orElseThrow(
                () -> new IllegalArgumentException("Vertice " + nomeVertice2 + " não encontrado."));
        if (!eDirigido) {
            infereSeGrafoEDirecionado(v1, v2);
        }
        aumentaGrauDosVertices(v1, v2);
        resolveAdjacencias(v1, v2);
        tamanho++;
        return nomeAresta.isEmpty() ? new Aresta(v1, v2) : new Aresta(nomeAresta, v1, v2);
    }


    private void resolveAdjacencias(Vertice v1, Vertice v2) {
        v1.adicionaAdjacencia(v2);
        v2.adicionaAdjacente(v1);
        if (!eDirigido) {
            v1.adicionaAdjacente(v2);
            v2.adicionaAdjacencia(v1);
        }
    }


    private void aumentaGrauDosVertices(Vertice v1, Vertice v2) {
        if (eDirigido) {
            v1.aumentaOutDegree();
            v2.aumentaInDegree();
        } else {
            v1.aumentaGrau();
            v2.aumentaGrau();
        }
    }


    private void infereSeGrafoEDirecionado(Vertice v1, Vertice v2) {
        if (eSelfLoop(v1, v2)) {
            reprocessamentoParaDigrafo();
        } else {
            for (Aresta aresta : arestas) {
                if (eViaMaoDupla(v1, v2, aresta) || eArestaDuplicada(v2, v1, aresta)) {
                    reprocessamentoParaDigrafo();
                    break;
                }
            }
        }
    }


    private static boolean eArestaDuplicada(Vertice v1, Vertice v2, Aresta aresta) {
        return aresta.getVerticeOrigem().equals(v1) && aresta.getVerticeDestino().equals(v2);
    }


    private static boolean eViaMaoDupla(Vertice v1, Vertice v2, Aresta aresta) {
        return aresta.getVerticeOrigem().equals(v2) && aresta.getVerticeDestino().equals(v1);
    }


    private static boolean eSelfLoop(Vertice v1, Vertice v2) {
        return v1.getNome().equals(v2.getNome());
    }


    public Optional<Vertice> encontraVertice(String nome) {
        for (Vertice vertice : vertices) {
            if (vertice.getNome().equalsIgnoreCase(nome)) {
                return Optional.of(vertice);
            }
        }
        return Optional.empty();
    }


    private void reprocessamentoParaDigrafo() {
        eDirigido = true;
        System.out.println("Reprocessamento para digrafo necessário. O grafo agora é direcionado.");

        vertices.forEach(vertice -> {
            vertice.resetaGraus();
            vertice.resetaAdjacenciasEAdjacentes();
        });

        arestas.forEach(aresta -> {
            Vertice origem = aresta.getVerticeOrigem();
            Vertice destino = aresta.getVerticeDestino();
            aumentaGrauDosVertices(origem, destino);
            resolveAdjacencias(origem, destino);
        });
    }


    public String exibeGrausDosVertices() {
        StringBuilder graus = new StringBuilder();
        for (Vertice vertice : vertices) {
            graus.append(vertice.exibeGraus());
        }
        return graus.toString();
    }


    public String exibeAdjacencias() {
        StringBuilder adjacencias = new StringBuilder();
        for (Vertice vertice : vertices) {
            adjacencias
                    .append("\n")
                    .append(vertice.getNome())
                    .append(": ")
                    .append(vertice.getAdjacencias());
        }
        return adjacencias.toString();
    }


    public String exibeAdjacentes() {
        StringBuilder adjacencias = new StringBuilder();
        for (Vertice vertice : vertices) {
            adjacencias
                    .append("\n")
                    .append(vertice.getNome())
                    .append(": ")
                    .append(vertice.getAdjacentes());
        }
        return adjacencias.toString();
    }


    public String exibeMatrizAdjacencia() {
        int n = vertices.size();
        int[][] matriz = new int[n][n];

        for (Aresta a : arestas) {
            int i = vertices.indexOf(a.getVerticeOrigem());
            int j = vertices.indexOf(a.getVerticeDestino());

            matriz[i][j] = 1;

            if (!eDirigido){
                matriz[j][i] = 1;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Matriz de Adjacência ---\n");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sb.append(matriz[i][j]).append(" ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }


    public String exibeMatrizIncidencia() {
        int n = vertices.size();
        int m = arestas.size();

        int[][] matriz = new int[n][n];

        for (int j = 0; j < m; j++) {
            Aresta a = arestas.get(j);

            int iOrigem = vertices.indexOf(a.getVerticeOrigem());
            int iDestino = vertices.indexOf(a.getVerticeDestino());

            matriz[iOrigem][j] = 1;
            matriz[iDestino][j] = 1;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Matriz de Incidência ---\n");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sb.append(matriz[i][j]).append(" ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }


//    public boolean checarExistenciaCaminhoSimples(String origem, String destino) {
//        Vertice verticeDeOrigem = encontraVertice(origem)
//            .orElseThrow(() -> new IllegalArgumentException("Vértice não encontrado"));
//
//        Vertice verticeDeDestino = encontraVertice(destino)
//            .orElseThrow(() -> new IllegalArgumentException("Vértice não encontrado"));
//
//        List<Vertice> verticesVisitados = new ArrayList<>();
//
//        if (verticeDeOrigem.equals(verticeDeDestino)) {
//            return true;
//        }
//
//        for (Vertice vizinho : origem.getAdjacencias()) {
//            if (!visitados.contains(vizinho)) {
//                if ()
//            }
//        }
//    }


    public int calcularComprimentoCaminho(String origem, String destino) {
        Vertice verticeDeOrigem = encontraVertice(origem)
                .orElseThrow(() -> new IllegalArgumentException("Vértice não encontrado"));

        Vertice verticeDeDestino = encontraVertice(destino)
                .orElseThrow(() -> new IllegalArgumentException("Vértice não encontrado"));


    }


    @Override
    public String toString() {
        return """
            \n
            Direcionado ou não: %s,
            \n
            Ordem = %d,
            \n
            Tamanho = %d,
            \n
            Vértices = %s,
            \n
            Arestas = %s,
            \n
            Graus = %s,
            \n
            Adjacências = %s,
            \n
            Adjacentes = %s
            \n
            """.formatted(
            eDirigido ? "sim" : "não",
            ordem,
            tamanho,
            vertices,
            arestas,
            exibeGrausDosVertices(),
            exibeAdjacencias(),
            exibeAdjacentes());
    }
}

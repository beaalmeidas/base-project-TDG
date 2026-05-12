package org.graph_theory_proj_unit1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class Aresta {
    private String nome;
    private Vertice verticeOrigem;
    private Vertice verticeDestino;
    private Integer peso;

    public Aresta(Vertice v1, Vertice v2) {
        //this.nome = nome;
        this.verticeOrigem = v1;
        this.verticeDestino = v2;
        //this.peso = peso;
    }

    @Override
    public String toString() {
        String nomeAresta = nome != null ? nome : "";
        return "\n" + nomeAresta + "{" + verticeOrigem.getNome() + "," + verticeDestino.getNome() + "}";
    }
}
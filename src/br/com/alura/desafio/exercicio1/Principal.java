package br.com.alura.desafio.exercicio1;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Produto> produtos = new ArrayList<>();
        Produto celular = new Produto("Celular", 3000.0, 1);
        Produto mouse = new Produto("Mouse", 325.5, 1);
        Produto papel = new Produto("Papel Higienico", 5.5, 8);

        produtos.add(celular);
        produtos.add(mouse);
        produtos.add(papel);

        System.out.printf("Tamanho da lista: %d%n", produtos.size());
        System.out.printf("Produto 2: %s%n", produtos.get(1).getNome());
        System.out.println(produtos);

        ProdutoPerecivel macarrao = new ProdutoPerecivel("Macarrao", 5.75, 3, "14 de Abril de 2026");
        System.out.println(macarrao);
    }
}

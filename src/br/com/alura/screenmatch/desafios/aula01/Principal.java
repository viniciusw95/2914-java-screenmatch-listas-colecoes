package br.com.alura.screenmatch.desafios.aula01;

import java.util.ArrayList;

public class Principal {
    static void main() {
        var pessoas = new ArrayList<Pessoa>();
        pessoas.add(Pessoa.porRenda("Pedro", 2000.60));
        pessoas.add(Pessoa.porIdade("Ana", 18));
        pessoas.add(Pessoa.porGostoMusical("Maria", "Rock"));
        System.out.println("Tamanho: " + pessoas.size());
        System.out.println(pessoas.get(0));
        System.out.println(pessoas);
    }
}

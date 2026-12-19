package br.com.alura.screenmatch.desafios.aula01;

import java.util.Objects;

public class Pessoa {
    private final String nome;
    private final Integer idade;
    private final Double renda;
    private final String gostoMusical;

    private Pessoa(Builder builder) {
        this.nome = builder.nome;
        this.idade = builder.idade;
        this.renda = builder.renda;
        this.gostoMusical = builder.gostoMusical;
    }
    public static Pessoa porIdade(String nome, int idade) {
        Pessoa pessoa = new Pessoa.Builder()
                .setNome(nome)
                .setIdade(idade)
                .build();
        return pessoa;
    }
    public static Pessoa porRenda(String nome, Double renda) {
        Pessoa pessoa = new Pessoa.Builder()
                .setNome(nome)
                .setRenda(renda)
                .build();
        return pessoa;
    }
    public static Pessoa porGostoMusical(String nome, String gostoMusical) {
        Pessoa pessoa = new Pessoa.Builder()
                .setNome(nome)
                .setGostoMusical(gostoMusical)
                .build();
        return pessoa;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{Nome: " + nome);
        if (this.idade != null) {
            sb.append(", Idade: " + idade);
        }
        if (this.renda != null) {
            sb.append(", Renda: " + renda);
        }
        if (this.gostoMusical != null) {
            sb.append(", Gosto musical: " + gostoMusical);
        }
        sb.append("}");
        return sb.toString();
    }
    public static class Builder {
        private String gostoMusical;
        private String nome;
        private Integer idade;
        private Double renda;

        public Builder setNome(String nome) {
            this.nome = nome;
            return this;
        }

        public Builder setIdade(Integer idade) {
            this.idade = idade;
            return this;
        }

        public Builder setRenda(Double renda) {
            this.renda = renda;
            return this;
        }

        public Builder setGostoMusical(String gostoMusical) {
            this.gostoMusical = gostoMusical;
            return this;
        }
        public Pessoa build() {
            Objects.requireNonNull(nome);
            return new Pessoa(this);
        }
    }
}

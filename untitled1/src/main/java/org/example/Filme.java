package org.example;

public class Filme {

    private int id;
    private String nome;
    private String genero;
    private int ano;
    private int classificacao;
    private boolean disponivel;

    public Filme(int id, String nome, String genero, int ano, int classificacao) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalido.");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome invalido.");
        }

        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("Genero invalido.");
        }

        if (ano < 1888 || ano > 2100) {
            throw new IllegalArgumentException("Ano invalido.");
        }

        if (classificacao < 0 || classificacao > 18) {
            throw new IllegalArgumentException("Classificacao invalida.");
        }

        this.id = id;
        this.nome = nome.trim();
        this.genero = genero.trim();
        this.ano = ano;
        this.classificacao = classificacao;
        this.disponivel = true;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getGenero() {
        return genero;
    }

    public int getAno() {
        return ano;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void alugar() {
        disponivel = false;
    }

    public void devolver() {
        disponivel = true;
    }

    public void exibirInformacoes() {

        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Genero: " + genero);
        System.out.println("Ano: " + ano);
        System.out.println("Classificacao: " + classificacao + " anos");
        System.out.println("Status: " + (disponivel ? "Disponivel" : "Alugado"));

    }
}


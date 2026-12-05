package org.example;

import java.util.ArrayList;

public class Locadora {

    private ArrayList<Filme> filmes;
    private ArrayList<Aluguel> alugueis;
    private int proximoIdAluguel;

    public Locadora() {
        filmes = new ArrayList<>();
        alugueis = new ArrayList<>();
        proximoIdAluguel = 1;
    }

    public void adicionarFilme(Filme filme) {

        if (filme == null) {
            System.out.println("Filme invalido.");
            return;
        }

        for (Filme f : filmes) {
            if (f.getId() == filme.getId()) {
                System.out.println("Ja existe um filme com esse ID.");
                return;
            }
        }

        filmes.add(filme);
        System.out.println("Filme cadastrado com sucesso.");
    }

    public void removerFilme(int id) {

        for (int i = 0; i < filmes.size(); i++) {
            Filme filme = filmes.get(i);

            if (filme.getId() == id) {

                if (!filme.isDisponivel()) {
                    System.out.println("Nao e possivel remover um filme alugado.");
                    return;
                }

                filmes.remove(i);
                System.out.println("Filme removido com sucesso.");
                return;
            }
        }

        System.out.println("Filme nao encontrado.");
    }

    public void listarFilmes() {

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }

        for (Filme filme : filmes) {
            filme.exibirInformacoes();
        }
    }

    public void pesquisarFilme(String nome) {

        boolean encontrado = false;

        for (Filme filme : filmes) {
            if (filme.getNome().toLowerCase().contains(nome.toLowerCase())) {
                filme.exibirInformacoes();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum filme encontrado.");
        }
    }

    public void ordenarPorNome() {

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }

        QuickSort.ordenarPorNome(filmes, 0, filmes.size() - 1);
        listarFilmes();
    }

    public void ordenarPorAno() {

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }

        QuickSort.ordenarPorAno(filmes, 0, filmes.size() - 1);
        listarFilmes();
    }

    public void listarPorGenero(String genero) {

        boolean encontrado = false;

        for (Filme filme : filmes) {
            if (filme.getGenero().equalsIgnoreCase(genero.trim())) {
                filme.exibirInformacoes();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum filme encontrado nesse genero.");
        }
    }

    public void listarGeneros() {

        ArrayList<String> generos = new ArrayList<>();

        for (Filme filme : filmes) {

            boolean existe = false;

            for (String genero : generos) {
                if (genero.equalsIgnoreCase(filme.getGenero())) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                generos.add(filme.getGenero());
            }
        }

        if (generos.isEmpty()) {
            System.out.println("Nenhum genero cadastrado.");
            return;
        }

        System.out.println("\nGeneros cadastrados:");

        for (String genero : generos) {
            System.out.println(genero);
        }
    }

    public void registrarAluguel(String nomeCliente, int idFilme) {

        if (nomeCliente == null || nomeCliente.trim().isEmpty()) {
            System.out.println("Nome do cliente invalido.");
            return;
        }

        for (Filme filme : filmes) {

            if (filme.getId() == idFilme) {

                if (!filme.isDisponivel()) {
                    System.out.println("Esse filme ja esta alugado.");
                    return;
                }

                Aluguel aluguel = new Aluguel(
                        proximoIdAluguel,
                        nomeCliente.trim(),
                        filme
                );

                alugueis.add(aluguel);
                filme.alugar();
                proximoIdAluguel++;

                System.out.println("Aluguel registrado com sucesso.");
                aluguel.exibirAluguel();
                return;
            }
        }

        System.out.println("Filme nao encontrado.");
    }

    public void registrarDevolucao(int idAluguel) {

        for (Aluguel aluguel : alugueis) {

            if (aluguel.getId() == idAluguel) {

                if (aluguel.isDevolvido()) {
                    System.out.println("Esse aluguel ja foi devolvido.");
                    return;
                }

                aluguel.registrarDevolucao();
                aluguel.getFilme().devolver();

                System.out.println("Devolucao registrada com sucesso.");
                aluguel.exibirAluguel();
                return;
            }
        }

        System.out.println("Aluguel nao encontrado.");
    }

    public void listarAlugueis() {

        if (alugueis.isEmpty()) {
            System.out.println("Nenhum aluguel registrado.");
            return;
        }

        for (Aluguel aluguel : alugueis) {
            aluguel.exibirAluguel();
        }
    }

    public void listarAtrasados() {

        boolean encontrado = false;

        for (Aluguel aluguel : alugueis) {

            if (aluguel.isAtrasado()) {
                aluguel.exibirAluguel();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum aluguel atrasado.");
        }
    }

    public void historicoFilme(int idFilme) {

        boolean encontrado = false;

        for (Aluguel aluguel : alugueis) {

            if (aluguel.getFilme().getId() == idFilme) {
                aluguel.exibirAluguel();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum aluguel encontrado para esse filme.");
        }
    }

    public void listarDisponiveis() {

        boolean encontrado = false;

        for (Filme filme : filmes) {

            if (filme.isDisponivel()) {
                filme.exibirInformacoes();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum filme disponivel.");
        }
    }
}

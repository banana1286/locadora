package org.example;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Locadora locadora = new Locadora();

        int opcao;

        do {

            System.out.println("\nLocadora de Filmes");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Remover filme");
            System.out.println("3 - Listar filmes");
            System.out.println("4 - Pesquisar filme");
            System.out.println("5 - Ordenar por nome");
            System.out.println("6 - Ordenar por ano");
            System.out.println("7 - Pesquisar por genero");
            System.out.println("8 - Ver generos");
            System.out.println("9 - Registrar aluguel");
            System.out.println("10 - Registrar devolucao");
            System.out.println("11 - Consultar alugueis");
            System.out.println("12 - Consultar atrasados");
            System.out.println("13 - Historico de alugueis");
            System.out.println("14 - Filmes disponiveis");
            System.out.println("0 - Sair");

            opcao = lerInteiro(entrada, "\nOpcao: ", 0, 14);

            switch (opcao) {

                case 1: {
                    System.out.println("\nCadastrar filme");

                    int id = lerInteiro(entrada, "ID: ", 1, Integer.MAX_VALUE);
                    String nome = lerTexto(entrada, "Nome: ");
                    String genero = lerTexto(entrada, "Genero: ");
                    int ano = lerInteiro(entrada, "Ano: ", 1888, 2100);
                    int classificacao = lerInteiro(entrada, "Classificacao: ", 0, 18);

                    Filme filme = new Filme(id, nome, genero, ano, classificacao);

                    locadora.adicionarFilme(filme);
                    break;
                }

                case 2: {
                    int idRemover = lerInteiro(
                            entrada, "\nID do filme: ", 1, Integer.MAX_VALUE
                    );

                    locadora.removerFilme(idRemover);
                    break;
                }

                case 3: {
                    locadora.listarFilmes();
                    break;
                }

                case 4: {
                    String pesquisa = lerTexto(entrada, "\nNome do filme: ");

                    locadora.pesquisarFilme(pesquisa);
                    break;
                }

                case 5: {
                    locadora.ordenarPorNome();
                    break;
                }

                case 6: {
                    locadora.ordenarPorAno();
                    break;
                }

                case 7: {
                    String generoPesquisa = lerTexto(entrada, "\nGenero: ");

                    locadora.listarPorGenero(generoPesquisa);
                    break;
                }

                case 8: {
                    locadora.listarGeneros();
                    break;
                }

                case 9: {
                    System.out.println("\nRegistrar aluguel");

                    String cliente = lerTexto(entrada, "Nome do cliente: ");
                    int idFilme = lerInteiro(
                            entrada, "ID do filme: ", 1, Integer.MAX_VALUE
                    );

                    locadora.registrarAluguel(cliente, idFilme);
                    break;
                }

                case 10: {
                    int idAluguel = lerInteiro(
                            entrada, "\nID do aluguel: ", 1, Integer.MAX_VALUE
                    );

                    locadora.registrarDevolucao(idAluguel);
                    break;
                }

                case 11: {
                    locadora.listarAlugueis();
                    break;
                }

                case 12: {
                    locadora.listarAtrasados();
                    break;
                }

                case 13: {
                    int idHistorico = lerInteiro(
                            entrada, "\nID do filme: ", 1, Integer.MAX_VALUE
                    );

                    locadora.historicoFilme(idHistorico);
                    break;
                }

                case 14: {
                    locadora.listarDisponiveis();
                    break;
                }

                case 0: {
                    System.out.println("\nSaindo...");
                    break;
                }
            }

        } while (opcao != 0);

        entrada.close();
    }

    public static int lerInteiro(
            Scanner entrada,
            String mensagem,
            int minimo,
            int maximo
    ) {

        while (true) {

            System.out.print(mensagem);
            String valor = entrada.nextLine();

            try {

                int numero = Integer.parseInt(valor);

                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }

                System.out.println("Valor invalido.");

            } catch (NumberFormatException e) {

                System.out.println("Digite um numero valido.");
            }
        }
    }

    public static String lerTexto(Scanner entrada, String mensagem) {

        while (true) {

            System.out.print(mensagem);
            String texto = entrada.nextLine().trim();

            if (!texto.isEmpty()) {
                return texto;
            }

            System.out.println("Campo vazio.");
        }
    }
}

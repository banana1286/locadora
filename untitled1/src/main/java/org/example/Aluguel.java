package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Aluguel {

    private int id;
    private String nomeCliente;
    private Filme filme;
    private LocalDate dataAluguel;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Aluguel(int id, String nomeCliente, Filme filme) {

        this.id = id;
        this.nomeCliente = nomeCliente;
        this.filme = filme;

        this.dataAluguel = LocalDate.now();
        this.dataDevolucaoPrevista = dataAluguel.plusDays(7);
        this.dataDevolucaoReal = null;
    }

    public int getId() {
        return id;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public Filme getFilme() {
        return filme;
    }

    public LocalDate getDataAluguel() {
        return dataAluguel;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public boolean isDevolvido() {
        return dataDevolucaoReal != null;
    }

    public boolean isAtrasado() {
        return !isDevolvido()
                && LocalDate.now().isAfter(dataDevolucaoPrevista);
    }

    public void registrarDevolucao() {
        if (!isDevolvido()) {
            dataDevolucaoReal = LocalDate.now();
        }
    }

    public void exibirAluguel() {


        System.out.println("Aluguel: " + id);
        System.out.println("Cliente: " + nomeCliente);
        System.out.println("Filme: " + filme.getNome());
        System.out.println("Data do aluguel: " + dataAluguel.format(FORMATO));
        System.out.println("Devolucao prevista: " + dataDevolucaoPrevista.format(FORMATO));

        if (isDevolvido()) {
            System.out.println("Devolvido em: " + dataDevolucaoReal.format(FORMATO));
            System.out.println("Status: Devolvido");
        } else if (isAtrasado()) {
            System.out.println("Status: Atrasado");
        } else {
            System.out.println("Status: Alugado");
        }


    }
}

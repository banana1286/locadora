package org.example;

import java.util.ArrayList;

public class QuickSort {

    public static void ordenarPorNome(ArrayList<Filme> filmes, int inicio, int fim) {

        if (inicio < fim) {
            int pivo = particionarPorNome(filmes, inicio, fim);

            ordenarPorNome(filmes, inicio, pivo - 1);
            ordenarPorNome(filmes, pivo + 1, fim);
        }
    }

    private static int particionarPorNome(ArrayList<Filme> filmes, int inicio, int fim) {

        String pivo = filmes.get(fim).getNome();
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {

            if (filmes.get(j).getNome().compareToIgnoreCase(pivo) <= 0) {
                i++;

                Filme temp = filmes.get(i);
                filmes.set(i, filmes.get(j));
                filmes.set(j, temp);
            }
        }

        Filme temp = filmes.get(i + 1);
        filmes.set(i + 1, filmes.get(fim));
        filmes.set(fim, temp);

        return i + 1;
    }

    public static void ordenarPorAno(ArrayList<Filme> filmes, int inicio, int fim) {

        if (inicio < fim) {
            int pivo = particionarPorAno(filmes, inicio, fim);

            ordenarPorAno(filmes, inicio, pivo - 1);
            ordenarPorAno(filmes, pivo + 1, fim);
        }
    }

    private static int particionarPorAno(ArrayList<Filme> filmes, int inicio, int fim) {

        int pivo = filmes.get(fim).getAno();
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {

            if (filmes.get(j).getAno() <= pivo) {
                i++;

                Filme temp = filmes.get(i);
                filmes.set(i, filmes.get(j));
                filmes.set(j, temp);
            }
        }

        Filme temp = filmes.get(i + 1);
        filmes.set(i + 1, filmes.get(fim));
        filmes.set(fim, temp);

        return i + 1;
    }
}

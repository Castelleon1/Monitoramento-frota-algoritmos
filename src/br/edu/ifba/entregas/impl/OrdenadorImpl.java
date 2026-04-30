package br.edu.ifba.entregas.impl;

import java.util.List;

import br.edu.ifba.entregas.ordenador.Ordenador;
import br.edu.ifba.entregas.ordenador.TipoOrdenacao;

public class OrdenadorImpl extends Ordenador<LeituraGPS> {

    public OrdenadorImpl(List<LeituraGPS> leituras, TipoOrdenacao tipoOrdenacao) {
        super(leituras, tipoOrdenacao);
    }

    /* * Complexidade O(N Log N) no caso médio.
        O Quicksort divide a lista na metade a cada recursão (Log N) 
        e percorre a lista particionada (N).
        É muito eficiente para grandes volumes de dados em comparação 
        a algoritmos O(N^2), evitando estouro de processamento.
     */
    @Override
    public void ordenar() {
        quicksort(0, leituras.size() - 1);
    }

    private void quicksort(int inicio, int fim) {
        if (inicio < fim) {
            int pivoIndex = particionar(inicio, fim);
            quicksort(inicio, pivoIndex - 1);
            quicksort(pivoIndex + 1, fim);
        }
    }

    private int particionar(int inicio, int fim) {
        LeituraGPS pivo = leituras.get(fim); 
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (tipoOrdenacao == TipoOrdenacao.POR_DISTANCIA) {
                if (leituras.get(j).getDistancia() <= pivo.getDistancia()) {
                    i++;
                    trocar(i, j);
                }
            } else {
                if (leituras.get(j).getTempo() <= pivo.getTempo()) {
                    i++;
                    trocar(i, j);
                }
            }
        }
        trocar(i + 1, fim);

        return i + 1;
    }

    private void trocar(int i, int j) {
        LeituraGPS temp = leituras.get(i);
        leituras.set(i, leituras.get(j));
        leituras.set(j, temp);
    }
}
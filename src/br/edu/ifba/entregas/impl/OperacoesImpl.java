package br.edu.ifba.entregas.impl;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import br.edu.ifba.entregas.operacoes.Operacoes;
import br.edu.ifba.entregas.ordenador.Ordenador;
import br.edu.ifba.entregas.ordenador.TipoOrdenacao;

public class OperacoesImpl implements Operacoes<Motocicleta, LeituraGPS> {

    /*
    Complexidade: O(N)
    Justificativa: Laço simples que percorre as N motos apenas uma vez.
    Consequência: Executa de forma linear e rápida, sem gargalos.
     */
    @Override
    public void imprimir(List<Motocicleta> monitorados) {
        for (Motocicleta moto : monitorados) {
            System.out.println("Motocicleta monitorada: " + moto);
        }
    }

    /*
    Complexidade: O(N * M)
    Justificativa: Percorre N motos (chaves do Map) e para cada moto, percorre M leituras de GPS.
    Consequência: O tempo cresce proporcionalmente ao total de leituras do sistema inteiro.
     */
    @Override
    public void imprimir(Map<Motocicleta, List<LeituraGPS>> leituras) {
        for (Motocicleta moto : leituras.keySet()) {
            System.out.println("Leituras do GPS da " + moto + ":");
            for (LeituraGPS leitura : leituras.get(moto)) {
                System.out.println(leitura);
            }
        }
    }

    /*
    Complexidade: O(N * M Log M)
    Justificativa: Percorre N motos e, para cada uma, executa o Quicksort (M Log M) nas leituras M.
    Consequência: Ordena listas massivas de forma muito mais segura que O(N^2).
     */
    @Override
    public Map<Motocicleta, List<LeituraGPS>> ordenar(Map<Motocicleta, List<LeituraGPS>> leiturasPorMotos, TipoOrdenacao tipoOrdenacao) {
        Map<Motocicleta, List<LeituraGPS>> leiturasOrdenadas = new TreeMap<>();

        for (Motocicleta moto : leiturasPorMotos.keySet()) {
            List<LeituraGPS> leituras = leiturasPorMotos.get(moto);
            Ordenador<LeituraGPS> ordenador = new OrdenadorImpl(leituras, tipoOrdenacao);
            ordenador.ordenar();

            leiturasOrdenadas.put(moto, leituras);
        }

        return leiturasOrdenadas;
    }

    /*
    Complexidade: O(N * M^2)
    Justificativa: Para cada uma das N motos, compara todas as M leituras entre si 
    usando dois laços (i e j). Resulta num algoritmo de complexidade quadrática em relação a M.
    Consequência: Para uma base de dados gigantesca, esse cruzamento de dados penalizaria
    a CPU drasticamente, exigindo refatoração em ambientes de Big Data.
     */
    @Override
    public int analisarDiscrepanciasTempo(Map<Motocicleta, List<LeituraGPS>> leiturasPorMotos, int limiteDiferencaTempo) {
        int contadorInconsistencias = 0;

        for (Motocicleta moto : leiturasPorMotos.keySet()) {
            List<LeituraGPS> leituras = leiturasPorMotos.get(moto);
            int m = leituras.size();

            // Loop aninhado cruzando dados: se a distância for IGUAL, mas o tempo muito diferente
            for (int i = 0; i < m; i++) {
                for (int j = i + 1; j < m; j++) {
                    
                    if (leituras.get(i).getDistancia().equals(leituras.get(j).getDistancia())) {
                        int diferencaTempo = Math.abs(leituras.get(i).getTempo() - leituras.get(j).getTempo());
                        
                        if (diferencaTempo > limiteDiferencaTempo) {
                            contadorInconsistencias++;
                        }
                    }
                }
            }
        }

        return contadorInconsistencias;
    }
}
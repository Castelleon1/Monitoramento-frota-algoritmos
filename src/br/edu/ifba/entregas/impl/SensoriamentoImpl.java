// Gera automáticamente e aleatoriamente as distâncias e o tempo

package br.edu.ifba.entregas.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import br.edu.ifba.entregas.sensoriamento.Sensoriamento;

public class SensoriamentoImpl implements Sensoriamento<LeituraGPS> {

    // O(N) utiliza apenas um laço simples que executa a quantidade de leituras solicitadas. 
    @Override
    public List<LeituraGPS> gerar(int totalLeituras) {
        List<LeituraGPS> leituras = new ArrayList<>();
        Random randomizador = new Random();

        for (int i = 0; i < totalLeituras; i++) {
            // Sorteia uma distância de 1 a 20 km
            int distancia = randomizador.nextInt(20) + 1;
            
            // Simula o tempo baseado na distância 
            int multiplicadorTempo = randomizador.nextInt(4) + 3; 
            int tempoBase = distancia * multiplicadorTempo;
            
            // Adiciona uma pequena aleatoriedade no tempo 
            int tempoFinal = tempoBase + randomizador.nextInt(10); 

            LeituraGPS leitura = new LeituraGPS(distancia, tempoFinal);
            leituras.add(leitura);
        }

        return leituras;
    }
}

package br.edu.ifba.entregas;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import br.edu.ifba.entregas.impl.OperacoesImpl;
import br.edu.ifba.entregas.impl.Motocicleta;
import br.edu.ifba.entregas.impl.SensoriamentoImpl;
import br.edu.ifba.entregas.impl.LeituraGPS;
import br.edu.ifba.entregas.operacoes.Operacoes;
import br.edu.ifba.entregas.ordenador.TipoOrdenacao;
import br.edu.ifba.entregas.sensoriamento.Sensoriamento;

public class App {

    private static final int TOTAL_MOTOCICLETAS = 10;
    private static final int TOTAL_ENTREGAS_POR_MOTO = 25;
    
    // Limite de tolerância de atraso 
    private static final int LIMITE_DIFERENCA_TEMPO = 15;

    public static void main(String[] args) throws Exception {
        Sensoriamento<LeituraGPS> sensoriamento = new SensoriamentoImpl();

        // Gerando leituras (entregas) para as 10 Motocicletas
        Map<Motocicleta, List<LeituraGPS>> bancoDeDados = new TreeMap<>();
        for (int i = 1; i <= TOTAL_MOTOCICLETAS; i++) {
            bancoDeDados.put(new Motocicleta("MOTO-0" + i, "Entregador #" + i), sensoriamento.gerar(TOTAL_ENTREGAS_POR_MOTO));
        }

        Operacoes<Motocicleta, LeituraGPS> operacoes = new OperacoesImpl();

        // d.1 Imprimindo as Motocicletas monitoradas
        System.out.println("=== IMPRIMINDO A FROTA ===");
        operacoes.imprimir(new ArrayList<>(bancoDeDados.keySet()));
        System.out.println("\n-----------------------------------\n");

        // d.2 Imprimindo as entregas por motocicleta
        System.out.println("=== IMPRIMINDO HISTÓRICO DE ENTREGAS POR MOTO ===");
        operacoes.imprimir(bancoDeDados);
        System.out.println("\n-----------------------------------\n");

        // d.3 Ordenando os dados das entregas pela Distância (usando Quicksort)
        System.out.println("=== ORDENANDO ENTREGAS POR DISTÂNCIA CRESCENTE ===");
        Map<Motocicleta, List<LeituraGPS>> leiturasOrdenadas = operacoes.ordenar(bancoDeDados, TipoOrdenacao.POR_DISTANCIA);
        operacoes.imprimir(leiturasOrdenadas);
        System.out.println("\n-----------------------------------\n");

        // d.4 Analisando discrepâncias (A funcionalidade O(N^2))
        System.out.println("=== ANALISANDO DISCREPÂNCIAS DE EFICIÊNCIA (O(N^2)) ===");
        System.out.println("Buscando entregas de MESMA DISTÂNCIA com diferença de tempo maior que " + LIMITE_DIFERENCA_TEMPO + " minutos...\n");
        
        int discrepancias = operacoes.analisarDiscrepanciasTempo(bancoDeDados, LIMITE_DIFERENCA_TEMPO);
        
        if (discrepancias > 0) {
            System.out.println("ALERTA: Número de anomalias/lentidão encontradas na frota: " + discrepancias);
        } else {
            System.out.println("Frota eficiente: Nenhuma lentidão anômala detectada.");
        }
    }
}
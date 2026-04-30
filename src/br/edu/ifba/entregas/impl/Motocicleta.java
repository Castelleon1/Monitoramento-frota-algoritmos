// Representa o dispositivo físico monitorado

package br.edu.ifba.entregas.impl;

public class Motocicleta implements Comparable<Motocicleta> {

    private String identificacao = "";
    private String entregador = "";

    public Motocicleta(String identificacao, String entregador) {
        this.identificacao = identificacao;
        this.entregador = entregador;
    }
    
    public String getIdentificacao() {
        return identificacao;
    }

    public String getEntregador() {
        return entregador;
    }

    @Override
    public String toString() {
        return "id: " + identificacao + ", entregador: " + entregador;
    }

    @Override
    public int compareTo(Motocicleta o) {
        return this.identificacao.compareTo(o.getIdentificacao());
    }

}

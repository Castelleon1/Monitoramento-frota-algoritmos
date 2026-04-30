// Guarda os valores numéricos capturados do sensor do celular do entregador, sendo a distância em km e o tempo em minutos

package br.edu.ifba.entregas.impl;

public class LeituraGPS {

    Integer distancia = 0; //Em km 
    Integer tempo = 0; //Em minutos

    public LeituraGPS(Integer distancia, Integer tempo) {
        this.distancia = distancia;
        this.tempo = tempo;
    }

    public Integer getDistancia() {
        return distancia;
    }

    public void setDistancia(Integer distancia) {
        this.distancia = distancia;
    }

    public Integer getTempo() {
        return tempo;
    }

    public void setTempo(Integer tempo) {
        this.tempo = tempo;
    }

    @Override
    public String toString(){
        return "distância: " + distancia + " km. Tempo de conclusão: " + tempo + " min";
    }
    
}

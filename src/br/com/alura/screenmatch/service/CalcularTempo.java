package br.com.alura.screenmatch.service;

import br.com.alura.screenmatch.models.Titulo;


public class CalcularTempo {

    private int tempoTotal;

    public int getTempoTotal() {
        return tempoTotal;
    }

    public void inclui(Titulo t) {
        tempoTotal += t.getDuracaoMinutos();
    }

    public void exibirTempoTotal() {
        int horas = tempoTotal / 60;
        int minutos = tempoTotal % 60;

        System.out.println("Tempo para maratonar sua lista: "
                + horas + " horas e " + minutos + " minutos.");
    }
}
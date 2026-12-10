package org.example;

import java.util.Random;

public class GeradorDeProcessos {

    private final Random sorteio;
    private final int tamanhoMinimo;
    private final int tamanhoMaximo;
    private int proximoId = 1;

    public GeradorDeProcessos(long semente, int tamanhoMinimo, int tamanhoMaximo) {
        this.sorteio = new Random(semente);
        this.tamanhoMinimo = tamanhoMinimo;
        this.tamanhoMaximo = tamanhoMaximo;
    }

    public Processo gerar() {
        return new Processo(proximoId++, sortearTamanho());
    }

    private int sortearTamanho() {
        return tamanhoMinimo + sorteio.nextInt(tamanhoMaximo - tamanhoMinimo + 1);
    }
}

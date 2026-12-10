package org.example;

public class BestFit extends AlgoritmoDeAlocacao {

    @Override
    protected Bloco buscarBloco(Memoria memoria, Processo processo) {
        Bloco melhor = null;
        for (Bloco bloco = memoria.getPrimeiroBloco(); bloco != null; bloco = bloco.getProximo()) {
            if (examinarSeComporta(bloco, processo) && ehMenorQue(bloco, melhor)) {
                melhor = bloco;
            }
        }
        return melhor;
    }

    private boolean ehMenorQue(Bloco candidato, Bloco atual) {
        return atual == null || candidato.getTamanho() < atual.getTamanho();
    }
}

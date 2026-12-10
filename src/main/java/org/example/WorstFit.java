package org.example;

public class WorstFit extends AlgoritmoDeAlocacao {

    @Override
    protected Bloco buscarBloco(Memoria memoria, Processo processo) {
        Bloco pior = null;
        for (Bloco bloco = memoria.getPrimeiroBloco(); bloco != null; bloco = bloco.getProximo()) {
            if (examinarSeComporta(bloco, processo) && ehMaiorQue(bloco, pior)) {
                pior = bloco;
            }
        }
        return pior;
    }

    private boolean ehMaiorQue(Bloco candidato, Bloco atual) {
        return atual == null || candidato.getTamanho() > atual.getTamanho();
    }
}

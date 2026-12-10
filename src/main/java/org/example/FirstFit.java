package org.example;

public class FirstFit extends AlgoritmoDeAlocacao {

    @Override
    protected Bloco buscarBloco(Memoria memoria, Processo processo) {
        for (Bloco bloco = memoria.getPrimeiroBloco(); bloco != null; bloco = bloco.getProximo()) {
            if (examinarSeComporta(bloco, processo)) {
                return bloco;
            }
        }
        return null;
    }
}

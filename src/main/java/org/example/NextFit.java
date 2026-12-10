package org.example;

public class NextFit extends AlgoritmoDeAlocacao {

    private int enderecoDeRetomada;

    @Override
    protected Bloco buscarBloco(Memoria memoria, Processo processo) {
        Bloco inicioDaBusca = memoria.blocoQueContem(enderecoDeRetomada);
        Bloco atual = inicioDaBusca;
        do {
            if (examinarSeComporta(atual, processo)) {
                return atual;
            }
            atual = proximoComVolta(memoria, atual);
        } while (atual != inicioDaBusca);
        return null;
    }

    @Override
    protected void aoAlocar(Bloco blocoAlocado) {
        enderecoDeRetomada = blocoAlocado.getFim();
    }

    public int getEnderecoDeRetomada() {
        return enderecoDeRetomada;
    }

    private Bloco proximoComVolta(Memoria memoria, Bloco bloco) {
        if (bloco.getProximo() == null) {
            return memoria.getPrimeiroBloco();
        }
        return bloco.getProximo();
    }
}

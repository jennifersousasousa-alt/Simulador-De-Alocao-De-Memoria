package org.example;

public abstract class AlgoritmoDeAlocacao {

    private long blocosExaminados;
    private int tentativasDeAlocacao;

    public Bloco alocar(Memoria memoria, Processo processo) {
        tentativasDeAlocacao++;
        Bloco escolhido = buscarBloco(memoria, processo);
        if (escolhido != null) {
            memoria.alocar(escolhido, processo);
            aoAlocar(escolhido);
        }
        return escolhido;
    }

    public double getMediaDeBlocosExaminados() {
        if (tentativasDeAlocacao == 0) {
            return 0;
        }
        return (double) blocosExaminados / tentativasDeAlocacao;
    }

    public long getBlocosExaminados() {
        return blocosExaminados;
    }

    public int getTentativasDeAlocacao() {
        return tentativasDeAlocacao;
    }

    protected abstract Bloco buscarBloco(Memoria memoria, Processo processo);

    protected void aoAlocar(Bloco blocoAlocado) {
    }

    protected boolean examinarSeComporta(Bloco bloco, Processo processo) {
        blocosExaminados++;
        return bloco.comporta(processo);
    }
}

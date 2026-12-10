package org.example;

public class Configuracao {

    public static final int TAMANHO_DA_MEMORIA_PADRAO = 1000;
    public static final int TAMANHO_MINIMO_DO_PROCESSO_PADRAO = 10;
    public static final int TAMANHO_MAXIMO_DO_PROCESSO_PADRAO = 50;
    public static final int DURACAO_EM_SEGUNDOS_PADRAO = 100;
    public static final int PROCESSOS_POR_SEGUNDO_PADRAO = 2;
    public static final int REMOCOES_MINIMAS_POR_SEGUNDO_PADRAO = 1;
    public static final int REMOCOES_MAXIMAS_POR_SEGUNDO_PADRAO = 2;
    public static final int NUMERO_DE_EXECUCOES_PADRAO = 100;
    public static final int SEMENTE_BASE_PADRAO = 42;
    public static final int PAUSA_EM_MILISSEGUNDOS_PADRAO = 400;

    private int tamanhoDaMemoria = TAMANHO_DA_MEMORIA_PADRAO;
    private int tamanhoMinimoDoProcesso = TAMANHO_MINIMO_DO_PROCESSO_PADRAO;
    private int tamanhoMaximoDoProcesso = TAMANHO_MAXIMO_DO_PROCESSO_PADRAO;
    private int duracaoEmSegundos = DURACAO_EM_SEGUNDOS_PADRAO;
    private int processosPorSegundo = PROCESSOS_POR_SEGUNDO_PADRAO;
    private int remocoesMinimasPorSegundo = REMOCOES_MINIMAS_POR_SEGUNDO_PADRAO;
    private int remocoesMaximasPorSegundo = REMOCOES_MAXIMAS_POR_SEGUNDO_PADRAO;
    private int numeroDeExecucoes = NUMERO_DE_EXECUCOES_PADRAO;
    private int sementeBase = SEMENTE_BASE_PADRAO;
    private int pausaEmMilissegundos = PAUSA_EM_MILISSEGUNDOS_PADRAO;

    public long sementeDaExecucao(int numeroDaExecucao) {
        return (long) sementeBase + numeroDaExecucao;
    }

    public int getTamanhoDaMemoria() {
        return tamanhoDaMemoria;
    }

    public void setTamanhoDaMemoria(int tamanhoDaMemoria) {
        this.tamanhoDaMemoria = tamanhoDaMemoria;
    }

    public int getTamanhoMinimoDoProcesso() {
        return tamanhoMinimoDoProcesso;
    }

    public void setTamanhoMinimoDoProcesso(int tamanhoMinimoDoProcesso) {
        this.tamanhoMinimoDoProcesso = tamanhoMinimoDoProcesso;
    }

    public int getTamanhoMaximoDoProcesso() {
        return tamanhoMaximoDoProcesso;
    }

    public void setTamanhoMaximoDoProcesso(int tamanhoMaximoDoProcesso) {
        this.tamanhoMaximoDoProcesso = tamanhoMaximoDoProcesso;
    }

    public int getDuracaoEmSegundos() {
        return duracaoEmSegundos;
    }

    public void setDuracaoEmSegundos(int duracaoEmSegundos) {
        this.duracaoEmSegundos = duracaoEmSegundos;
    }

    public int getProcessosPorSegundo() {
        return processosPorSegundo;
    }

    public void setProcessosPorSegundo(int processosPorSegundo) {
        this.processosPorSegundo = processosPorSegundo;
    }

    public int getRemocoesMinimasPorSegundo() {
        return remocoesMinimasPorSegundo;
    }

    public void setRemocoesMinimasPorSegundo(int remocoesMinimasPorSegundo) {
        this.remocoesMinimasPorSegundo = remocoesMinimasPorSegundo;
    }

    public int getRemocoesMaximasPorSegundo() {
        return remocoesMaximasPorSegundo;
    }

    public void setRemocoesMaximasPorSegundo(int remocoesMaximasPorSegundo) {
        this.remocoesMaximasPorSegundo = remocoesMaximasPorSegundo;
    }

    public int getNumeroDeExecucoes() {
        return numeroDeExecucoes;
    }

    public void setNumeroDeExecucoes(int numeroDeExecucoes) {
        this.numeroDeExecucoes = numeroDeExecucoes;
    }

    public int getSementeBase() {
        return sementeBase;
    }

    public void setSementeBase(int sementeBase) {
        this.sementeBase = sementeBase;
    }

    public int getPausaEmMilissegundos() {
        return pausaEmMilissegundos;
    }

    public void setPausaEmMilissegundos(int pausaEmMilissegundos) {
        this.pausaEmMilissegundos = pausaEmMilissegundos;
    }
}

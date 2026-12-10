package org.example;

public class Bloco {

    private int inicio;
    private int tamanho;
    private Processo processo;
    private Bloco anterior;
    private Bloco proximo;

    public Bloco(int inicio, int tamanho) {
        this.inicio = inicio;
        this.tamanho = tamanho;
    }

    public boolean estaLivre() {
        return processo == null;
    }

    public boolean comporta(Processo candidato) {
        return estaLivre() && tamanho >= candidato.getTamanho();
    }

    public boolean contemEndereco(int endereco) {
        return endereco >= inicio && endereco < getFim();
    }

    public int getFim() {
        return inicio + tamanho;
    }

    public String descrever() {
        String ocupante = estaLivre() ? "livre" : processo.getNome();
        return ocupante + " " + inicio + "-" + getFim();
    }

    public int getInicio() {
        return inicio;
    }

    public int getTamanho() {
        return tamanho;
    }

    public Processo getProcesso() {
        return processo;
    }

    public Bloco getAnterior() {
        return anterior;
    }

    public Bloco getProximo() {
        return proximo;
    }

    void ocupar(Processo novoProcesso) {
        this.processo = novoProcesso;
    }

    void liberar() {
        this.processo = null;
    }

    void alterarTamanho(int novoTamanho) {
        this.tamanho = novoTamanho;
    }

    void ligarAnterior(Bloco novoAnterior) {
        this.anterior = novoAnterior;
    }

    void ligarProximo(Bloco novoProximo) {
        this.proximo = novoProximo;
    }
}

package org.example;

public class Memoria {

    private final int tamanhoTotal;
    private final Bloco primeiroBloco;

    public Memoria(int tamanhoTotal) {
        this.tamanhoTotal = tamanhoTotal;
        this.primeiroBloco = new Bloco(0, tamanhoTotal);
    }

    public void alocar(Bloco bloco, Processo processo) {
        if (bloco.getTamanho() > processo.getTamanho()) {
            dividir(bloco, processo.getTamanho());
        }
        bloco.ocupar(processo);
    }

    public void desalocar(Processo processo) {
        Bloco bloco = encontrarBlocoDo(processo);
        bloco.liberar();
        unirComProximoSeLivre(bloco);
        unirComAnteriorSeLivre(bloco);
    }

    public Bloco blocoQueContem(int endereco) {
        for (Bloco bloco = primeiroBloco; bloco != null; bloco = bloco.getProximo()) {
            if (bloco.contemEndereco(endereco)) {
                return bloco;
            }
        }
        return primeiroBloco;
    }

    public int calcularMemoriaLivre() {
        int livre = 0;
        for (Bloco bloco = primeiroBloco; bloco != null; bloco = bloco.getProximo()) {
            if (bloco.estaLivre()) {
                livre += bloco.getTamanho();
            }
        }
        return livre;
    }

    public double calcularPercentualDeOcupacao() {
        int ocupada = tamanhoTotal - calcularMemoriaLivre();
        return 100.0 * ocupada / tamanhoTotal;
    }

    public int contarBlocosLivres() {
        int quantidade = 0;
        for (Bloco bloco = primeiroBloco; bloco != null; bloco = bloco.getProximo()) {
            if (bloco.estaLivre()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public int tamanhoDoMaiorBlocoLivre() {
        int maior = 0;
        for (Bloco bloco = primeiroBloco; bloco != null; bloco = bloco.getProximo()) {
            if (bloco.estaLivre() && bloco.getTamanho() > maior) {
                maior = bloco.getTamanho();
            }
        }
        return maior;
    }

    public String desenharMapa() {
        StringBuilder mapa = new StringBuilder("|");
        for (Bloco bloco = primeiroBloco; bloco != null; bloco = bloco.getProximo()) {
            mapa.append(bloco.descrever()).append('|');
        }
        return mapa.toString();
    }

    public int getTamanhoTotal() {
        return tamanhoTotal;
    }

    public Bloco getPrimeiroBloco() {
        return primeiroBloco;
    }

    private void dividir(Bloco bloco, int tamanhoUsado) {
        Bloco sobra = new Bloco(bloco.getInicio() + tamanhoUsado, bloco.getTamanho() - tamanhoUsado);
        bloco.alterarTamanho(tamanhoUsado);
        inserirDepois(bloco, sobra);
    }

    private void inserirDepois(Bloco bloco, Bloco novoBloco) {
        Bloco seguinte = bloco.getProximo();
        novoBloco.ligarAnterior(bloco);
        novoBloco.ligarProximo(seguinte);
        if (seguinte != null) {
            seguinte.ligarAnterior(novoBloco);
        }
        bloco.ligarProximo(novoBloco);
    }

    private Bloco encontrarBlocoDo(Processo processo) {
        for (Bloco bloco = primeiroBloco; bloco != null; bloco = bloco.getProximo()) {
            if (bloco.getProcesso() == processo) {
                return bloco;
            }
        }
        throw new IllegalArgumentException("O processo " + processo.getNome() + " não está na memória.");
    }

    private void unirComProximoSeLivre(Bloco bloco) {
        Bloco seguinte = bloco.getProximo();
        if (seguinte != null && seguinte.estaLivre()) {
            absorverProximo(bloco);
        }
    }

    private void unirComAnteriorSeLivre(Bloco bloco) {
        Bloco anterior = bloco.getAnterior();
        if (anterior != null && anterior.estaLivre()) {
            absorverProximo(anterior);
        }
    }

    private void absorverProximo(Bloco bloco) {
        Bloco absorvido = bloco.getProximo();
        Bloco seguinte = absorvido.getProximo();
        bloco.alterarTamanho(bloco.getTamanho() + absorvido.getTamanho());
        bloco.ligarProximo(seguinte);
        if (seguinte != null) {
            seguinte.ligarAnterior(bloco);
        }
    }
}

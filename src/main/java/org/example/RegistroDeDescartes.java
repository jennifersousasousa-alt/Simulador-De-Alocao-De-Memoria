package org.example;

public class RegistroDeDescartes {

    private int quantidade;
    private long somaDosTamanhosDescartados;
    private long somaDaMemoriaLivre;
    private long somaDoMaiorBlocoLivre;
    private int descartesComMemoriaLivreSuficiente;

    public void registrar(Processo processo, Memoria memoria) {
        int memoriaLivre = memoria.calcularMemoriaLivre();
        quantidade++;
        somaDosTamanhosDescartados += processo.getTamanho();
        somaDaMemoriaLivre += memoriaLivre;
        somaDoMaiorBlocoLivre += memoria.tamanhoDoMaiorBlocoLivre();
        if (memoriaLivre >= processo.getTamanho()) {
            descartesComMemoriaLivreSuficiente++;
        }
    }

    public void acumular(RegistroDeDescartes outro) {
        quantidade += outro.quantidade;
        somaDosTamanhosDescartados += outro.somaDosTamanhosDescartados;
        somaDaMemoriaLivre += outro.somaDaMemoriaLivre;
        somaDoMaiorBlocoLivre += outro.somaDoMaiorBlocoLivre;
        descartesComMemoriaLivreSuficiente += outro.descartesComMemoriaLivreSuficiente;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getTamanhoMedioDescartado() {
        return mediaPorDescarte(somaDosTamanhosDescartados);
    }

    public double getMemoriaLivreMedia() {
        return mediaPorDescarte(somaDaMemoriaLivre);
    }

    public double getMaiorBlocoLivreMedio() {
        return mediaPorDescarte(somaDoMaiorBlocoLivre);
    }

    public double getPercentualComMemoriaLivreSuficiente() {
        return 100.0 * mediaPorDescarte(descartesComMemoriaLivreSuficiente);
    }

    private double mediaPorDescarte(long soma) {
        if (quantidade == 0) {
            return 0;
        }
        return (double) soma / quantidade;
    }
}

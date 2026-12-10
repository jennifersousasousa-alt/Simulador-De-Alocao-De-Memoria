package org.example;

public class ResultadoDaExecucao {

    private final TipoDeAlgoritmo algoritmo;
    private final int numeroDaExecucao;
    private final long semente;
    private final RegistroDeDescartes descartes = new RegistroDeDescartes();
    private int processosAlocados;
    private int amostras;
    private double somaDaOcupacao;
    private long somaDosBlocosLivres;
    private long somaDoMaiorBlocoLivre;
    private double blocosExaminadosPorTentativa;

    public ResultadoDaExecucao(TipoDeAlgoritmo algoritmo, int numeroDaExecucao, long semente) {
        this.algoritmo = algoritmo;
        this.numeroDaExecucao = numeroDaExecucao;
        this.semente = semente;
    }

    public void registrarAlocacao() {
        processosAlocados++;
    }

    public void registrarDescarte(Processo processo, Memoria memoria) {
        descartes.registrar(processo, memoria);
    }

    public void registrarAmostra(Memoria memoria) {
        amostras++;
        somaDaOcupacao += memoria.calcularPercentualDeOcupacao();
        somaDosBlocosLivres += memoria.contarBlocosLivres();
        somaDoMaiorBlocoLivre += memoria.tamanhoDoMaiorBlocoLivre();
    }

    public void definirBlocosExaminadosPorTentativa(double media) {
        this.blocosExaminadosPorTentativa = media;
    }

    public int getProcessosAlocados() {
        return processosAlocados;
    }

    public int getProcessosDescartados() {
        return descartes.getQuantidade();
    }

    public double getTaxaDeSucesso() {
        int tentativas = processosAlocados + getProcessosDescartados();
        if (tentativas == 0) {
            return 0;
        }
        return 100.0 * processosAlocados / tentativas;
    }

    public double getOcupacaoMedia() {
        return mediaDasAmostras(somaDaOcupacao);
    }

    public double getBlocosLivresMedio() {
        return mediaDasAmostras(somaDosBlocosLivres);
    }

    public double getMaiorBlocoLivreMedio() {
        return mediaDasAmostras(somaDoMaiorBlocoLivre);
    }

    public double getBlocosExaminadosPorTentativa() {
        return blocosExaminadosPorTentativa;
    }

    public TipoDeAlgoritmo getAlgoritmo() {
        return algoritmo;
    }

    public int getNumeroDaExecucao() {
        return numeroDaExecucao;
    }

    public long getSemente() {
        return semente;
    }

    public RegistroDeDescartes getDescartes() {
        return descartes;
    }

    private double mediaDasAmostras(double soma) {
        if (amostras == 0) {
            return 0;
        }
        return soma / amostras;
    }
}

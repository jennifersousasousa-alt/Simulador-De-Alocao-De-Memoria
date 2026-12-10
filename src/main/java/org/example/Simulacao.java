package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Simulacao {

    private static final long DESLOCAMENTO_DA_SEMENTE_DE_REMOCAO = 1_000_003L;

    private final Configuracao configuracao;
    private final Memoria memoria;
    private final AlgoritmoDeAlocacao algoritmo;
    private final GeradorDeProcessos gerador;
    private final Random sorteioDeRemocoes;
    private final ResultadoDaExecucao resultado;
    private final List<Processo> processosAlocados = new ArrayList<>();
    private int segundoAtual;

    public Simulacao(Configuracao configuracao, TipoDeAlgoritmo tipo, int numeroDaExecucao) {
        long semente = configuracao.sementeDaExecucao(numeroDaExecucao);
        this.configuracao = configuracao;
        this.memoria = new Memoria(configuracao.getTamanhoDaMemoria());
        this.algoritmo = tipo.criar();
        this.gerador = new GeradorDeProcessos(semente,
                configuracao.getTamanhoMinimoDoProcesso(), configuracao.getTamanhoMaximoDoProcesso());
        this.sorteioDeRemocoes = new Random(semente + DESLOCAMENTO_DA_SEMENTE_DE_REMOCAO);
        this.resultado = new ResultadoDaExecucao(tipo, numeroDaExecucao, semente);
    }

    public ResultadoDaExecucao executarAteOFim() {
        while (!terminou()) {
            avancarUmSegundo();
        }
        return finalizar();
    }

    public boolean terminou() {
        return segundoAtual >= configuracao.getDuracaoEmSegundos();
    }

    public List<String> avancarUmSegundo() {
        List<String> eventos = new ArrayList<>();
        segundoAtual++;
        submeterNovosProcessos(eventos);
        removerProcessosSorteados(eventos);
        resultado.registrarAmostra(memoria);
        return eventos;
    }

    public ResultadoDaExecucao finalizar() {
        resultado.definirBlocosExaminadosPorTentativa(algoritmo.getMediaDeBlocosExaminados());
        return resultado;
    }

    public Memoria getMemoria() {
        return memoria;
    }

    public int getSegundoAtual() {
        return segundoAtual;
    }

    public ResultadoDaExecucao getResultado() {
        return resultado;
    }

    private void submeterNovosProcessos(List<String> eventos) {
        for (int i = 0; i < configuracao.getProcessosPorSegundo(); i++) {
            submeter(gerador.gerar(), eventos);
        }
    }

    private void submeter(Processo processo, List<String> eventos) {
        Bloco bloco = algoritmo.alocar(memoria, processo);
        if (bloco == null) {
            registrarDescarte(processo, eventos);
        } else {
            registrarAlocacao(processo, bloco, eventos);
        }
    }

    private void registrarAlocacao(Processo processo, Bloco bloco, List<String> eventos) {
        processosAlocados.add(processo);
        resultado.registrarAlocacao();
        eventos.add(processo.descrever() + " alocado em " + bloco.getInicio() + "-" + bloco.getFim());
    }

    private void registrarDescarte(Processo processo, List<String> eventos) {
        resultado.registrarDescarte(processo, memoria);
        eventos.add(processo.descrever() + " descartado (memória livre: " + memoria.calcularMemoriaLivre()
                + ", maior bloco livre: " + memoria.tamanhoDoMaiorBlocoLivre() + ")");
    }

    private void removerProcessosSorteados(List<String> eventos) {
        int quantidade = Math.min(sortearQuantidadeDeRemocoes(), processosAlocados.size());
        for (int i = 0; i < quantidade; i++) {
            Processo removido = retirarProcessoSorteado();
            memoria.desalocar(removido);
            eventos.add(removido.descrever() + " removido da memória");
        }
    }

    private int sortearQuantidadeDeRemocoes() {
        int minimo = configuracao.getRemocoesMinimasPorSegundo();
        int maximo = configuracao.getRemocoesMaximasPorSegundo();
        return minimo + sorteioDeRemocoes.nextInt(maximo - minimo + 1);
    }

    private Processo retirarProcessoSorteado() {
        int posicao = sorteioDeRemocoes.nextInt(processosAlocados.size());
        return processosAlocados.remove(posicao);
    }
}

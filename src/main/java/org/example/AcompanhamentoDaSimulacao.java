package org.example;

import java.util.List;

public class AcompanhamentoDaSimulacao {

    private static final int LARGURA_DO_ROTULO = 34;

    private final Configuracao configuracao;
    private final TipoDeAlgoritmo tipo;
    private final int numeroDaExecucao;
    private final Simulacao simulacao;

    public AcompanhamentoDaSimulacao(Configuracao configuracao, TipoDeAlgoritmo tipo, int numeroDaExecucao) {
        this.configuracao = configuracao;
        this.tipo = tipo;
        this.numeroDaExecucao = numeroDaExecucao;
        this.simulacao = new Simulacao(configuracao, tipo, numeroDaExecucao);
    }

    public void executar() {
        imprimirApresentacao();
        while (!simulacao.terminou()) {
            exibirSegundo(simulacao.avancarUmSegundo());
            pausar();
        }
        exibirResultadoFinal(simulacao.finalizar());
    }

    private void imprimirApresentacao() {
        System.out.println();
        System.out.println("Acompanhando " + tipo.getNome() + " | execução " + numeroDaExecucao
                + " | semente " + configuracao.sementeDaExecucao(numeroDaExecucao));
    }

    private void exibirSegundo(List<String> eventos) {
        Memoria memoria = simulacao.getMemoria();
        System.out.println();
        System.out.println("=== Segundo " + simulacao.getSegundoAtual() + " de " + configuracao.getDuracaoEmSegundos() + " ===");
        for (String evento : eventos) {
            System.out.println("  - " + evento);
        }
        System.out.println("  Ocupação: " + Formatacao.comDuasCasas(memoria.calcularPercentualDeOcupacao()) + "%"
                + " | Blocos livres: " + memoria.contarBlocosLivres()
                + " | Maior bloco livre: " + memoria.tamanhoDoMaiorBlocoLivre());
        System.out.println("  Mapa: " + memoria.desenharMapa());
    }

    private void pausar() {
        try {
            Thread.sleep(configuracao.getPausaEmMilissegundos());
        } catch (InterruptedException interrupcao) {
            Thread.currentThread().interrupt();
        }
    }

    private void exibirResultadoFinal(ResultadoDaExecucao resultado) {
        System.out.println();
        System.out.println("Resultado final da execução:");
        for (Metrica metrica : Metrica.values()) {
            System.out.println("  " + Formatacao.alinharAEsquerda(metrica.getTitulo(), LARGURA_DO_ROTULO)
                    + Formatacao.comDuasCasas(metrica.extrairDe(resultado)));
        }
    }
}

package org.example;

public class MenuDeConfiguracoes {

    private static final int OPCAO_VOLTAR = 0;
    private static final int QUANTIDADE_DE_OPCOES = 11;
    private static final int LIMITE_GERAL = 1_000_000;

    private final Configuracao configuracao;
    private final Teclado teclado;

    public MenuDeConfiguracoes(Configuracao configuracao, Teclado teclado) {
        this.configuracao = configuracao;
        this.teclado = teclado;
    }

    public void exibir() {
        int opcao;
        do {
            imprimirConfiguracoes();
            opcao = teclado.lerInteiro("Qual item deseja alterar? ", OPCAO_VOLTAR, QUANTIDADE_DE_OPCOES);
            alterar(opcao);
        } while (opcao != OPCAO_VOLTAR);
    }

    private void imprimirConfiguracoes() {
        System.out.println();
        System.out.println("CONFIGURAÇÕES ATUAIS");
        System.out.println(" 1) Tamanho da memória: " + configuracao.getTamanhoDaMemoria());
        System.out.println(" 2) Tamanho mínimo do processo: " + configuracao.getTamanhoMinimoDoProcesso());
        System.out.println(" 3) Tamanho máximo do processo: " + configuracao.getTamanhoMaximoDoProcesso());
        System.out.println(" 4) Duração da simulação (s): " + configuracao.getDuracaoEmSegundos());
        System.out.println(" 5) Processos gerados por segundo: " + configuracao.getProcessosPorSegundo());
        System.out.println(" 6) Remoções mínimas por segundo: " + configuracao.getRemocoesMinimasPorSegundo());
        System.out.println(" 7) Remoções máximas por segundo: " + configuracao.getRemocoesMaximasPorSegundo());
        System.out.println(" 8) Execuções por algoritmo: " + configuracao.getNumeroDeExecucoes());
        System.out.println(" 9) Semente base: " + configuracao.getSementeBase());
        System.out.println("10) Pausa do acompanhamento (ms): " + configuracao.getPausaEmMilissegundos());
        System.out.println("11) Restaurar valores padrão");
        System.out.println(" 0) Voltar");
    }

    private void alterar(int opcao) {
        switch (opcao) {
            case 1:
                configuracao.setTamanhoDaMemoria(lerValor(configuracao.getTamanhoMaximoDoProcesso(), LIMITE_GERAL));
                break;
            case 2:
                configuracao.setTamanhoMinimoDoProcesso(lerValor(1, configuracao.getTamanhoMaximoDoProcesso()));
                break;
            case 3:
                configuracao.setTamanhoMaximoDoProcesso(
                        lerValor(configuracao.getTamanhoMinimoDoProcesso(), configuracao.getTamanhoDaMemoria()));
                break;
            case 4:
                configuracao.setDuracaoEmSegundos(lerValor(1, LIMITE_GERAL));
                break;
            case 5:
                configuracao.setProcessosPorSegundo(lerValor(0, LIMITE_GERAL));
                break;
            case 6:
                configuracao.setRemocoesMinimasPorSegundo(lerValor(0, configuracao.getRemocoesMaximasPorSegundo()));
                break;
            case 7:
                configuracao.setRemocoesMaximasPorSegundo(
                        lerValor(configuracao.getRemocoesMinimasPorSegundo(), LIMITE_GERAL));
                break;
            case 8:
                configuracao.setNumeroDeExecucoes(lerValor(1, LIMITE_GERAL));
                break;
            case 9:
                configuracao.setSementeBase(lerValor(0, LIMITE_GERAL));
                break;
            case 10:
                configuracao.setPausaEmMilissegundos(lerValor(0, LIMITE_GERAL));
                break;
            case 11:
                restaurarPadroes();
                break;
            default:
                break;
        }
    }

    private int lerValor(int minimo, int maximo) {
        return teclado.lerInteiro("Novo valor (" + minimo + " a " + maximo + "): ", minimo, maximo);
    }

    private void restaurarPadroes() {
        Configuracao padrao = new Configuracao();
        configuracao.setTamanhoDaMemoria(padrao.getTamanhoDaMemoria());
        configuracao.setTamanhoMinimoDoProcesso(padrao.getTamanhoMinimoDoProcesso());
        configuracao.setTamanhoMaximoDoProcesso(padrao.getTamanhoMaximoDoProcesso());
        configuracao.setDuracaoEmSegundos(padrao.getDuracaoEmSegundos());
        configuracao.setProcessosPorSegundo(padrao.getProcessosPorSegundo());
        configuracao.setRemocoesMinimasPorSegundo(padrao.getRemocoesMinimasPorSegundo());
        configuracao.setRemocoesMaximasPorSegundo(padrao.getRemocoesMaximasPorSegundo());
        configuracao.setNumeroDeExecucoes(padrao.getNumeroDeExecucoes());
        configuracao.setSementeBase(padrao.getSementeBase());
        configuracao.setPausaEmMilissegundos(padrao.getPausaEmMilissegundos());
    }
}

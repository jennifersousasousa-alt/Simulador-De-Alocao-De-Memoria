package org.example;

import java.io.IOException;
import java.util.List;

public class Main {

    private static final String ARGUMENTO_DE_COMPARACAO = "--comparar";
    private static final String ARQUIVO_DE_RESUMO = "resumo.csv";
    private static final String ARQUIVO_DE_EXECUCOES = "execucoes.csv";
    private static final int OPCAO_SAIR = 0;
    private static final int OPCAO_COMPARAR = 1;
    private static final int OPCAO_ACOMPANHAR = 2;
    private static final int OPCAO_CONFIGURAR = 3;

    private final Configuracao configuracao = new Configuracao();
    private Teclado teclado;

    public static void main(String[] argumentos) {
        Main programa = new Main();
        if (pediuComparacaoDireta(argumentos)) {
            programa.compararAlgoritmos();
        } else {
            programa.iniciarMenu();
        }
    }

    private static boolean pediuComparacaoDireta(String[] argumentos) {
        return argumentos.length > 0 && ARGUMENTO_DE_COMPARACAO.equals(argumentos[0]);
    }

    private void iniciarMenu() {
        teclado = new Teclado();
        try {
            executarMenu();
        } catch (IllegalStateException erro) {
            System.out.println();
            System.out.println(erro.getMessage());
        }
    }

    private void executarMenu() {
        int opcao;
        do {
            imprimirMenu();
            opcao = teclado.lerInteiro("Escolha uma opção: ", OPCAO_SAIR, OPCAO_CONFIGURAR);
            executarOpcao(opcao);
        } while (opcao != OPCAO_SAIR);
    }

    private void imprimirMenu() {
        System.out.println();
        System.out.println("SIMULADOR DE ALOCAÇÃO DE MEMÓRIA");
        System.out.println("1) Comparar os quatro algoritmos (" + configuracao.getNumeroDeExecucoes() + " execuções cada)");
        System.out.println("2) Acompanhar uma simulação segundo a segundo");
        System.out.println("3) Alterar configurações");
        System.out.println("0) Sair");
    }

    private void executarOpcao(int opcao) {
        switch (opcao) {
            case OPCAO_COMPARAR:
                compararAlgoritmos();
                break;
            case OPCAO_ACOMPANHAR:
                acompanharSimulacao();
                break;
            case OPCAO_CONFIGURAR:
                new MenuDeConfiguracoes(configuracao, teclado).exibir();
                break;
            default:
                System.out.println("Encerrando o simulador.");
                break;
        }
    }

    private void compararAlgoritmos() {
        List<ResumoDoAlgoritmo> resumos = new ComparacaoDeAlgoritmos(configuracao).executar();
        Relatorio relatorio = new Relatorio(configuracao, resumos, System.out);
        relatorio.imprimirComparacao();
        salvarArquivos(relatorio);
    }

    private void salvarArquivos(Relatorio relatorio) {
        try {
            relatorio.salvarResumoCsv(ARQUIVO_DE_RESUMO);
            relatorio.salvarExecucoesCsv(ARQUIVO_DE_EXECUCOES);
            System.out.println();
            System.out.println("Arquivos gerados: " + ARQUIVO_DE_RESUMO + " e " + ARQUIVO_DE_EXECUCOES);
        } catch (IOException erro) {
            System.out.println("Não foi possível salvar os arquivos CSV: " + erro.getMessage());
        }
    }

    private void acompanharSimulacao() {
        TipoDeAlgoritmo tipo = escolherAlgoritmo();
        int maximo = configuracao.getNumeroDeExecucoes();
        int execucao = teclado.lerInteiro("Número da execução (1 a " + maximo + "): ", 1, maximo);
        new AcompanhamentoDaSimulacao(configuracao, tipo, execucao).executar();
    }

    private TipoDeAlgoritmo escolherAlgoritmo() {
        TipoDeAlgoritmo[] tipos = TipoDeAlgoritmo.values();
        System.out.println();
        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + ") " + tipos[i].getNome());
        }
        return tipos[teclado.lerInteiro("Escolha o algoritmo: ", 1, tipos.length) - 1];
    }
}

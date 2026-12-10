package org.example;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;

public class Relatorio {

    private static final String SEPARADOR_CSV = ";";
    private static final String MARCA_DE_UTF8 = "﻿";
    private static final int LARGURA_DO_ROTULO = 44;
    private static final int LARGURA_DA_COLUNA = 12;
    private static final double TOLERANCIA_DE_EMPATE = 1e-9;

    private final Configuracao configuracao;
    private final List<ResumoDoAlgoritmo> resumos;
    private final PrintStream saida;

    public Relatorio(Configuracao configuracao, List<ResumoDoAlgoritmo> resumos, PrintStream saida) {
        this.configuracao = configuracao;
        this.resumos = resumos;
        this.saida = saida;
    }

    public void imprimirComparacao() {
        imprimirCabecalho();
        imprimirTabelaDeMedias();
        imprimirTabelaDeDesvios();
        imprimirVencedores();
        imprimirFragmentacaoNosDescartes();
    }

    public void salvarResumoCsv(String caminho) throws IOException {
        try (PrintWriter arquivo = abrirArquivo(caminho)) {
            arquivo.println(juntarCampos("Algoritmo", "Métrica", "Média", "Desvio padrão"));
            for (ResumoDoAlgoritmo resumo : resumos) {
                escreverResumo(arquivo, resumo);
            }
        }
    }

    public void salvarExecucoesCsv(String caminho) throws IOException {
        try (PrintWriter arquivo = abrirArquivo(caminho)) {
            arquivo.println(cabecalhoDasExecucoes());
            for (ResumoDoAlgoritmo resumo : resumos) {
                for (ResultadoDaExecucao resultado : resumo.getExecucoes()) {
                    arquivo.println(linhaDaExecucao(resultado));
                }
            }
        }
    }

    private void imprimirCabecalho() {
        saida.println();
        saida.println("COMPARAÇÃO DOS ALGORITMOS DE ALOCAÇÃO DE MEMÓRIA");
        saida.println("Memória: " + configuracao.getTamanhoDaMemoria() + " unidades"
                + " | Duração: " + configuracao.getDuracaoEmSegundos() + " s"
                + " | Execuções por algoritmo: " + configuracao.getNumeroDeExecucoes()
                + " | Sementes: " + configuracao.sementeDaExecucao(1)
                + " a " + configuracao.sementeDaExecucao(configuracao.getNumeroDeExecucoes()));
    }

    private void imprimirTabelaDeMedias() {
        imprimirTituloDaTabela("Médias das execuções");
        for (final Metrica metrica : Metrica.values()) {
            imprimirLinha(metrica.getTitulo(), valoresDosResumos(resumo -> resumo.media(metrica)));
        }
    }

    private void imprimirTabelaDeDesvios() {
        imprimirTituloDaTabela("Desvios padrão das execuções");
        for (final Metrica metrica : Metrica.values()) {
            imprimirLinha(metrica.getTitulo(), valoresDosResumos(resumo -> resumo.desvioPadrao(metrica)));
        }
    }

    private void imprimirFragmentacaoNosDescartes() {
        imprimirTituloDaTabela("Fragmentação externa nos momentos de descarte");
        imprimirLinha("Total de descartes", valoresDosDescartes(RegistroDeDescartes::getQuantidade));
        imprimirLinha("Tamanho médio do processo descartado",
                valoresDosDescartes(RegistroDeDescartes::getTamanhoMedioDescartado));
        imprimirLinha("Memória livre total no descarte (média)",
                valoresDosDescartes(RegistroDeDescartes::getMemoriaLivreMedia));
        imprimirLinha("Maior bloco livre no descarte (média)",
                valoresDosDescartes(RegistroDeDescartes::getMaiorBlocoLivreMedio));
        imprimirLinha("Descartes com memória livre suficiente (%)",
                valoresDosDescartes(RegistroDeDescartes::getPercentualComMemoriaLivreSuficiente));
    }

    private void imprimirVencedores() {
        saida.println();
        saida.println("MELHOR ALGORITMO EM CADA MÉTRICA (pela média)");
        saida.println(linhaSeparadora());
        for (Metrica metrica : Metrica.values()) {
            saida.println(Formatacao.alinharAEsquerda(metrica.getTitulo(), LARGURA_DO_ROTULO)
                    + descreverVencedores(metrica));
        }
    }

    private String descreverVencedores(Metrica metrica) {
        double melhorMedia = encontrarMelhorMedia(metrica);
        List<String> vencedores = new ArrayList<>();
        for (ResumoDoAlgoritmo resumo : resumos) {
            if (Math.abs(resumo.media(metrica) - melhorMedia) < TOLERANCIA_DE_EMPATE) {
                vencedores.add(resumo.getAlgoritmo().getNome());
            }
        }
        return String.join(" / ", vencedores) + " (" + Formatacao.comDuasCasas(melhorMedia) + ")";
    }

    private double encontrarMelhorMedia(Metrica metrica) {
        double melhor = resumos.get(0).media(metrica);
        for (ResumoDoAlgoritmo resumo : resumos) {
            if (metrica.ehMelhor(resumo.media(metrica), melhor)) {
                melhor = resumo.media(metrica);
            }
        }
        return melhor;
    }

    private void imprimirTituloDaTabela(String titulo) {
        StringBuilder cabecalho = new StringBuilder(Formatacao.alinharAEsquerda("Métrica", LARGURA_DO_ROTULO));
        for (ResumoDoAlgoritmo resumo : resumos) {
            cabecalho.append(Formatacao.alinharADireita(resumo.getAlgoritmo().getNome(), LARGURA_DA_COLUNA));
        }
        saida.println();
        saida.println(titulo.toUpperCase(Formatacao.PORTUGUES));
        saida.println(linhaSeparadora());
        saida.println(cabecalho);
        saida.println(linhaSeparadora());
    }

    private void imprimirLinha(String rotulo, List<Double> valores) {
        StringBuilder linha = new StringBuilder(Formatacao.alinharAEsquerda(rotulo, LARGURA_DO_ROTULO));
        for (double valor : valores) {
            linha.append(Formatacao.alinharADireita(Formatacao.comDuasCasas(valor), LARGURA_DA_COLUNA));
        }
        saida.println(linha);
    }

    private String linhaSeparadora() {
        return Formatacao.repetir('-', LARGURA_DO_ROTULO + LARGURA_DA_COLUNA * resumos.size());
    }

    private List<Double> valoresDosResumos(ToDoubleFunction<ResumoDoAlgoritmo> extrator) {
        List<Double> valores = new ArrayList<>();
        for (ResumoDoAlgoritmo resumo : resumos) {
            valores.add(extrator.applyAsDouble(resumo));
        }
        return valores;
    }

    private List<Double> valoresDosDescartes(ToDoubleFunction<RegistroDeDescartes> extrator) {
        return valoresDosResumos(resumo -> extrator.applyAsDouble(resumo.getDescartes()));
    }

    private void escreverResumo(PrintWriter arquivo, ResumoDoAlgoritmo resumo) {
        for (Metrica metrica : Metrica.values()) {
            arquivo.println(juntarCampos(resumo.getAlgoritmo().getNome(), metrica.getTitulo(),
                    Formatacao.paraCsv(resumo.media(metrica)), Formatacao.paraCsv(resumo.desvioPadrao(metrica))));
        }
    }

    private String cabecalhoDasExecucoes() {
        List<String> campos = new ArrayList<>();
        campos.add("Algoritmo");
        campos.add("Execução");
        campos.add("Semente");
        for (Metrica metrica : Metrica.values()) {
            campos.add(metrica.getTitulo());
        }
        return String.join(SEPARADOR_CSV, campos);
    }

    private String linhaDaExecucao(ResultadoDaExecucao resultado) {
        List<String> campos = new ArrayList<>();
        campos.add(resultado.getAlgoritmo().getNome());
        campos.add(String.valueOf(resultado.getNumeroDaExecucao()));
        campos.add(String.valueOf(resultado.getSemente()));
        for (Metrica metrica : Metrica.values()) {
            campos.add(Formatacao.paraCsv(metrica.extrairDe(resultado)));
        }
        return String.join(SEPARADOR_CSV, campos);
    }

    private String juntarCampos(String... campos) {
        return String.join(SEPARADOR_CSV, campos);
    }

    private PrintWriter abrirArquivo(String caminho) throws IOException {
        PrintWriter arquivo = new PrintWriter(new OutputStreamWriter(new FileOutputStream(caminho), StandardCharsets.UTF_8));
        arquivo.print(MARCA_DE_UTF8);
        return arquivo;
    }
}

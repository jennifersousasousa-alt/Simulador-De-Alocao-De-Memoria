package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ResumoDoAlgoritmo {

    private final TipoDeAlgoritmo algoritmo;
    private final List<ResultadoDaExecucao> execucoes = new ArrayList<>();
    private final RegistroDeDescartes descartes = new RegistroDeDescartes();

    public ResumoDoAlgoritmo(TipoDeAlgoritmo algoritmo) {
        this.algoritmo = algoritmo;
    }

    public void adicionar(ResultadoDaExecucao resultado) {
        execucoes.add(resultado);
        descartes.acumular(resultado.getDescartes());
    }

    public double media(Metrica metrica) {
        if (execucoes.isEmpty()) {
            return 0;
        }
        return somar(metrica) / execucoes.size();
    }

    public double desvioPadrao(Metrica metrica) {
        if (execucoes.size() < 2) {
            return 0;
        }
        double media = media(metrica);
        double somaDosQuadrados = 0;
        for (ResultadoDaExecucao resultado : execucoes) {
            double diferenca = metrica.extrairDe(resultado) - media;
            somaDosQuadrados += diferenca * diferenca;
        }
        return Math.sqrt(somaDosQuadrados / (execucoes.size() - 1));
    }

    public TipoDeAlgoritmo getAlgoritmo() {
        return algoritmo;
    }

    public List<ResultadoDaExecucao> getExecucoes() {
        return Collections.unmodifiableList(execucoes);
    }

    public RegistroDeDescartes getDescartes() {
        return descartes;
    }

    private double somar(Metrica metrica) {
        double soma = 0;
        for (ResultadoDaExecucao resultado : execucoes) {
            soma += metrica.extrairDe(resultado);
        }
        return soma;
    }
}

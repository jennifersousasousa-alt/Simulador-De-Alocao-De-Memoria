package org.example;

import java.util.ArrayList;
import java.util.List;

public class ComparacaoDeAlgoritmos {

    private final Configuracao configuracao;

    public ComparacaoDeAlgoritmos(Configuracao configuracao) {
        this.configuracao = configuracao;
    }

    public List<ResumoDoAlgoritmo> executar() {
        List<ResumoDoAlgoritmo> resumos = new ArrayList<>();
        for (TipoDeAlgoritmo tipo : TipoDeAlgoritmo.values()) {
            resumos.add(executarTodasAsVezes(tipo));
        }
        return resumos;
    }

    private ResumoDoAlgoritmo executarTodasAsVezes(TipoDeAlgoritmo tipo) {
        ResumoDoAlgoritmo resumo = new ResumoDoAlgoritmo(tipo);
        for (int execucao = 1; execucao <= configuracao.getNumeroDeExecucoes(); execucao++) {
            resumo.adicionar(new Simulacao(configuracao, tipo, execucao).executarAteOFim());
        }
        return resumo;
    }
}

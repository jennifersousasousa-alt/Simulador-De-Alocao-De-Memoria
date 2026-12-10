package org.example;

public enum Metrica {

    PROCESSOS_ALOCADOS("Processos alocados", true) {
        @Override
        public double extrairDe(ResultadoDaExecucao resultado) {
            return resultado.getProcessosAlocados();
        }
    },
    PROCESSOS_DESCARTADOS("Processos descartados", false) {
        @Override
        public double extrairDe(ResultadoDaExecucao resultado) {
            return resultado.getProcessosDescartados();
        }
    },
    TAXA_DE_SUCESSO("Taxa de sucesso (%)", true) {
        @Override
        public double extrairDe(ResultadoDaExecucao resultado) {
            return resultado.getTaxaDeSucesso();
        }
    },
    OCUPACAO_MEDIA("Ocupação média da memória (%)", true) {
        @Override
        public double extrairDe(ResultadoDaExecucao resultado) {
            return resultado.getOcupacaoMedia();
        }
    },
    BLOCOS_LIVRES("Blocos livres (média)", false) {
        @Override
        public double extrairDe(ResultadoDaExecucao resultado) {
            return resultado.getBlocosLivresMedio();
        }
    },
    MAIOR_BLOCO_LIVRE("Maior bloco livre (média)", true) {
        @Override
        public double extrairDe(ResultadoDaExecucao resultado) {
            return resultado.getMaiorBlocoLivreMedio();
        }
    },
    BLOCOS_EXAMINADOS("Blocos examinados por tentativa", false) {
        @Override
        public double extrairDe(ResultadoDaExecucao resultado) {
            return resultado.getBlocosExaminadosPorTentativa();
        }
    };

    private final String titulo;
    private final boolean maiorEhMelhor;

    Metrica(String titulo, boolean maiorEhMelhor) {
        this.titulo = titulo;
        this.maiorEhMelhor = maiorEhMelhor;
    }

    public abstract double extrairDe(ResultadoDaExecucao resultado);

    public boolean ehMelhor(double valor, double referencia) {
        return maiorEhMelhor ? valor > referencia : valor < referencia;
    }

    public String getTitulo() {
        return titulo;
    }
}

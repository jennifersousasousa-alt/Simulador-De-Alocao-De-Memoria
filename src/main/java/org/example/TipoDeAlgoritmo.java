package org.example;

public enum TipoDeAlgoritmo {

    FIRST_FIT("First Fit") {
        @Override
        public AlgoritmoDeAlocacao criar() {
            return new FirstFit();
        }
    },
    NEXT_FIT("Next Fit") {
        @Override
        public AlgoritmoDeAlocacao criar() {
            return new NextFit();
        }
    },
    BEST_FIT("Best Fit") {
        @Override
        public AlgoritmoDeAlocacao criar() {
            return new BestFit();
        }
    },
    WORST_FIT("Worst Fit") {
        @Override
        public AlgoritmoDeAlocacao criar() {
            return new WorstFit();
        }
    };

    private final String nome;

    TipoDeAlgoritmo(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public abstract AlgoritmoDeAlocacao criar();
}

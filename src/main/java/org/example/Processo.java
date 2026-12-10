package org.example;

public class Processo {

    private final int id;
    private final int tamanho;

    public Processo(int id, int tamanho) {
        this.id = id;
        this.tamanho = tamanho;
    }

    public int getId() {
        return id;
    }

    public int getTamanho() {
        return tamanho;
    }

    public String getNome() {
        return "P" + id;
    }

    public String descrever() {
        return getNome() + " (" + tamanho + " un.)";
    }
}

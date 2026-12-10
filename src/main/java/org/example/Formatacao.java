package org.example;

import java.util.Locale;

public final class Formatacao {

    public static final Locale PORTUGUES = Locale.forLanguageTag("pt-BR");

    private Formatacao() {
    }

    public static String comDuasCasas(double valor) {
        return String.format(PORTUGUES, "%.2f", valor);
    }

    public static String paraCsv(double valor) {
        return String.format(PORTUGUES, "%.4f", valor);
    }

    public static String alinharAEsquerda(String texto, int largura) {
        return String.format("%-" + largura + "s", texto);
    }

    public static String alinharADireita(String texto, int largura) {
        return String.format("%" + largura + "s", texto);
    }

    public static String repetir(char caractere, int vezes) {
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < vezes; i++) {
            resultado.append(caractere);
        }
        return resultado.toString();
    }
}

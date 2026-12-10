package org.example;

import java.util.Scanner;

public class Teclado {

    private final Scanner leitor = new Scanner(System.in);

    public int lerInteiro(String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            Integer valor = converterParaInteiro(lerLinha());
            if (valor != null && valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.println("Valor inválido. Digite um número inteiro entre " + minimo + " e " + maximo + ".");
        }
    }

    private String lerLinha() {
        if (!leitor.hasNextLine()) {
            throw new IllegalStateException("A entrada do teclado foi encerrada.");
        }
        return leitor.nextLine().trim();
    }

    private Integer converterParaInteiro(String texto) {
        try {
            return Integer.valueOf(texto);
        } catch (NumberFormatException erro) {
            return null;
        }
    }
}

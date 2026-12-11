package com.study.rag;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
        String pdfPageText = """
                Aula 04 - Estruturas de Dados em C e Java.
                Ponteiros permitem acesso direto à memória, enquanto referências
                em Java são gerenciadas automaticamente pela JVM.
                """;

        String userQuestion = "ponteiros";

        // 1. Conta caracteres para controle de tamanho dos blocos (chunks)
        int totalCharacters = pdfPageText.length();
        System.out.println("Total de caracteres extraídos: " + totalCharacters);

        // 2. Busca sem diferenciação de maiúsculas/minúsculas
        boolean found = pdfPageText.toLowerCase().contains(userQuestion.toLowerCase());

        if (found) {
            System.out.println("Trecho relevante encontrado para: " + userQuestion);
        } else {
            System.out.println("Nenhum trecho encontrado para: " + userQuestion);
        }
    }
}
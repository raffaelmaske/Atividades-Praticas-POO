package Atividades2;

import java.util.Random;
import java.util.Scanner;

public class JogoDaForca {
    public static void main(String[] args) {
        // Vetor com 5 palavras
        String[] palavras = {"java", "programa", "forca", "computador", "codigo"};

        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        // Sorteia uma palavra
        String palavraSecreta = palavras[rand.nextInt(palavras.length)];
        char[] progresso = new char[palavraSecreta.length()];

        // Preenche com "_"
        for (int i = 0; i < progresso.length; i++) {
            progresso[i] = '_';
        }

        int erros = 0;
        int maxErros = 5;

        System.out.println("=== JOGO DA FORCA ===");
        System.out.println("Tente adivinhar a palavra secreta!");
        System.out.println("Voce pode errar no maximo " + maxErros + " vezes.");

        // Loop do jogo
        while (erros < maxErros && new String(progresso).contains("_")) {
            System.out.println("\nPalavra: " + new String(progresso));
            System.out.print("Digite uma letra: ");
            char letra = sc.next().toLowerCase().charAt(0);

            boolean acertou = false;
            for (int i = 0; i < palavraSecreta.length(); i++) {
                if (palavraSecreta.charAt(i) == letra) {
                    progresso[i] = letra;
                    acertou = true;
                }
            }

            if (!acertou) {
                erros++;
                System.out.println("Letra incorreta! Restam " + (maxErros - erros) + " tentativas.");
            } else {
                System.out.println("Boa! A letra existe na palavra.");
            }
        }

        // Resultado final
        if (new String(progresso).equals(palavraSecreta)) {
            System.out.println("\nParabens! Voce descobriu a palavra: " + palavraSecreta);
        } else {
            System.out.println("\nVoce perdeu! A palavra era: " + palavraSecreta);
        }

        sc.close();
    }
}

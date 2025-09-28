package Atividades2;

import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Random rand = new Random();
        int numeroSecreto = rand.nextInt(100);
        Scanner sc = new Scanner(System.in);
        int tentativas = 0;
        int limiteDeTentativas = 5;
        int contador = 1;

        System.out.println("Bem vindo ao jogo de adivinhação!");
        System.out.println("Tente adivinhar um numero de 1 ate 99");

        while (tentativas < limiteDeTentativas) {
            System.out.println("Digite o seu " + contador + " palpite: ");
            int palpite = sc.nextInt();
            tentativas++;
            contador++;

            if (palpite == numeroSecreto) {
                System.out.println("Parabens vc acertou o numero secreto!!!");
                break;
            } else if (palpite < numeroSecreto) {
                System.out.println("Numero secreto é maior!");
            } else {
                System.out.println("Numero secreto é menor");
            }
            if (tentativas == limiteDeTentativas && numeroSecreto != 0) {
                System.out.println("Voçe nao conseguiu adivinhar o numero!!!");
                System.out.println("|-----------------------|");
                System.out.println("|O numero secreto é ????|");
                System.out.println("|-----------" + numeroSecreto + "----------|");
                System.out.println("|-----------------------|");
            }

        }
        sc.close();
    }
}

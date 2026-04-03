package dev.lory24.lezioneuno;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        // Dichiarazione delle variabili/oggetti
        double numero1;
        double numero2;
        double somma;
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.print("Inserisci primo numero > ");
        numero1 = scanner.nextInt();

        System.out.print("Inserisci secondo numero > ");
        numero2 = scanner.nextInt();

        // Calcola la somma
        somma = numero1 + numero2;

        // Scrivi il risultato
        System.out.println("Somma: " + somma);
    }
}

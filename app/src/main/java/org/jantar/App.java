package org.jantar;

import java.util.concurrent.Semaphore;

public class App {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";

    public static void main(String[] args) {
        int numFilosofos = 8;
        Semaphore[] garfos = new Semaphore[numFilosofos];
        Semaphore mutex = new Semaphore(1);
        FilosofosV3[] filosofos = new FilosofosV3[numFilosofos];

        for (int i = 0; i < numFilosofos; i++) {
            garfos[i] = new Semaphore(1);
        }

        for (int i = 0; i < numFilosofos; i++) {
            Semaphore garfoDireito = garfos[i];
            Semaphore garfoEsquerdo = garfos[(i + 1) % numFilosofos];

            filosofos[i] = new FilosofosV3(i, garfoDireito, garfoEsquerdo);
            new Thread(filosofos[i]::run).start();
        }

        try {
            System.out.print("\033[H\033[2J");
            
            while (true) {
                System.out.print("\033[H");
                
                System.out.println("=== DINING PHILOSOPHERS MONITOR ===");
                System.out.println("-----------------------------------------------------------------------");
                
                for (int i = 0; i < numFilosofos; i++) System.out.printf("| Phil %d\t", i);
                System.out.println("|");

                for (int i = 0; i < numFilosofos; i++) {
                    Status s = filosofos[i].status;
                    String color = (s == Status.COMENDO) ? GREEN : (s == Status.FAMINTO ? RED : RESET);
                    System.out.printf("| " + color + "%-8s" + RESET + "\t", s);
                }
                System.out.println("|");

                System.out.println("-----------------------------------------------------------------------");

                for (int i = 0; i < numFilosofos; i++) System.out.printf("| Fork %d\t", i);
                System.out.println("|");

                for (int i = 0; i < numFilosofos; i++) {
                    boolean isAvailable = garfos[i].availablePermits() > 0;
                    String label = isAvailable ? "FREE" : "HELD";
                    String color = isAvailable ? GREEN : RED;
                    System.out.printf("| " + color + "%-8s" + RESET + "\t", label);
                }
                System.out.println("|");

                System.out.println("-----------------------------------------------------------------------");
                
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
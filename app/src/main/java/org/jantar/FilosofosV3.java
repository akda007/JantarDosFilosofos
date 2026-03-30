package org.jantar;

import java.util.concurrent.Semaphore;

public class FilosofosV3 extends Thread {
    private final int id;
    public volatile Status status;
    private final Semaphore garfoDireito;
    private final Semaphore garfoEsquerdo;

    public FilosofosV3(int id, Semaphore garfoDireito, Semaphore garfoEsquerdo) {
        this.id = id;
        this.status = Status.PENSANDO;
        this.garfoDireito = garfoDireito;
        this.garfoEsquerdo = garfoEsquerdo;
    }    

    public void run() {
        while (true) {
            pensar();
            try {
                pegarGarfos();
                comer();
                soltarGarfos();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void pensar() {
        this.status = Status.PENSANDO;
        try {
            Thread.sleep((long) (Math.random() * 1000) + 500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void pegarGarfos() throws InterruptedException {
        this.status = Status.FAMINTO;
        
        if (id % 2 == 0) {
            garfoDireito.acquire();
            garfoEsquerdo.acquire();
        } else {
            garfoEsquerdo.acquire();
            garfoDireito.acquire();
        }
    }

    private void comer() throws InterruptedException {
        this.status = Status.COMENDO;
        Thread.sleep(2000);
    }

    private void soltarGarfos() {
        garfoDireito.release();
        garfoEsquerdo.release();
    }
}
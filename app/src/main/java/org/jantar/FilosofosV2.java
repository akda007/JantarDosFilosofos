package org.jantar;

import java.util.concurrent.Semaphore;


public class FilosofosV2 extends Thread {
    private final int id;
    public Status status;
    private final Semaphore garfoDireito;
    private final Semaphore garfoEsquerdo;
 
    public FilosofosV2(int id, Semaphore garfoDireito, Semaphore garfoEsquerdo) {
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
    }

    private void pegarGarfos() throws InterruptedException {
        status = Status.FAMINTO;
        garfoDireito.acquire();
        garfoEsquerdo.acquire();
    }

    private void comer() throws InterruptedException {
        status = Status.COMENDO;
        Thread.sleep(2000);
    }

    private void soltarGarfos() {
        garfoDireito.release();
        garfoEsquerdo.release();
    }
}

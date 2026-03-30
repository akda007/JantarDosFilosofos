package org.jantar;

import java.util.concurrent.Semaphore;


public class FilosofosV1 extends Thread {
    private final int id;
    public Status status;
    private final Semaphore garfoDireito;
    private final Semaphore garfoEsquerdo;
    private final Semaphore mutex;

 
    public FilosofosV1(int id, Semaphore garfoDireito, Semaphore garfoEsquerdo, Semaphore mutex) {
        this.id = id;
        this.status = Status.PENSANDO;
        this.garfoDireito = garfoDireito;
        this.garfoEsquerdo = garfoEsquerdo;
        this.mutex = mutex;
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
        try {
            mutex.acquire();
            this.status = Status.PENSANDO;
            mutex.release();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void pegarGarfos() throws InterruptedException {
        mutex.acquire();
        status = Status.FAMINTO;
        garfoDireito.acquire();
        garfoEsquerdo.acquire();
        mutex.release();
    }

    private void comer() throws InterruptedException {
        mutex.acquire();
        status = Status.COMENDO;
        Thread.sleep(2000);
        mutex.release();
    }

    private void soltarGarfos() {
        garfoDireito.release();
        garfoEsquerdo.release();
    }
}

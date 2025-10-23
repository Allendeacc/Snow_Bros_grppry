package Hilos;

import Entidades.Bro.Bro;

public class HiloJugador extends Thread{
    private Bro bro;

    public HiloJugador(){
        bro = null;
    }

    public void setBro(Bro bro){
        this.bro = bro;
    }

    public void run(){
        while(true){
                try {
                    bro.moverse(1);
                    sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

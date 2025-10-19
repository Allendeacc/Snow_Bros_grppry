package Hilos;

import Entidades.Bro.Bro;

public class HiloJugador extends Thread{
    private Bro bro;

    public HiloJugador(){
        bro = null;
        try {
            wait();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    public void setBro(Bro bro){
        this.bro = bro;
    }

    public void run(){
        bro.accionar();  // o moverse() 
    }
}

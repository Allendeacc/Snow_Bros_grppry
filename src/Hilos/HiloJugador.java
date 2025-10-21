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

    @Override
    public void run(){
        while(true){
            bro.moverse(5);  // o moverse() 
            System.out.println("hilo");
            synchronized(this){
                try {
                    sleep(100);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }
    }
}

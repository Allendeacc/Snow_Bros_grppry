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
        bro.accionar();  // o moverse() 
    }
}

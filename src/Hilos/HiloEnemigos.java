package Hilos;

import Entidades.Enemigos.Enemigo;
import Juego.Nivel.Nivel;

public class HiloEnemigos extends Thread{
    
    private final Nivel nivel;

    public HiloEnemigos(Nivel nivel){
        this.nivel = nivel;
    }

    @Override
    public void run(){
        while(true){
            for (Enemigo enemigo : nivel.getEnemigos()) {
                enemigo.accionar();
            }
            try {
                sleep(1000); // TODO: ver valores
            } catch (InterruptedException ex) {
            }
        }
    }
    
}

package Hilos;

import Entidades.Enemigos.Enemigo;
import Juego.Nivel.Nivel;

public class HiloEnemigos extends Thread{
    
    private Nivel nivel;

    public HiloEnemigos(Nivel nivel){
        this.nivel = nivel;
    }

    public void run(){
        for (Enemigo enemigo : nivel.getEnemigos()) {
            enemigo.accionar();
        }
        sleep(500); // TODO: ver valores
    }
    
}

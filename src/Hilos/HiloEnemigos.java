package Hilos;

import Juego.Nivel;
import Entidades.Enemigos.Enemigo;

public class HiloEnemigos extends Thread{
    
    private Nivel nivel;

    public HiloEnemigos(Nivel nivel){
        this.nivel = nivel;
    }

    public void run(){
        for (Enemigo enemigo : nivel.getEnemigos()) {
            enemigo.accionar();
        }
    }
    
}

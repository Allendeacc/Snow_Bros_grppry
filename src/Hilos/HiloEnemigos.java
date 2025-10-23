package Hilos;

import Entidades.Enemigos.Enemigo;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class HiloEnemigos extends Thread{
    
    private final Nivel nivel;

    public HiloEnemigos(Nivel nivel){
        this.nivel = nivel;
    }

    @Override
    public void run(){
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
        while(true){
            for (Enemigo enemigo : nivel.getEnemigos()) {
                enemigo.accionar();
            }
            try {
                sleep(obtenerTiempoRestante(proximoIntervaloAccion));
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException ex) {
            }
        }
    }

    private long obtenerTiempoRestante(double proximoIntervaloAccion){
        double tiempoRestante = proximoIntervaloAccion - System.nanoTime();
        tiempoRestante/=1000000;

        if(tiempoRestante < 0){
            tiempoRestante = 0;
        }

        return (long) tiempoRestante;
    }
    
}

package Hilos;

import Entidades.Enemigos.Enemigo;

import java.util.Collection;

import Entidades.Entidad;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class HiloEnemigos extends Thread{
    
    private Nivel nivel;

    public HiloEnemigos(Nivel nivel){
        this.nivel = nivel;
    }

    @Override
    public void run(){
        Collection<Enemigo> enemigos = new java.util.ArrayList<>(nivel.getEnemigos());
        while(true){
            for(Enemigo enemigo : enemigos){
                enemigo.accionar();
            }
            double intervaloAccion = 1000000000/ConstantesVista.FPS;
            double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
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
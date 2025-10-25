package Hilos;

import Entidades.Enemigos.Enemigo;

import java.util.Collection;

import Entidades.Entidad;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class HiloMoviblesColisionantes extends Thread{
    
    private Nivel nivel;

    public HiloMoviblesColisionantes(Nivel nivel){
        this.nivel = nivel;
    }

    @Override
    public void run(){
        while(true){
            Collection<MovibleColisionante> movibles = new java.util.ArrayList<>(nivel.getMovibleColisionantes());
            for (MovibleColisionante movibleColisionante : movibles){
                if(!nivel.getEnemigos().contains(movibleColisionante)){
                    movibleColisionante.accionar();
                }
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

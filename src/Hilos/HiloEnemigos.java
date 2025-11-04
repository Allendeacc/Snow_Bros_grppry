package Hilos;

import Entidades.Enemigos.Enemigo;

import java.util.ArrayList;
import java.util.Collection;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class HiloEnemigos extends Hilo{
    
    private Nivel nivel;

    public HiloEnemigos(Nivel nivel){
        super();
        this.nivel = nivel;
        durmiendo = false;
    }

    @Override
    public void run(){
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
        while(!destruir){
            if (!durmiendo) {
                Collection<Enemigo> enemigos = new ArrayList<>(nivel.getEnemigos().values());
                for(Enemigo enemigo : enemigos){
                    enemigo.accionar();
                }
            }
            try {
                long tiempoRestante = obtenerTiempoRestante(proximoIntervaloAccion);
                if(tiempoRestante>0){
                    sleep(tiempoRestante);
                }
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException ex) {
            }
        }
    }
}
package Hilos;

import Entidades.Enemigos.Enemigo;

import java.util.ArrayList;
import java.util.Collection;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class HiloEnemigos extends Thread{
    
    private Nivel nivel;
    private boolean durmiendo;
    private boolean destruir;

    public HiloEnemigos(Nivel nivel){
        this.nivel = nivel;
        durmiendo = false;
    }

    @Override
    public void run(){
        while(!destruir){
                if (!durmiendo) {
                    Collection<Enemigo> enemigos = new ArrayList<>(nivel.getEnemigos().values());
                    for(Enemigo enemigo : enemigos){
                        enemigo.accionar();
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

    public void pausar(){ 
        durmiendo = true;
    }

    public void reanudar(){ 
        durmiendo = false;
    }

    public void destruir(){
        destruir = true;
    }
    
}
package Hilos;

import java.util.Collection;
import java.util.LinkedList;

import Efectos.Efecto;
import Juego.Nivel.Nivel;

public class HiloEfectos extends Thread{

    private static final long sleepTimeInMilliSeconds = 1000;

    private Nivel nivel;
    private Collection<Efecto> efectos;
    private boolean durmiendo;

    public HiloEfectos(Nivel nivel){
        durmiendo = true;
        this.nivel = nivel;
        efectos = new LinkedList<>();
    }

    public void run(){
        while(true){
            try {
                if (efectos.isEmpty()) {
                    durmiendo = true; 
                    synchronized (this) {
                        wait(); // pausar si no hay efectos
                    }
                }

                for (Efecto efecto : efectos) {
                    efecto.decrementarTiempo();
                }
                sleep(sleepTimeInMilliSeconds);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void agregarEfecto(Efecto efecto){
        efectos.add(efecto);
        efecto.aplicarEfecto();
        
        if (durmiendo) {
            durmiendo = false; 
            synchronized (this) {
                notify(); //despertar hilo en caso de estar durmiendo
            }
        }
    }

    public void eliminarEfecto(Efecto efecto){
        efectos.remove(efecto);
        efecto.eliminarEfecto();
    }
}

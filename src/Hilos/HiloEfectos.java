package Hilos;

import Efectos.Efecto;
import Grafica.ConstantesVista;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;

public class HiloEfectos extends Thread{
    private Collection<Efecto> efectos;
    private boolean durmiendo;

    public HiloEfectos(){
        durmiendo = true;
        efectos = new CopyOnWriteArrayList<>();
    }

    public void run(){
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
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
                sleep(obtenerTiempoRestante(proximoIntervaloAccion));
                proximoIntervaloAccion += intervaloAccion;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void agregarEfecto(Efecto efecto){
        efectos.add(efecto);
        efecto.aplicarEfecto();
        efecto.agregarHiloEfectos(this);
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

    private long obtenerTiempoRestante(double proximoIntervaloAccion){
        double tiempoRestante = proximoIntervaloAccion - System.nanoTime();
        tiempoRestante/=1000000;

        if(tiempoRestante < 0){
            tiempoRestante = 0;
        }

        return (long) tiempoRestante;
    }
}

package Hilos;

import Efectos.Efecto;
import Entidades.PowerUps.PowerUp;
import Grafica.ConstantesVista;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class HiloEfectosPowerUps extends Thread{
    private ConcurrentHashMap<Character,Efecto> efectos;
    private Collection<PowerUp> powerUps;
    private boolean durmiendo;
    private boolean destruir;

    public HiloEfectosPowerUps(){
        durmiendo = true;
        destruir = false;
        efectos = new ConcurrentHashMap<>();
        powerUps = new CopyOnWriteArrayList<>();
    }

    public void run(){
        while(!destruir){
            double intervaloAccion = 1000000000/ConstantesVista.FPS;
            double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
            try {
                if (efectos.isEmpty() && powerUps.isEmpty()) {
                    durmiendo = true; 
                    synchronized (this) {
                        wait(); // pausar hilo si no hay efectos ni powerUps
                    }
                } else {
                    for (Efecto efecto : efectos.values()) {
                        efecto.decrementarTiempo();
                    }
                    for(PowerUp powerUp : powerUps){
                        powerUp.decrementarTiempo();
                    }
                    sleep(obtenerTiempoRestante(proximoIntervaloAccion));
                    proximoIntervaloAccion += intervaloAccion;
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void agregarEfecto(Efecto efecto, Character identificadorEfecto){
        if(efectos.containsKey(identificadorEfecto)){
            efectos.get(identificadorEfecto).eliminarEfecto();
        }
        efectos.put(identificadorEfecto, efecto);
        efecto.aplicarEfecto();
        efecto.agregarHiloEfectosPowerUps(this);
        if (durmiendo) {
            durmiendo = false; 
            synchronized (this) {
                notify(); //despertar hilo en caso de estar durmiendo
            }
        }
    }

    public void agregarPowerUp(PowerUp powerUp){
        powerUps.add(powerUp);
        powerUp.agregarHiloEfectosPowerUps(this);
        if (durmiendo) {
            durmiendo = false; 
            synchronized (this) {
                notify(); //despertar hilo en caso de estar durmiendo
            }
        }

    }

    public void eliminarEfecto(Efecto efecto){
        Character aBorrar = null;
        for (Character key : efectos.keySet()) {
            if (efectos.get(key)==efecto){
                aBorrar = key;
                break;
            }
        }
        if (aBorrar != null) { efectos.remove(aBorrar); }
        efecto.eliminarEfecto();
    }

    public void eliminarPowerUp(PowerUp powerUp){
        powerUps.remove(powerUp);
        powerUp.eliminarse();
    }

    public void destruir(){
        destruir = true;
        if (durmiendo) {
            durmiendo = false; 
            synchronized (this) {
                notify(); //despertar hilo en caso de estar durmiendo
            }
        }
    }

    public void purgarEfectos(){
        for (Efecto efecto : efectos.values()) {
            efecto.eliminarEfecto();
        }
        efectos = new ConcurrentHashMap<>();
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

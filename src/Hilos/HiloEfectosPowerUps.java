package Hilos;

import Efectos.Efecto;
import Entidades.PowerUps.PowerUp;
import Grafica.ConstantesVista;
import Juego.Nivel.ConstantesEntidades;
import Juego.Nivel.Nivel;
import Observers.ObserverEfectos;

import java.util.Collection;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class HiloEfectosPowerUps extends Hilo{
    private ConcurrentHashMap<Character,Efecto> efectos;
    private Collection<PowerUp> powerUps;
    private Nivel nivel;
    private ObserverEfectos observerEfectoVerde;
    private ObserverEfectos observerEfectoAzul;
    private ObserverEfectos observerEfectoRojo;

    public HiloEfectosPowerUps(Nivel nivel){
        super();
        this.nivel = nivel;
        durmiendo = true;
        efectos = new ConcurrentHashMap<>();
        powerUps = new CopyOnWriteArrayList<>();
    }

    @Override
    public void run(){
        if (observerEfectoVerde == null || observerEfectoAzul == null || observerEfectoRojo == null ){
            observerEfectoAzul = nivel.getObserverEfectoAzul();
            observerEfectoVerde = nivel.getObserverEfectoVerde();
            observerEfectoRojo = nivel.getObserverEfectoRojo();
        }
        double intervaloAccion = 1000000000/ConstantesVista.FPS;
        double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
        while(!destruir){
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
                    
                    long tiempoRestante = obtenerTiempoRestante(proximoIntervaloAccion);
                    if(tiempoRestante>0){
                        sleep(tiempoRestante);
                    }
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
        else {
            switch (identificadorEfecto){
                case ConstantesEntidades.pocionVerde-> {actualizarObserverVerde();}
                case ConstantesEntidades.pocionAzul-> {actualizarObserverAzul();}
                case ConstantesEntidades.pocionRoja-> {actualizarObserverRojo();}
            }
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
        if (aBorrar != null) {
            efectos.remove(aBorrar);
            actualizarHintVisual(aBorrar);
        }
        efecto.eliminarEfecto();
    }

    public void eliminarPowerUp(PowerUp powerUp){
        powerUps.remove(powerUp);
        powerUp.eliminarse();
    }

    public void purgarEfectos(){
        for (Entry<Character, Efecto> entrada : efectos.entrySet()) {
            entrada.getValue().eliminarEfecto();
            actualizarHintVisual(entrada.getKey());
        }
        efectos.clear();
    }

    public void actualizarObserverAzul(){
        observerEfectoAzul.actualizar();
    }

    public void actualizarObserverVerde(){
        observerEfectoVerde.actualizar();
    }

    public void actualizarObserverRojo(){
        observerEfectoRojo.actualizar();
    }

    private void actualizarHintVisual(Character identificadorEfecto) {
        switch (identificadorEfecto) {
            case ConstantesEntidades.pocionVerde -> {
                if (observerEfectoVerde != null)
                    observerEfectoVerde.actualizar();
            }
            case ConstantesEntidades.pocionAzul -> {
                if (observerEfectoAzul != null)
                    observerEfectoAzul.actualizar();
            }
            case ConstantesEntidades.pocionRoja -> {
                if (observerEfectoRojo != null)
                    observerEfectoRojo.actualizar();
            }
        }
    }
}

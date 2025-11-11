package Hilos;

import Efectos.Efecto;
import Efectos.EfectoDetenerEnemigos;
import Efectos.EfectoMasDanio;
import Efectos.EfectoVelocidad;
import Entidades.PowerUps.PowerUp;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Observers.ObserverEfectos;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;

public class HiloEfectosPowerUps extends Hilo{
    private Collection<PowerUp> powerUps;
    private Nivel nivel;
    private EfectoDetenerEnemigos efectoDetenerEnemigos;
    private EfectoMasDanio efectoMasDanio;
    private EfectoVelocidad efectoVelocidad;
    private ObserverEfectos observerEfectoVerde;
    private ObserverEfectos observerEfectoAzul;
    private ObserverEfectos observerEfectoRojo;

    public HiloEfectosPowerUps(Nivel nivel){
        super();
        this.nivel = nivel;
        durmiendo = true;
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
                if ((efectoDetenerEnemigos == null && efectoMasDanio == null && efectoVelocidad == null) && powerUps.isEmpty()) {
                    durmiendo = true; 
                    synchronized (this) {
                        wait(); // pausar hilo si no hay efectos ni powerUps
                    }
                } else {
                    decrementarTiempoEfectos();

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

    public void agregarEfectoDetenerEnemigos(EfectoDetenerEnemigos efectoDetenerEnemigos){
        this.efectoDetenerEnemigos = efectoDetenerEnemigos;
        actualizarObserverVerde();

        efectoDetenerEnemigos.aplicarEfecto();
        efectoDetenerEnemigos.agregarHiloEfectosPowerUps(this);

        despertarElHilo();
    }

    public void agregarEfectoVelocidad(EfectoVelocidad efectoVelocidad){
        this.efectoVelocidad = efectoVelocidad;
        actualizarObserverAzul();

        this.efectoVelocidad.aplicarEfecto();
        this.efectoVelocidad.agregarHiloEfectosPowerUps(this);

        despertarElHilo();
    }

    public void agregarEfectoMasDanio(EfectoMasDanio efectoMasDanio){
        this.efectoMasDanio = efectoMasDanio;
        actualizarObserverRojo();

        this.efectoMasDanio.aplicarEfecto();
        this.efectoMasDanio.agregarHiloEfectosPowerUps(this);

        despertarElHilo();
    }

    public void agregarPowerUp(PowerUp powerUp){
        powerUps.add(powerUp);
        powerUp.agregarHiloEfectosPowerUps(this);
        despertarElHilo();
    }

    public synchronized void eliminarEfecto(Efecto efecto){

        if(efectoDetenerEnemigos != null && efectoDetenerEnemigos.getID() == efecto.getID()){
            efectoDetenerEnemigos = null;
            observerEfectoVerde.actualizar();

        } else if (efectoMasDanio != null && efectoMasDanio.getID() == efecto.getID()){
            efectoMasDanio = null;
            observerEfectoRojo.actualizar();

        } else if (efectoVelocidad != null && efectoVelocidad.getID() == efecto.getID()){
            efectoVelocidad = null;
            observerEfectoAzul.actualizar();
        }

        efecto.eliminarEfecto();
    }

    public void eliminarPowerUp(PowerUp powerUp){
        powerUps.remove(powerUp);
        powerUp.eliminarse();
    }

    public void purgarEfectos(){
        if(efectoDetenerEnemigos != null){
            efectoDetenerEnemigos = null;
            observerEfectoVerde.actualizar();

        } else if (efectoMasDanio != null){
            efectoMasDanio = null;
            observerEfectoRojo.actualizar();

        } else if (efectoVelocidad != null){
            efectoVelocidad = null;
            observerEfectoAzul.actualizar();
        }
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

    private void decrementarTiempoEfectos(){
        if(efectoDetenerEnemigos!=null) efectoDetenerEnemigos.decrementarTiempo();
        if(efectoMasDanio!=null) efectoMasDanio.decrementarTiempo();
        if(efectoVelocidad!=null) efectoVelocidad.decrementarTiempo();
    }

    private void despertarElHilo(){
        if (durmiendo) {
            durmiendo = false; 
            synchronized (this) {
                notify(); //despertar hilo en caso de estar durmiendo
            }
        }
    }
}

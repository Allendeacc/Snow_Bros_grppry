package Hilos;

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
    private final Collection<PowerUp> powerUps;
    private final Nivel nivel;
    private EfectoDetenerEnemigos efectoDetenerEnemigos;
    private EfectoMasDanio efectoMasDanio;
    private EfectoVelocidad efectoVelocidad;
    private ObserverEfectos observerEfectoVerde, observerEfectoAzul, observerEfectoRojo;

    public HiloEfectosPowerUps(Nivel nivel){
        super();
        this.nivel = nivel;
        durmiendo = true;
        powerUps = new CopyOnWriteArrayList<>();
    }

    @Override
    public void run() {
        if (observerEfectoVerde == null || observerEfectoAzul == null || observerEfectoRojo == null) {
            observerEfectoAzul = nivel.getObserverEfectoAzul();
            observerEfectoVerde = nivel.getObserverEfectoVerde();
            observerEfectoRojo = nivel.getObserverEfectoRojo();
        }

        long intervalo = (long) (1000.0 / ConstantesVista.FPS); // en milisegundos
        while (!destruir) {
            try {
                if (!durmiendo){
                    boolean hayEfectos = (efectoDetenerEnemigos != null || efectoMasDanio != null || efectoVelocidad != null);
                    boolean hayPowerUps = !powerUps.isEmpty();
    
                    if (!hayEfectos && !hayPowerUps) {
                        durmiendo = true;
                        synchronized (this) {
                            //wait();
                        }
                    } else {
                        decrementarTiempoEfectos();
                        for (PowerUp powerUp : powerUps) {
                            powerUp.decrementarTiempo();
                        }
                    }
    
                    Thread.sleep(intervalo);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


    public synchronized void agregarEfectoDetenerEnemigos(EfectoDetenerEnemigos efectoDetenerEnemigos){
        // si ya había un efecto activo, elimínalo antes de reemplazar
        if (this.efectoDetenerEnemigos != null) eliminarEfectoDetenerEnemigos();
        this.efectoDetenerEnemigos = efectoDetenerEnemigos;
        actualizarObserverVerde();

        efectoDetenerEnemigos.aplicarEfecto();
        efectoDetenerEnemigos.agregarHiloEfectosPowerUps(this);

        despertarElHilo();
    }

    public synchronized void agregarEfectoVelocidad(EfectoVelocidad efectoVelocidad){
        if (this.efectoVelocidad != null) eliminarEfectoVelocidad();
        this.efectoVelocidad = efectoVelocidad;
        actualizarObserverAzul();

        this.efectoVelocidad.aplicarEfecto();
        this.efectoVelocidad.agregarHiloEfectosPowerUps(this);

        despertarElHilo();
    }

    public synchronized void agregarEfectoMasDanio(EfectoMasDanio efectoMasDanio){
        if (this.efectoMasDanio != null) eliminarEfectoMasDanio();
        this.efectoMasDanio = efectoMasDanio;
        actualizarObserverRojo();

        this.efectoMasDanio.aplicarEfecto();
        this.efectoMasDanio.agregarHiloEfectosPowerUps(this);

        despertarElHilo();
    }

    public synchronized void agregarPowerUp(PowerUp powerUp){
        powerUps.add(powerUp);
        powerUp.agregarHiloEfectosPowerUps(this);
        despertarElHilo();
    }

    public synchronized void eliminarEfectoMasDanio(){
        if (efectoMasDanio != null) {
            efectoMasDanio.eliminarEfecto();
            efectoMasDanio = null;
        }
        if (observerEfectoRojo != null) observerEfectoRojo.actualizar();
    }

    public synchronized void eliminarEfectoVelocidad(){
        if (efectoVelocidad != null) {
            efectoVelocidad.eliminarEfecto();
            efectoVelocidad = null;
        }
        if (observerEfectoAzul != null) observerEfectoAzul.actualizar();
    }

    public synchronized void eliminarEfectoDetenerEnemigos(){
        if (efectoDetenerEnemigos != null) {
            efectoDetenerEnemigos.eliminarEfecto();
            efectoDetenerEnemigos = null;
        }
        if (observerEfectoVerde != null) observerEfectoVerde.actualizar();
    }

    public void eliminarPowerUp(PowerUp powerUp){
        powerUps.remove(powerUp);
        powerUp.eliminarse();
    }

    public void purgarEfectos(){
        if (efectoDetenerEnemigos != null) eliminarEfectoDetenerEnemigos();
        if (efectoMasDanio != null) eliminarEfectoMasDanio();
        if (efectoVelocidad != null) eliminarEfectoVelocidad();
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

    private synchronized void decrementarTiempoEfectos(){
        if (efectoDetenerEnemigos != null) {
            efectoDetenerEnemigos.decrementarTiempo();
            if (!efectoDetenerEnemigos.estaActivo()){
                System.out.println("[HiloEfectos] eliminar efecto detener enemigos (tiempo cumplido)");
                eliminarEfectoDetenerEnemigos();
            }
        }
        if(efectoMasDanio != null) {
            efectoMasDanio.decrementarTiempo();
            if (!efectoMasDanio.estaActivo()){
                System.out.println("[HiloEfectos] eliminar efecto mas danio (tiempo cumplido)");
                eliminarEfectoMasDanio();
            }
        } 
        if(efectoVelocidad != null) {
            efectoVelocidad.decrementarTiempo();
            if (!efectoVelocidad.estaActivo()){
                System.out.println("[HiloEfectos] eliminar efecto velocidad (tiempo cumplido)");
                eliminarEfectoVelocidad();
            }
        }
    }

    private void despertarElHilo(){
        if (durmiendo) {
            durmiendo = false; 
            synchronized (this) {
                //notify(); //despertar hilo en caso de estar durmiendo
            }
        }
    }
}

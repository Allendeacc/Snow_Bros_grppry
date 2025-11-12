package Juego;

import Entidades.Bro.Bro;
import Observers.ObserverJugador;
import Observers.ObserverPuntaje;
import Observers.ObserverVida;

public class Jugador{

    private Bro bro;
    private int vidas, puntaje;
    private String nombre;
    
    private final Juego juego;

    private ObserverJugador observerJugador;
    private ObserverVida observerVida;
    private ObserverPuntaje observerPuntaje;

    public Jugador(Juego juego) {
        this.juego = juego;
        vidas = ConstantesJuego.VIDAS_INICIALES;
        puntaje = 0;
        observerVida = null;
    }

    public Bro getBro(){
        return bro;
    }

    public int getPuntaje(){
        return puntaje;
    }

    public Juego getJuego(){
        return juego;
    }

    public String getNombre(){
        return nombre;
    }

    public int getVidas(){
        return vidas;
    }

    public void sumarPuntaje(int n){
        puntaje += n;
        if (observerPuntaje != null) {
            observerPuntaje.actualizar();
        }
        observerJugador.actualizar();
    }

    public void sumarVida(){
        vidas++;
        observerJugador.actualizar();
    }

    public void restarVida(){
        vidas--;
        observerVida.actualizar();
        if(vidas == 0){
            observerJugador.eliminarse();
        }
        observerJugador.actualizar();
    }

    public void cambiarDireccion(char direccion){
        bro.setDireccion(direccion);
    }

    public void setBro(Bro bro){
        this.bro = bro;
        bro.setJugadorActual(this);
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setObserverJugador(ObserverJugador observerJugador){
        this.observerJugador = observerJugador;
    }

    public void setObserverPuntaje(ObserverPuntaje observerPuntaje){
        this.observerPuntaje = observerPuntaje;
    }

    public void setObserverVida(){
        observerVida = new ObserverVida(this);
    }

    public void reiniciar(){
        vidas = ConstantesJuego.VIDAS_INICIALES;
        puntaje = 0;
        observerJugador.actualizar();
    }
}
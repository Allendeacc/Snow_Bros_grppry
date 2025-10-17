package Juego;

import Entidades.Bros;

import Observers.ObserverJugador;
import Observers.ObserverVida;

protected static int MIN_VIDAS = 0;

public class Jugador{

    private Bro bro;
    private int vidas;
    private int puntaje;
    private String nombre;
    
    private ObserverJugador observerJugador;
    private ObserverVida observerVida;

    public Jugador(Bro bro) {
        this.bro = bro;
        vidas = 3;
        puntaje = 0;
        observerVida = new ObserverVida();
        observerJugador = new ObserverJugador();
    }
    /*cuando se crea el jugador, el bro se lo tengo que pedir a nivel
    el nivel sabe donde ubicarlo*/

    public Bro getBro(){
        return bro;
    }

    public int getPuntaje(){
        return puntaje;
    }

    public String getNombre(){
        return nombre;
    }

    public int getVidas(){
        return vidas;
    }

    public void sumarPuntaje(int n){
        puntaje += n;
    }

    public void sumarVida(){
        vidas++;
    }

    public void restarVida(){
        vidas--;
    }

    public void cambiarDireccion(char direccion){
        bro.setDireccion(direccion);
    }
}
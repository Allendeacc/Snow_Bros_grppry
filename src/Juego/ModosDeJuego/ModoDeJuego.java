package Juego.ModosDeJuego;

import Entidades.Entidad;
import Juego.*;
import Juego.Nivel.Nivel;
import Observers.ObserverEntidad;
import Parser.CargadorDeNivel;

public abstract class ModoDeJuego{
    protected Nivel nivelActual;
    protected CargadorDeNivel cargNivel;
    protected Juego juego;

    public ModoDeJuego(Juego juego){
        this.juego=juego;
        cargNivel = new CargadorDeNivel();
    }

    public Nivel getNivelActual(){
        return nivelActual;
    }

    public Nivel cargarNivel(int nroDeNivel){
        nivelActual = cargNivel.cargarNivel(nroDeNivel);
        nivelActual.setModoDeJuego(this);
        nivelActual.setJugadorActual(juego.getJugadorActual());
        return nivelActual;
    }

    public CargadorDeNivel getCargadorDeNivel(){
        return cargNivel;
    }

    public ObserverEntidad registrarEntidad(Entidad entidad){
        return juego.registrarEntidad(entidad);
    }

    public abstract void seGano();

    public abstract void sePerdio();

    public abstract void noQuedanEnemigosVivos(); //TODO: Revisar esto, estoy bastante seguro que esto no es necesario
}

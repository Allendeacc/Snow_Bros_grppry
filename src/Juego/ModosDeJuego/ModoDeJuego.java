package Juego.ModosDeJuego;

import Juego.*;
import Juego.Nivel.Nivel;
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
        return nivelActual;
    }

    public abstract boolean seGano();
    public abstract boolean sePerdio();
    public abstract boolean quedanEnemigosVivos();

    public CargadorDeNivel getCargadorDeNivel(){
        return cargNivel;
    }
}

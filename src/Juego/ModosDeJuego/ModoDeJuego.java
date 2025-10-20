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
    }

    public Nivel getNivelActual(){
        return nivelActual;
    }

    public abstract boolean seGano();
    public abstract boolean sePerdio();
    public abstract boolean quedanEnemigosVivos();
}

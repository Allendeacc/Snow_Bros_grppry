package Entidades.Enemigos;

import Entidades.Skin;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public abstract class EnemigoCongelable extends Enemigo{
    protected  int nivelDeCongelamiento;

    public EnemigoCongelable(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    public int getNivelDeCongelamiento(){
        return nivelDeCongelamiento;
    }

    public void setNivelDeCongelamiento(int nivelDeCongelamiento){
        this.nivelDeCongelamiento = nivelDeCongelamiento;
    }

    public abstract void moverse(float velocidad);

    public abstract void updateEstado();

}

package Entidades.Enemigos;

import Entidades.Skin;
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

    public abstract void descongelarse();

    public void accept(MovibleColisionante colisionante){
        colisionante.visitEnemigoCongelable(this);
    }

    public void eliminarse(){
        nivel.eliminarEnemigo(this);
        nivel.eliminarEnemigoMatable(this);
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
    }
}

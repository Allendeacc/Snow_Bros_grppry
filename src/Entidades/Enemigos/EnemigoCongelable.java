package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class EnemigoCongelable extends Enemigo{
    protected  int nivelDeCongelamiento;

    public EnemigoCongelable(int x, int y, Skin skin, Nivel nivel, int[] hitbox, char direccion) {
        super(x, y, skin, nivel, hitbox, direccion);
    }

    public int getNivelDeCongelamiento(){
        return nivelDeCongelamiento;
    }

    public void setNivelDeCongelamiento(int nivelDeCongelamiento){
        this.nivelDeCongelamiento = nivelDeCongelamiento;
    }

    public abstract void moverse(float velocidad);

    public abstract void updateEstado();

    public abstract void recibirAtaque(int danio);

}

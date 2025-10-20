package States;

import Entidades.Skin;
import Entidades.Enemigos.Enemigo;
import Juego.Nivel.Nivel;

public abstract class EnemigoCongelable extends Enemigo{
    protected  int nivelDeCongelamiento;

    public EnemigoCongelable(int x, int y, Skin skin, Nivel nivel, int[] hitbox) {
        super(x, y, skin, nivel, hitbox);
    }

    public int getNivelDeCongelamiento(){
        return nivelDeCongelamiento;
    }

    public void setNivelDeCongelamiento(int nivelDeCongelamiento){
        this.nivelDeCongelamiento= nivelDeCongelamiento;
    }

    public abstract moverse(float velocidad);

    public abstract updateEstado();

    public abstract recibirAtaque(int danio);

}

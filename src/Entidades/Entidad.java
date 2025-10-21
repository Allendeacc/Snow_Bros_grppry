package Entidades;

import Visitor.Colisionable;
import Juego.Nivel.Nivel;
import Observers.Observer;
import Utilities.Pair;

public abstract class Entidad implements Colisionable {
    protected Pair<Integer,Integer> xyposition;
    protected int[] hitbox;
    protected Nivel nivel;
    protected Skin skin;
    protected Observer observer;
    protected char direccion;

    public Entidad(int x, int y, Skin skin, Nivel nivel, int[] hitbox, char direccion){
        xyposition = new Pair<>(x,y);
        this.skin = skin;
        this.hitbox = hitbox;
        this.nivel= nivel;
        this.direccion = direccion;
    }

    public Pair<Integer,Integer> getPosition() {
        return xyposition;
    }

    public void setPosition(Pair<Integer,Integer> position) {
        this.xyposition = position;
    }

    public void setHitBox(int[] hitbox) {
        this.hitbox= hitbox;
    }

    public int[] getHitBox() {
        return hitbox;
    }

    public Skin getSkin() {
        return skin;
    }

    public void eliminarse() {
        nivel.eliminarEntidad(this);
    }

    public void setObserver(Observer observer){
        this.observer = observer;
    }

    public char getDireccion(){
        return direccion;
    }
}

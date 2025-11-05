package Entidades;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Observers.ObserverEntidad;
import States.EstadoEntidad;
import States.EstadoEstatico;
import Utilities.Pair;
import Visitor.Colisionable;

public abstract class Entidad implements Colisionable {
    protected Pair<Integer,Integer> xyposition;
    protected int[] hitbox;
    protected Nivel nivel;
    protected Skin skin;
    protected ObserverEntidad observer;
    protected char direccion;
    protected boolean tocandoPiso;
    protected int ID;
    protected EstadoEntidad estadoActual;

    public Entidad(int x, int y, Skin skin, Nivel nivel){
        xyposition = new Pair<>(x,y);
        this.skin = skin;
        this.nivel = nivel;
        direccion = 'l';

        hitbox = new int[] {ConstantesVista.TAMANIO_TILES, ConstantesVista.TAMANIO_TILES};
        estadoActual = new EstadoEstatico(this);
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
        observer.eliminarse();
    }

    public void setObserver(ObserverEntidad observer){
        this.observer = observer;
    }

    public ObserverEntidad getObserver(){
        return observer;
    }

    public char getDireccion(){
        return direccion;
    }

    public void setTocandoPiso(boolean tocandoPiso){
        this.tocandoPiso = tocandoPiso;
    }

    public boolean getTocandoPiso(){
        return tocandoPiso;
    }//El estado cayendo por ejemplo necesita saber si el enemigo que tiene su estado esta tocando o no para cambiar de estdo ...

    public void setID(int id){
        this.ID = id;
    }

    public int getID(){
        return ID;
    }

    public void setEstado(EstadoEntidad estado){
        estadoActual = estado;
    }

    public String getClaveEstado(){
        return estadoActual.getClaveState();
    }

    public Nivel getNivel(){
        return nivel;
    }
}

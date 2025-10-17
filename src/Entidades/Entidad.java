package Entidades;

import java.util.Observer;

public abstract class Entidad implements Colisionable {
    protected int[] position;
    protected int[] hitbox;
    protected Nivel nivel;
    protected Skin skin;
    protected Observer Observer;

    public int[] getPosition() {
        return position;
    }

    public int[] getHitBox() {
        return hitbox;
    }

    public void setPosition(int[] position) {
        this.position= position;
    }

    public void setHitBox(int[] hitbox) {
        this.hitbox= hitbox;
    }

    public Skin getSkin() {
        return skin;
    }

    public void eliminarse() {
        nivel.EliminarEntidad(this);
    }

}

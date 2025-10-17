package Entidades;

public abstract class Entidad implements Colisionable {
    protected int[2] position;
    protected int[] hitbox;
    protected Nivel nivel;
    protected Skin skin;
    protected Observer Observer;

    public abstract int[] getPosition();
    public abstract int[] getHitBox();
    public abstract void setPosition(int [] position);
    public abstract void setHitBox(int[] hitbox);
    public abstract Skin getSkin();
    public abstract void eliminarse();

}

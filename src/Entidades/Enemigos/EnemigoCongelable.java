package Entidades.Enemigos;

public abstract class EnemigoCongelable extends Enemigo{
    protected  int nivelDeCongelamiento;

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

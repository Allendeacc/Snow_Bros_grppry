package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoEnemigo;
import States.EstadoEnemigos.EstadoEnemigoAtacando;
import States.EstadoEnemigos.EstadoEnemigoCongelado;
import States.EstadoEnemigos.EstadoEnemigoEstatico;
import States.EstadoEnemigos.EstadoEnemigoSemiCongelado;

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

    public void descongelarse(){
        nivelDeCongelamiento --;
        if(nivelDeCongelamiento == 0){
            estadoInterrumpido=false;
            setEstado(new EstadoEnemigoEstatico(this));
        } else if(estadoActual.getClaveState() == "frozen"){
            setEstado(new EstadoEnemigoSemiCongelado(this));
        }
        System.out.println(nivelDeCongelamiento);
        observer.actualizar();
    }

    public EstadoEnemigoCongelado getEstado(){
        return (EstadoEnemigoCongelado)estadoActual;
    }
}

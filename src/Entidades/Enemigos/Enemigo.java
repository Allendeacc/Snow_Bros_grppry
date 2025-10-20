package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.Plataforma;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import States.*;
import Visitor.Colisionable;
import Visitor.MovibleColisionante;

public abstract class Enemigo implements Colisionable, MovibleColisionante{ //Por que enemigo no extiende a Entidad?
    protected static final float VELOCIDAD_BASE = 1; // a chequear

    protected float velocidad;
    protected int puntaje;
    protected char direccionActual;
    protected EstadoEnemigo estadoActual;

    public Enemigo(float velocidad, int puntaje){
        direccionActual = 'r'; // derecha
        this.velocidad = velocidad;
        this.puntaje = puntaje;
        estadoActual = new EstadoMovimiento(this);
    }

    public int getPuntaje(){
        return puntaje;
    }

    public float getVelocidad(){
        return velocidad;
    }

    public void setVelocidad(float velocidad){
        this.velocidad = velocidad;
    }

    public char getDireccion(){
        return direccionActual;
    }

    public void setDireccion(char direccion){
        direccionActual = direccion;
    }

    public void visitPowerUp(PowerUp powerUp) {}

    public void visitEnemigo(Enemigo enemigo) {}

    public abstract void visitBolaDeNieve(BolaDeNieve bolaDeNieve); // lo implementan los subtipos de enemigos;

    public void visitBro(Bro bro) {
        bro.restarVida();        
    }

    public abstract void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo); // lo implenta cada uno

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        //TODO: a implementar chequeando desde donde colisiona
    }

    public abstract void visitTrampa(Trampa trampa); // lo implementa

    public void visitEscalera(Escalera escalera) {}

    public void visitPared(Pared pared) {
        //TODO: a implementar chequeando desde donde colisiona
    }

    public void visitPlataforma(Plataforma plataforma) {
        //TODO: implementar chequeando desde donde colisiona
    }

    public void visitProyectil(Proyectil proyectil) {}

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public abstract void accionar();
}
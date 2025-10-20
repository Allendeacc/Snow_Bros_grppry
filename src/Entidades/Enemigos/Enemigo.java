public package Entidades.Enemigos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigo;
import Visitor.Colisionable;
import Visitor.MovibleColisionante;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.Obstaculo;
import Entidades.Plataformas.Plataforma;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;

public abstract class Enemigo extends Entidad implements  Colisionable, MovibleColisionante {
    protected float velocidad;
    protected int puntaje;
    protected char direccionActual;
    protected EstadoEnemigo estadoActual;

    public Enemigo(int x, int y, Skin skin, Nivel nivel, int[] hitbox) {
        super(x, y, skin, nivel, hitbox);
    }

    public int getPuntaje(){
        return puntaje;
    }
    
    public float getVelocidad(){
        return velocidad;
    }

    public void setVelocidad(float velocidad){
        this.velocidad=velocidad;
    }

    public char getDireccion(){
        return direccionActual;
    }

    public void setDireccion(char direccion){
        this.direccionActual=direccion;
    }

    //TODO
    public void visitPowerUp(PowerUp powerUp){

    }

    public void visitEnemigo(Enemigo enemigo){

    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){

    }

    public void visitBro(Bro bro){

    }

    public void visitObstaculo(Obstaculo obstaculo){
        
    }

    public void visitPlataforma(Plataforma plataforma){

    }

    public void visitProyectil(Proyectil proyectil){

    }
    
    public abstract void moverse(float velocidad);

    public abstract void updateEstado();

    public abstract void recibirAtaque(int danio);

    public void accionar(){

    }
}
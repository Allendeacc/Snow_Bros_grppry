package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Entidad;
import Entidades.Obstaculos.Obstaculo;
import Entidades.Plataformas.Plataforma;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigo;
import Visitor.MovibleColisionante;

public abstract class Enemigo extends Entidad implements MovibleColisionante{
    protected float velocidad;
    protected int puntaje;
    protected char direccionActual;
    protected EstadoEnemigo estadoActual;

    public Enemigo(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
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

    public void accionar(){

    }
}
public package Entidades.Enemigos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigo;

public abstract class Enemigo extends Entidad implements {
    protected float velocidad;
    protected int puntaje;
    protected char direccionActual;
    protected EstadoEnemigo estadoActual;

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
    
    public void abstract moverse(float velocidad);

    public void abstract updateEstado();

    public void abstract recibirAtaque(int danio);
}
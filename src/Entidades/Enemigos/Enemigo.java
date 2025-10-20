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
    public visitPowerUp(PowerUp powerUp){

    }

    public visitEnemigo(Enemigo enemigo){

    }

    public visitBolaDeNieve(BolaDeNieve bolaDeNieve){

    }

    public visitBro(Bro bro){

    }

    public visitObstaculo(Obstaculo obstaculo){
        
    }

    public visitPlataforma(Plataforma plataforma){

    }

    public visitProyectil(Proyectil proyectil){

    }
    
    public moverse(float velocidad){
        
    }

    public updateEstado(){
        
    }

    public recibirAtaque(int danio){

    }
}
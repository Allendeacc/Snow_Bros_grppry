package Entidades.BolaDeNieve;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel;

class BolaDeNieve extends Entidad {
    protected int dano;
    protected float velocidad;
    protected boolean direccion;//true=dere, false=izq

    public BolaDeNieve(int x, int y, Skin skin, Nivel nivel, boolean direccion){
        super(x, y, skin, nivel);
        //velocidad=//TODO
        this.direccion = direccion;
        dano=2;
    }

    public int getDano(){
        return dano;
    }

    public void setDano(int i){
        dano=i;
    }

    public float getVelocidad(){
        return velocidad;
    }

    public void setVelocidad(float velocidad){
        this.velocidad= velocidad;
    }

    
    /* TODO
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

    public void visitPlataforma(plataforma: Plataforma){
        
    }
    
    public void visitProyectil(proyectil: Proyectil){
        
    }

    public void moverse(velocidad : float){
        
    }
    */
}
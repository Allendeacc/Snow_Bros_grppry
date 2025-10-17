public package Entidades.BolaDeNieve;

import Entidades.Entidad;

class BolaDeNieve extends Entidad {
    protected int dano;
    protected float velocidad;
    protected boolean direccion;//true=dere, false=izq

    public BolaDeNieve(int x, int y, Skin skin, Nivel nivel, boolean direccion){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
        velocidad=//TODO
        this.direccion=direccion;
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
    //todo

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






    

}
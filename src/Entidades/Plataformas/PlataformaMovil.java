package Entidades.Plataformas;

import Entidades.Proyectiles.Proyectil;

public class PlataformaMovil extends Plataforma {
    protected float Velocidad;

    public PlataformaMovil(int x, int y, boolean direccion){
        int[] position ={x,y};
        setPosition(position);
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

    public void visitObstaculo(Obstaculo obstaculo ){

    }

    public void visitPlataforma(Plataforma plataforma){

    }

    public void visitProyectil(Proyectil proyectil){
        
    }

    public void moverse( float velocidad){
        this.Velocidad= velocidad;
    }

}

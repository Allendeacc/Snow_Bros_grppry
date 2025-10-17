package Entidades.Plataformas;

import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;

public class PlataformaMovil extends Plataforma {
    protected float Velocidad;
    protected char direccion;

    public PlataformaMovil(int x, int y, Skin skin, Nivel nivel){
        int[] position= {x,y};
        setPosition(position);
        this.skin= skin;
        hitbox= //TODO;
        this.nivel= nivel;
        velocidad=//TODO;
        //TODO direccion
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

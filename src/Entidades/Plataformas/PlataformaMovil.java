package Entidades.Plataformas;

import Entidades.*;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.Pared;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class PlataformaMovil extends Plataforma {
    protected float Velocidad;
    protected char direccion;

    public PlataformaMovil(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        //velocidad TODO;
        //TODO direccion
    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }

    @Override
    public void visitPared(Pared pared) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPared'");
    }

    public void visitBro(Bro bro) {
        int xDeBro= bro.getPosition().getFirst();
        int yDeBro= bro.getPosition().getSecond();
        if(yDeBro>xyposition.getSecond()){
            //TODO
        }
    } 

    /*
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
        this.velocidad= velocidad;
    }
    */
}

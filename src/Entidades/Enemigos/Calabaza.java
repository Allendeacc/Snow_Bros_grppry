package Entidades.Enemigos;

import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Calabaza extends EnemigoNoCongelable{
    
    public Calabaza(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }
    
    //TODO
    public void updateEstado(){

    }

    public void recibirAtaque(int danio){

    }

    public void accionar(){

    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'accept'");
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitSueloResbaladizo'");
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitParedDestructible'");
    }

    public void visitTrampa(Trampa trampa) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitTrampa'");
    }

    public void visitEscalera(Escalera escalera) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitEscalera'");
    }

    @Override
    public void visitPared(Pared pared) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPared'");
    }

    @Override
    public void moverse(float velocidad) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'moverse'");
    }
}

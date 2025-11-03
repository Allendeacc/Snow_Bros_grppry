package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Entidades.Plataformas.PlataformaQuebradiza;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Fantasma extends EnemigoNoCongelable{

    public Fantasma(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    public void accionar(){
            //TODO
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void moverse() {
        // TODO
    }

    public void visitPowerUp(PowerUp powerUp) {
        // TODO
    }

    public void visitEnemigo(Enemigo enemigo) {
        // TODO
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        // TODO
    }

    public void visitBro(Bro bro) {
        // TODO
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        // TODO
    }
 
    public void visitParedDestructible(ParedDestructible paredDestructible) {
        // TODO
    }

    public void visitTrampa(Trampa trampa) {
        // TODO
    }

    public void visitEscalera(Escalera escalera) {
        // TODO
    }

    public void visitPared(Pared pared) {
        // TODO
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        // TODO
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO
    }

    public void visitProyectil(Proyectil proyectil) {
        // TODO
    }

    @Override
    public void aplicarGravedad() {
        //no se aplica gravedad aca
    }


    @Override
    public void resetarVelocidad() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resetarVelocidad'");
    }


    @Override
    public void actualizarEstado() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizarEstado'");
    }
    
}

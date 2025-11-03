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
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public class Calabaza extends EnemigoNoCongelable{
    
    public Calabaza(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    public void accionar(){
        //TODO
    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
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

    @Override
    public void moverse() {
        // TODO
    }

    @Override
    public void visitPowerUp(PowerUp powerUp) {
        // TODO 
    }

    @Override
    public void visitEnemigo(Enemigo enemigo) {
        // TODO
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        // TODO
    }

    @Override
    public void visitBro(Bro bro) {
        // TODO 
    }

    @Override
    public void visitPared(Pared pared) {
        // TODO 
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO 
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        // TODO
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO Auto-generated method stub
    }

    @Override
    public void visitProyectil(Proyectil proyectil) {
        // TODO 
    }

    @Override
    public void aplicarGravedad() {
        if(velocidadActual.getSecond()>0){
            velocidadActual.setSecond(velocidadActual.getSecond()-ConstantesJuego.GRAVEDAD);
        }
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

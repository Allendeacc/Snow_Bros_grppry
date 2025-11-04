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
import Grafica.ConstantesVista;
import Entidades.Skin;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class Kamakichi extends Jefe {

    private char movimientoEnY;

    public Kamakichi(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        movimientoEnY = 'u';
        velocidadActual = new Pair<Integer,Integer>(0, 2);

        hitbox = new int[] {ConstantesVista.TAMANIO_TILES*2, ConstantesVista.TAMANIO_TILES};
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void moverse() {
        switch (movimientoEnY) {
            case 'u' -> {moverArriba();}
            case 'd' -> {moverAbajo();}
        }
    }

    private void moverArriba(){
        if(xyposition.getSecond()-hitbox[1]/2>0){
            nivel.chequearColisiones(this);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        }
    }

    private void moverAbajo(){
        if(xyposition.getSecond()-hitbox[1]/2 < ConstantesVista.PANEL_ANCHO){
            nivel.chequearColisiones(this);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        }
    }

    public void accionar() {
        aplicarGravedad();
        moverse();
        observer.actualizar();
    }
    
    @Override
    public void visitPowerUp(PowerUp powerUp) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPowerUp'");
    }

    @Override
    public void visitEnemigo(Enemigo enemigo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitEnemigo'");
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitBolaDeNieve'");
    }

    @Override
    public void visitBro(Bro bro) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitBro'");
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitSueloResbaladizo'");
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitParedDestructible'");
    }

    @Override
    public void visitTrampa(Trampa trampa) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitTrampa'");
    }

    @Override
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
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPlataformaMovil'");
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPlataformaEstatica'");
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPlataformaQuebradiza'");
    }

    @Override
    public void visitProyectil(Proyectil proyectil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitProyectil'");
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

    @Override
    public void atacar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atacar'");
    }

    @Override
    public void elegirDireccion() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'elegirDireccion'");
    }
    
}
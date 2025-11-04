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

import java.util.random.RandomGenerator;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoEnemigo;
import States.EstadoEnemigos.EstadoEnemigoAtacando;
import States.EstadoEnemigos.EstadoEnemigoCaminando;
import States.EstadoEnemigos.EstadoEnemigoEstatico;
import States.EstadoEnemigos.EstadoEnemigoMuriendo;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class Kamakichi extends Jefe {

    private char movimientoEnY;
    private int vida = 50;

    public Kamakichi(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        movimientoEnY = 'u';
        velocidadActual = new Pair<Integer,Integer>(0, 2);

        hitbox = new int[] {ConstantesVista.TAMANIO_TILES*6, ConstantesVista.TAMANIO_TILES*3};
        tocandoPiso = true;
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void moverse() {
        switch (movimientoEnY) {
            case 'u' -> {moverArriba();}
            case 'd' -> {moverAbajo();}
        }
        elegirDireccion();
    }

    private void moverArriba(){
        if(xyposition.getSecond() - hitbox[1]/2 > 0){
            nivel.chequearColisiones(this);
            xyposition.setSecond(xyposition.getSecond() - velocidadActual.getSecond());
        } else {
            movimientoEnY = 'd';
        }
    }

    private void moverAbajo(){
        if(xyposition.getSecond() + hitbox[1]/2 < ConstantesVista.PANEL_ALTO){
            nivel.chequearColisiones(this);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        } else {
            movimientoEnY = 'u';
        }
    }

    public void accionar() {
        ((EstadoEnemigo)estadoActual).accionar();
        observer.actualizar();
    }
    
    public void visitPowerUp(PowerUp powerUp) {}

    public void visitEnemigo(Enemigo enemigo) {}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        if(vida != 0){
            vida--;
            bolaDeNieve.eliminarse();
        }
        else {
            eliminarse();
            nivel.eliminarEnemigo(this);
            nivel.eliminarMovibleColisionante(this);
            setEstado(new EstadoEnemigoMuriendo(this));
        }
    }

    public void visitBro(Bro bro) {
        bro.restarVida();
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}
    public void visitParedDestructible(ParedDestructible paredDestructible) {}
    public void visitTrampa(Trampa trampa) {}
    public void visitEscalera(Escalera escalera) {}
    public void visitPared(Pared pared) {}
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {}
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {}
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {}
    public void visitProyectil(Proyectil proyectil) {}

    public void aplicarGravedad() {
        // if(!tocandoPiso){
        //     velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
        //     xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        // } 
        // nivel.chequearColisiones(this);
    }

    public void resetarVelocidad() {}

    public void actualizarEstado() {
        if(getClaveEstado() == "static"){
            int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
            switch (numeroRandom){
                    case 0:{setEstado(new EstadoEnemigoCaminando(this)); break;}
                    case 1:{setEstado(new EstadoEnemigoAtacando(this)); break;}
                }
        }
        else{
            setEstado(new EstadoEnemigoEstatico(this));
        }
    }

    @Override
    public void atacar() {
        setEstado(new EstadoEnemigoAtacando(this));
        observer.actualizar();
        switch (direccion){
            case 'r' -> {
                nivel.getCreadorDeEntidad().createEntity('j', xyposition.getFirst()+ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
            case 'l' -> {
                nivel.getCreadorDeEntidad().createEntity('j', xyposition.getFirst()-ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
        }
    }

    public void elegirDireccion(){
        int numeroAleatorio = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroAleatorio) {
            case 0: {movimientoEnY = 'u'; break;}
            case 1: {movimientoEnY = 'd'; break;}
        }
    }
    
}
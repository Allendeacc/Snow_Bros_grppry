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
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoEnemigo;
import States.EstadoEnemigos.EstadoEnemigoAtacando;
import States.EstadoEnemigos.EstadoEnemigoCayendo;
import States.EstadoEnemigos.EstadoEnemigoEstatico;
import States.EstadoEnemigos.EstadoEnemigoSaltando;

public class Moghera extends Jefe implements Saltante{
    
    public Moghera(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES*4, ConstantesVista.TAMANIO_TILES*4};
    }
    
    @Override
    public void actualizarEstado() {
        if(!estadoInterrumpido && tocandoPiso){
            if(getClaveEstado() == "static"){
                int r = RandomGenerator.getDefault().nextInt(2);
                switch (r){
                    case 0 -> {setEstado(new EstadoEnemigoSaltando(this));}
                    case 1 -> {setEstado(new EstadoEnemigoAtacando(this));}
                }
            }
            else {
                setEstado(new EstadoEnemigoEstatico(this));
            }
        }
        else if(!tocandoPiso){
            setEstado(new EstadoEnemigoCayendo(this));
        }
    }

    @Override
    public void accionar() {
        tocandoPiso = false;
        aplicarGravedad();
        ((EstadoEnemigo) estadoActual).accionar();
        observer.actualizar();
    }

    @Override
    public void atacar() {
        observer.actualizar();
        switch (direccion){
            case 'r' -> {
                nivel.getCreadorDeEntidad().createEntity('l', xyposition.getFirst()+ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
            case 'l' -> {
                nivel.getCreadorDeEntidad().createEntity('l', xyposition.getFirst()-ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
        }
    }

    @Override
    public void aplicarGravedad() {
        if(!tocandoPiso){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        } 
        nivel.chequearColisiones(this);
    }

    @Override
    public void moverse() {
        if(!tocandoPiso){
            setEstado(new EstadoEnemigoCayendo(this));
        }
    }

    public void saltar(){
        //puedeSaltar();
        velocidadActual.setSecond(ConstantesJuego.ALTURA_SALTO);//ver que quede para 1 plataforma
    }

    @Override
    public void visitPowerUp(PowerUp powerUp) {}
    @Override
    public void visitEnemigo(Enemigo enemigo) {}
    @Override
    public void visitTrampa(Trampa trampa) {}
    @Override
    public void visitProyectil(Proyectil proyectil) {}
    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}

    @Override
    public void visitPared(Pared pared) {
        // TODO Auto-generated method stub
        if (pared.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
            setDireccion('l');
            moverse();
        }
        else { 
            xyposition.setFirst(xyposition.getFirst()+1);
            setDireccion('r');
            moverse();
        }
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond()> yPlataforma) {
            xyposition.setSecond(yPlataforma + hitbox[1]);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        // TODO Auto-generated method stub

    }

    @Override
    public void visitBro(Bro bro) {
        bro.restarVida();
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible) {
        // TODO Auto-generated method stub
    }

    @Override
    public void visitEscalera(Escalera escalera) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitEscalera'");
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPlataformaMovil'");
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'visitPlataformaQuebradiza'");
    }

    @Override
    public void resetarVelocidad() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'resetarVelocidad'");
    }

    @Override
    public void elegirDireccion() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'elegirDireccion'");
    }
    
}
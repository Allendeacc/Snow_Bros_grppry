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
import States.EstadoEnemigos.*;

public class Moghera extends Jefe{
    
    public Moghera(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES*2, ConstantesVista.TAMANIO_TILES*4};
    }
    
    public void actualizarEstado() {
        if(!estadoInterrumpido && tocandoPiso){
            if(getClaveEstado() == "static"){
                int r = RandomGenerator.getDefault().nextInt(3);
                switch (r){
                    case 0 -> {setEstado(new EstadoEnemigoCaminando(this));}
                    case 1 -> {setEstado(new EstadoEnemigoAtacando(this));}
                    case 2 -> {setEstado(new EstadoEnemigoSaltando(this));}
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

    public void atacar() {
        observer.actualizar();
        switch (direccion){
            case 'r' -> {
                nivel.getCreadorDeEntidad().createEntity('l', xyposition.getFirst()+ConstantesVista.TAMANIO_TILES/2 , xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2 + 35 , direccion);
            }
            case 'l' -> {
                nivel.getCreadorDeEntidad().createEntity('l', xyposition.getFirst()-ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2 + 35, direccion);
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

    public void saltar(){
        velocidadActual.setSecond(ConstantesJuego.ALTURA_SALTO);
    }

    @Override
    public void moverse() {
        if(tocandoPiso && estadoActual.getClaveState() != "frozen"){
            switch(direccion) {
                case 'r' -> {
                    moverADere();
                }
                case 'l' -> {
                    moverAIzq();
                }
            }
        } 
        else if(!tocandoPiso){
            setEstado(new EstadoEnemigoCayendo(this));
        }
    }

    private void moverAIzq(){
        xyposition.setFirst(xyposition.getFirst()-velocidadActual.getFirst());
    }

    private void moverADere(){
        xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());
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
    public void visitEscalera(Escalera escalera) {}
    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {}


    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    @Override
    public void visitPared(Pared pared) {
        if (pared.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
            setDireccion('l');
        }
        else { 
            xyposition.setFirst(xyposition.getFirst()+1);
            setDireccion('r');
        }
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        estadoInterrumpido = true;
        bolaDeNieve.eliminarse();
        setEstado(new EstadoEnemigoAturdido(this));         
    }

    @Override
    public void visitBro(Bro bro) {
        bro.restarVida();
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible) {
        if (paredDestructible.getPosition().getFirst()>xyposition.getFirst()){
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
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
        plataformaMovil.visitEnemigo(this);
        tocandoPiso = true;
    }

    @Override
    public void elegirDireccion() {
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroRandom) {
            case 0: setDireccion('r'); break;
            case 1: setDireccion('l'); break;
        }
    }

    @Override
    public void descongelarse() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'descongelarse'");
    }
    
}
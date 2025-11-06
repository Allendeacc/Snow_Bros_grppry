package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Grafica.ConstantesVista;

import java.util.random.RandomGenerator;

import Entidades.Skin;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoRanaDeFuego.*;
import Visitor.MovibleColisionante;

public class RanaDeFuego extends EnemigoCongelable{

    private boolean tocandoEscalera;
    private EstadoRanaDeFuego estadoActual;

    public RanaDeFuego(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        estadoActual = new EstadoRanaDeFuegoApareciendo(this);
        tocandoEscalera = false;
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES*2/3, ConstantesVista.TAMANIO_TILES-2};
    }
    
    public void accionar() {
        tocandoPiso = false;
        aplicarGravedad();
        estadoActual.accionar();
        observer.actualizar();
    }

    public void aplicarGravedad() {
        if(!tocandoPiso && !tocandoEscalera){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
        }
        tocandoEscalera = false;
        nivel.chequearColisiones(this);
        xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
    }
    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigoCongelable(this);
    }

    // visits que no son necesarios implementar
    public void visitPowerUp(PowerUp powerUp) {}

    public void visitTrampa(Trampa trampa) {
        if(nivelDeCongelamiento < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            if(direccion == 'r'){
                direccion = 'l';
            }
            else {
                direccion = 'r';
            }
        }
        else{
            setEstado(new EstadoRanaDeFuegoMuriendo(this));
        }
    }
    
    public void visitProyectil(Proyectil proyectil) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
        plataformaMovil.visitEnemigo(this);
        tocandoPiso = true;
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }    
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        bolaDeNieve.eliminarse();
        if (puedeGolpear){
            estadoInterrumpido = true;
            
            if(nivelDeCongelamiento<ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                nivelDeCongelamiento++;
            }
            if(nivelDeCongelamiento>=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                setEstado(new EstadoRanaDeFuegoCongelado(this));          
            } else {
                setEstado(new EstadoRanaDeFuegoSemiCongelada(this));
            }
            observer.actualizar();
        }
    }

    public void visitBro(Bro bro) {
        // Si el enemigo visita al bro, es porque esta congelado
        if(nivelDeCongelamiento>=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && puedeGolpear){
            this.setDireccion(bro.getDireccion());
            this.setVelocidad(ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X, 0);
            //accionar();
        }
        else if(nivelDeCongelamiento<=0){
            bro.restarVida();
        }
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        if(nivelDeCongelamiento == 0){
            if (paredDestructible.getPosition().getFirst()>xyposition.getFirst()){
                xyposition.setFirst(xyposition.getFirst()-1);
                setDireccion('l');
            }
            else { 
                xyposition.setFirst(xyposition.getFirst()+1);
                setDireccion('r');
            }
        } else if(nivelDeCongelamiento == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            paredDestructible.eliminarse();
        }
    }

 
    public void visitEscalera(Escalera escalera) {
        if((tocandoPiso || tocandoEscalera) && nivelDeCongelamiento == 0){
            int numeroAleatorio = (int) (Math.random() * 2) + 1;
            if(numeroAleatorio == 1){
                tocandoEscalera = true;
                setEstado(new EstadoRanaDeFuegoEscalando(this));
            }
        }
    } 

    public void visitPared(Pared pared) {
        if(nivelDeCongelamiento == 0){
            if (pared.getPosition().getFirst()>xyposition.getFirst()){
                xyposition.setFirst(xyposition.getFirst()-1);
                setDireccion('l');
            }
            else { 
                xyposition.setFirst(xyposition.getFirst()+1);
                setDireccion('r');
            }
        } else if(nivelDeCongelamiento == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && !(xyposition.getSecond()<=ConstantesVista.TAMANIO_TILES*3)){
            estadoActual = new EstadoRanaDeFuegoMuriendo(this);
        }
    }

    public void elegirDireccion(){
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroRandom) {
            case 0: setDireccion('r'); break;
            case 1: setDireccion('l'); break;
        }
    }

    public void descongelarse(){
        nivelDeCongelamiento --;
        if(nivelDeCongelamiento == 0){
            estadoInterrumpido=false;
            setEstado(new EstadoRanaDeFuegoEstatico(this));
        } else{
            setEstado(new EstadoRanaDeFuegoSemiCongelada(this));
        }
    }

    public void setEstado(EstadoRanaDeFuego estadoActual){
        this.estadoActual = estadoActual;
    }

    public void visitEnemigoCongelable(EnemigoCongelable enemigo) {
        if(enemigo.getNivelDeCongelamiento()>= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            setEstado(new EstadoRanaDeFuegoMuriendo(this));
        }
    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {}
    
    public void resetarVelocidad(){
        setVelocidad(2, 0);
    }
}

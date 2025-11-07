package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;
import States.EstadoEnemigos.EstadoRanaDeFuego.*;
import Visitor.MovibleColisionante;
import java.util.random.RandomGenerator;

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
        if(!tocandoPiso && !tocandoEscalera && velocidadActual.getSecond()>ConstantesJuego.VELOCIDAD_MAXIMA_CAIDA){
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
        if(nivelDeCongelamiento < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && xyposition.getSecond() >= trampa.getPosition().getSecond() + trampa.getHitBox()[1]/2){
            setEstado(new EstadoRanaDeFuegoMuriendo(this));
        }
        else if(xyposition.getSecond() < trampa.getPosition().getSecond() + trampa.getHitBox()[1]/2){
            if(direccion == 'r'){
                direccion = 'l';
            }
            else {
                direccion = 'r';
            }
        }
        else if(nivelDeCongelamiento >= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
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

            if(getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                velocidadActual.setFirst( 1);
            }
        }
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        int yPlataforma = plataformaMovil.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaMovil.getHitBox()[1]/2) {
            xyposition.setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + hitbox[1]/2);
            xyposition.setSecond(xyposition.getSecond() + plataformaMovil.getVelocidad().getSecond());
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        xyposition.setFirst(xyposition.getFirst() + plataformaMovil.getVelocidad().getFirst());
        
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() <= yPlataforma+plataformaMovil.getHitBox()[1]*2/3 && xyposition.getSecond() >yPlataforma+plataformaMovil.getHitBox()[1]*1/6){
            switch (direccion) {
                case 'l' -> {direccion = 'r';}
                case 'r' -> {direccion = 'l';}
            }
        }
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        else if (velocidadActual.getSecond() < 0 && xyposition.getSecond() <= yPlataforma+plataformaEstatica.getHitBox()[1]*2/3 && xyposition.getSecond() >yPlataforma+plataformaEstatica.getHitBox()[1]*1/6){
            switch (direccion) {
                case 'l' -> {direccion = 'r';}
                case 'r' -> {direccion = 'l';}
            }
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
        if (puedeGolpear && nivelDeCongelamiento!=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && !bolaDeNieve.getEstadoInterrumpido()){
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
            if (nivelDeCongelamiento<=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX) {      
                if(nivelDeCongelamiento==0){
                    setEstado(new EstadoRanaDeFuegoSemiCongelada(this));
                    estadoInterrumpido = true;
                }
                nivelDeCongelamiento = (nivelDeCongelamiento+bolaDeNieve.getDanio()<ConstantesJuego.NIVEL_CONGELAMIENTO_MAX ? nivelDeCongelamiento+bolaDeNieve.getDanio() : ConstantesJuego.NIVEL_CONGELAMIENTO_MAX);
                if (nivelDeCongelamiento == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                    setEstado(new EstadoRanaDeFuegoCongelado(this));
                    estadoInterrumpido = true;
                }
            }
            observer.actualizar();
        }
    }

    public void visitBro(Bro bro) {
        int yBro = bro.getPosition().getSecond();
        // Si el enemigo visita al bro, es porque esta congelado
        if(nivelDeCongelamiento>=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && puedeGolpear && yBro >= xyposition.getSecond() && velocidadActual.getFirst()==0){
            this.setDireccion(bro.getDireccion());
            this.setVelocidad(ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X, 0);
        }
        else if(nivelDeCongelamiento<=0 && puedeGolpear){
            bro.restarVida();
        }
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        int xPared = paredDestructible.getPosition().getFirst();
        int yPared = paredDestructible.getPosition().getSecond();

        if (xPared-paredDestructible.getHitBox()[0]/2>xyposition.getFirst()+hitbox[0]/3) {
            xyposition.setFirst(xPared - paredDestructible.getHitBox()[0]/2 - hitbox[0]/2 - velocidadActual.getFirst());
            direccion = 'l';
        } else if (xPared+paredDestructible.getHitBox()[0]/2<xyposition.getFirst()-hitbox[0]/3) {
            xyposition.setFirst(xPared + paredDestructible.getHitBox()[0]/2 + hitbox[0]/2 + velocidadActual.getFirst());
            direccion = 'r';
        } else if (yPared-paredDestructible.getHitBox()[1]/2>xyposition.getSecond()+hitbox[1]/3){
            xyposition.setSecond(yPared - paredDestructible.getHitBox()[1]/2 - hitbox[1]/2);
            velocidadActual.setSecond(0);

        } else if (yPared+paredDestructible.getHitBox()[1]/2<xyposition.getSecond()-hitbox[1]/3){
            xyposition.setSecond(yPared + paredDestructible.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        
        if(nivelDeCongelamiento == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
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
       int xPared = pared.getPosition().getFirst();
        int yPared = pared.getPosition().getSecond();

        if (xPared-pared.getHitBox()[0]/2>xyposition.getFirst()+hitbox[0]/3) {
            xyposition.setFirst(xPared - pared.getHitBox()[0]/2 - velocidadActual.getFirst() - hitbox[0]/2);
            direccion = 'l';
        } else if (xPared+pared.getHitBox()[0]/2<xyposition.getFirst()-hitbox[0]/3) {
            xyposition.setFirst(xPared + pared.getHitBox()[0]/2 + velocidadActual.getFirst() + hitbox[0]/2);
            direccion = 'r';
        } else if (yPared-pared.getHitBox()[1]/2>xyposition.getSecond()+hitbox[1]/3){
            xyposition.setSecond(yPared - pared.getHitBox()[1]/2 - hitbox[1]/2);
            velocidadActual.setSecond(0);

        } else if (yPared+pared.getHitBox()[1]/2<xyposition.getSecond()-hitbox[1]/3){
            xyposition.setSecond(yPared + pared.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }

        if(nivelDeCongelamiento == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && (xyposition.getSecond()<=ConstantesVista.TAMANIO_TILES*3)){
            setEstado(new EstadoRanaDeFuegoMuriendo(this));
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
        if(enemigo.getNivelDeCongelamiento()>= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && enemigo.getVelocidad().getFirst() != 0){
            setEstado(new EstadoRanaDeFuegoMuriendo(this));
        }
    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {}
    
    public void resetarVelocidad(){
        setVelocidad(2, 0);
    }
}

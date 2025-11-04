package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;

import java.util.random.RandomGenerator;

import Entidades.Skin;
import Juego.ConstantesJuego;
import Juego.Nivel.ConstanteEntidades;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoRanaDeFuego.EstadoRanaDeFuego;
import States.EstadoEnemigos.EstadoRanaDeFuego.EstadoRanaDeFuegoCongelado;
import States.EstadoEnemigos.EstadoRanaDeFuego.EstadoRanaDeFuegoEstatica;
import States.EstadoEnemigos.EstadoRanaDeFuego.EstadoRanaDeFuegoMuriendo;
import States.EstadoEnemigos.EstadoRanaDeFuego.EstadoRanaDeFuegoSemiCongelada;
import Visitor.MovibleColisionante;

public class RanaDeFuego extends EnemigoCongelable{

    private EstadoRanaDeFuego estadoActual;

    public RanaDeFuego(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
<<<<<<< HEAD

    }

    public void actualizarEstado(){
        if(!estadoInterrumpido && tocandoPiso){
            if(getClaveEstado() == "static"){
                int r = RandomGenerator.getDefault().nextInt(2);
                switch (r){
                    case 0 -> {setEstado(new EstadoEnemigoCaminando(this));}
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

    public void atacar(){
        observer.actualizar();
        switch (direccion){
            case 'r' -> {
                nivel.getCreadorDeEntidad().createEntity('g', xyposition.getFirst()+ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
            case 'l' -> {
                nivel.getCreadorDeEntidad().createEntity('g', xyposition.getFirst()-ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
        }
=======
        estadoActual = new EstadoRanaDeFuegoEstatica(this);
>>>>>>> cdee415b166b3653035142d6c1f8856a2a80daf2
    }
    
    public void accionar() {
        tocandoPiso = false;
        aplicarGravedad();
<<<<<<< HEAD
        ((EstadoEnemigo)estadoActual).accionar();
=======
        estadoActual.accionar();
>>>>>>> cdee415b166b3653035142d6c1f8856a2a80daf2
        observer.actualizar();
    }

    public void aplicarGravedad() {
        if(!tocandoPiso){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        } 
        nivel.chequearColisiones(this);
    }
    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigoCongelable(this);
    }

    // visits que no son necesarios implementar
    public void visitPowerUp(PowerUp powerUp) {}
    public void visitTrampa(Trampa trampa) {}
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

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) { }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        estadoInterrumpido = true;
        setVelocidad(0, 0);
        bolaDeNieve.eliminarse();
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

    public void visitBro(Bro bro) {
        // Si el enemigo visita al bro, es porque esta congelado
        if(nivelDeCongelamiento>=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            this.setDireccion(bro.getDireccion());
            this.setVelocidad(ConstanteEntidades.VELOCIDAD_BOLA_NIEVE_X, 0);
            //accionar();
        }
        else if(nivelDeCongelamiento<=0){
            bro.restarVida();
        }
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        if (paredDestructible.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
            setDireccion('l');
            //accionar();
        }
        else {
            xyposition.setFirst(xyposition.getFirst()+1);
            setDireccion('r');
            //accionar();
        }
    }

 
    public void visitEscalera(Escalera escalera) {
        // TODO
        int numeroAleatorio = (int) (Math.random() * 2) + 1;
        if(numeroAleatorio==1){
            //TODO subirEscalera();
        }
    } 

    public void visitPared(Pared pared) {
        if(nivelDeCongelamiento == 0){
            if (pared.getPosition().getFirst()>xyposition.getFirst()){
                xyposition.setFirst(xyposition.getFirst()-1);
                setDireccion('l');
                //accionar();
            }
            else { 
                xyposition.setFirst(xyposition.getFirst()+1);
                setDireccion('r');
                //accionar();
            }
        }
        else if(nivelDeCongelamiento == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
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

<<<<<<< HEAD
    @Override
    public void descongelarse() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'descongelarse'");
    }
=======
    public void descongelarse(){
        nivelDeCongelamiento --;
        if(nivelDeCongelamiento == 0){
            estadoInterrumpido=false;
            setEstado(new EstadoRanaDeFuegoEstatica(this));
        } else{
            setEstado(new EstadoRanaDeFuegoSemiCongelada(this));
        }
        System.out.println(nivelDeCongelamiento); //Se puede sacar
        //observer.actualizar();
    }

    public void setEstado(EstadoRanaDeFuego estadoActual){
        this.estadoActual = estadoActual;
    }

    public String getClaveEstado(){
        return estadoActual.getClaveState();
    }

    public void visitEnemigoCongelable(EnemigoCongelable enemigo) {
        if(enemigo.getNivelDeCongelamiento()>= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            setEstado(new EstadoRanaDeFuegoMuriendo(this));
        }
    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {}
>>>>>>> cdee415b166b3653035142d6c1f8856a2a80daf2
    
}

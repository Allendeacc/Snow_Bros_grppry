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
import Juego.Nivel.ConstanteEntidades;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.*;
import Visitor.MovibleColisionante;

public class RanaDeFuego extends EnemigoCongelable implements Atacante {

    public RanaDeFuego(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    public void atacar(){
        System.out.println("la rana ataco");
        switch (direccion){
            case 'r' -> {
                nivel.getCreadorDeEntidad().createEntity('g', xyposition.getFirst()+ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
            case 'l' -> {
                nivel.getCreadorDeEntidad().createEntity('g', xyposition.getFirst()-ConstantesVista.TAMANIO_TILES/2,xyposition.getSecond()+ConstantesVista.TAMANIO_TILES/2,direccion);
            }
        }
        observer.actualizar();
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
    
    public void accionar() {
        tocandoPiso = false;
        aplicarGravedad();
        ((EstadoEnemigo) estadoActual).accionar();
        observer.actualizar();
    }

    public void moverse(){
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

    public void aplicarGravedad() {
        if(!tocandoPiso){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        } 
        nivel.chequearColisiones(this);
    }
    
    private void moverAIzq(){
        xyposition.setFirst(xyposition.getFirst()-velocidadActual.getFirst());
    }

    private void moverADere(){
        xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());
    }

    public void resetarVelocidad() {
        //todo
    }
    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    // visits que no son necesarios implementar
    public void visitPowerUp(PowerUp powerUp) {}
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}
    public void visitTrampa(Trampa trampa) {}
    public void visitProyectil(Proyectil proyectil) {}
    public void visitEnemigo(Enemigo enemigo) {}

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
        plataformaMovil.visitEnemigo(this);
        tocandoPiso = true;
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        int xPlataforma = plataformaEstatica.getPosition().getFirst();
        int alturaRana = hitbox[1];

        // Si viene cayendo y toca la parte superior de la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() >= yPlataforma+20) {
            // Alinear con la plataforma
            xyposition.setSecond(yPlataforma + alturaRana);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        // Como la velocidad en y es >0 esta saltando
        else if(velocidadActual.getSecond() > 0 && xyposition.getSecond() == yPlataforma){
            // Alineo con la plataforma
            xyposition.setSecond(yPlataforma + alturaRana);
            xyposition.setFirst(xPlataforma); //tendria que preguntar de que lado se hace xq alineo
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO
        nivel.eliminarEntidad(plataformaQuebradiza);
        tocandoPiso = true;
        moverse();
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        estadoInterrumpido = true;
        eliminarse();
        nivel.eliminarEnemigo(this);
        nivel.eliminarMovibleColisionante(this);
        //todo lo que involucra ELIMINARSE no corresponde, en todo caso 
        if(getNivelDeCongelamiento()>=5){
            setEstado(new EstadoEnemigoCongelado(this));          
        } else {
            setEstado(new EstadoEnemigoSemiCongelado(this));
        }
    }

    public void visitBro(Bro bro) {
        // Si el enemigo visita al bro, es porque esta congelado
        if(estadoActual.getClaveState() == "frozen"){
            this.setDireccion(bro.getDireccion());
            this.setVelocidad(ConstanteEntidades.VELOCIDAD_BOLA_NIEVE_X, ConstanteEntidades.VELOCIDAD_BOLA_NIEVE_Y);
            moverse();
        }
        else if(estadoActual.getClaveState() != "semi-frozen"){
            bro.restarVida();
        }
    }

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

 
    public void visitEscalera(Escalera escalera) {
        // TODO
        int numeroAleatorio = (int) (Math.random() * 2) + 1;
        if(numeroAleatorio==1){
            //TODO subirEscalera();
        }
    } 

    public void visitPared(Pared pared) {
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

    public void elegirDireccion(){
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroRandom) {
            case 0: setDireccion('r'); break;
            case 1: setDireccion('l'); break;
        }
    }
    
}

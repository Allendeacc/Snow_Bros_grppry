package Entidades.Enemigos;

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

import Grafica.ConstantesTeclado;

import java.util.random.RandomGenerator;

import Entidades.Skin;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;

import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;

import States.EstadoEnemigos.EstadoEnemigoCaminando;
import States.EstadoEnemigos.EstadoEnemigoCayendo;
import States.EstadoEnemigos.EstadoEnemigoCongelado;
import States.EstadoEnemigos.EstadoEnemigoEstatico;
import States.EstadoEnemigos.EstadoEnemigoSaltando;
import States.EstadoEnemigos.EstadoEnemigoSemiCongelado;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class TrollAmarillo extends EnemigoCongelable {

    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_DIR = 90; 

    public TrollAmarillo(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        contadorAcciones = 0;
    }

    public void accionar() {
        
        tocandoPiso = false;
        contadorAcciones++;
        // Lógica para cambiar de dirección cada INTERVALO_CAMBIO_DIR ticks
        if (contadorAcciones >= INTERVALO_CAMBIO_DIR ) {
            contadorAcciones = 0;
            
            setEstado(new EstadoEnemigoEstatico(this));
            
            int r = RandomGenerator.getDefault().nextInt(2); // 0,1
            System.out.println(r);
            switch(r) {
                case 0: setDireccion('r'); break;
                case 1: setDireccion('l'); break;
                //case 2: setDireccion('d'); break;
            }
            
        }
        aplicarGravedad();
        moverse();
        observer.actualizar();
    }

    public void moverse() {
        if(tocandoPiso && estadoActual.getClaveState() != "frozen"){
            switch(direccion) {
                case 'r':{
                    moverADere();
                    break;
                }
                case 'l':{
                    moverAIzq();
                    break;
                }
            }
            setEstado(new EstadoEnemigoCaminando(this));
        } else if(!tocandoPiso){
            setEstado(new EstadoEnemigoCayendo(this));
        }
        //Si esta hecho bola de nieve no quiero que me cambie el estado nunca, ya que sigue en estado bola de nieve
            else if(estadoActual.getClaveState() == "frozen"){
                switch(direccion) {
                case 'r':{
                    moverADere();
                    break;
                }
                case 'l':{
                    moverAIzq();
                    break;
                }
                }
            } 
        observer.actualizar();
        //resetarVelocidad();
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

    public void saltar(){
        //puedeSaltar();
        velocidadActual.setSecond(ConstantesJuego.ALTURA_SALTO);
        tocandoPiso = false;
    }

    //private boolean puedeSaltar(){} ESTA COMPLICADO :SKULL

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
        int alturaTroll = hitbox[1];

        // Si viene cayendo y toca la parte superior de la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() >= yPlataforma+20) {
            // Alinear con la plataforma
            xyposition.setSecond(yPlataforma + alturaTroll);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        // Como la velocidad en y es >0 esta saltando
        else if(velocidadActual.getSecond() > 0 && xyposition.getSecond() == yPlataforma){
            // Alineo con la plataforma
            xyposition.setSecond(yPlataforma + alturaTroll);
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
        // TODO
        bro.visitEnemigo(this);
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

}
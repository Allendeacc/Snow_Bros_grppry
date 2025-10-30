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
        tocandoPiso=false;
        System.out.println(estadoActual.getClaveState());
        contadorAcciones++;
        // Lógica para cambiar de dirección cada INTERVALO_CAMBIO_DIR ticks
        if (contadorAcciones >= INTERVALO_CAMBIO_DIR) {
            contadorAcciones = 0;

            setEstado(new EstadoEnemigoEstatico(this));
            
            int r = RandomGenerator.getDefault().nextInt(2); // 0,1 lo acorte para probar

            switch(r) {
                case 0: setDireccion('r'); break;
                case 1: setDireccion('l'); break;
                //case 2: setDireccion('u'); break;
                //case 3: setDireccion('d'); break;
            }
        }
        moverse();
        aplicarGravedad();
        observer.actualizar();
    }

    public void setDireccion(char nuevaDireccion) {
        direccion = nuevaDireccion;
    }

    public void moverse() {
        nivel.chequearColisiones(this);
        // Movimiento horizontal y vertical según la dirección
        if(tocandoPiso){
            switch(direccion) {
                case 'r': moverADere(); break;
                case 'l': moverAIzq(); break;
                // case 'u': saltar(); break;
                // case 'd': 
            }
        }
        observer.actualizar();
        aplicarGravedad();
        resetarVelocidad();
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
        if(tocandoPiso){
            setEstado(new EstadoEnemigoCaminando(this));
        }
        direccion = ConstantesTeclado.IZQUIERDA;
    }

    private void moverADere(){
        xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());
        if(tocandoPiso){
            setEstado(new EstadoEnemigoCaminando(this));
        }
        direccion = ConstantesTeclado.DERECHA;
    }

    public void saltar(){
        if(tocandoPiso){
            velocidadActual.setSecond(ConstantesJuego.ALTURA_SALTO);
            tocandoPiso = false;
            setEstado(new EstadoEnemigoSaltando(this));
        }
    }

    // public void updateEstado() {
    //     // TODO
    // }
    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    // visits que no son necesarios implementar
    public void visitPowerUp(PowerUp powerUp) {}
    public void visitEnemigo(Enemigo enemigo) {}
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}
    public void visitTrampa(Trampa trampa) {}
    public void visitProyectil(Proyectil proyectil) {}


    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
        plataformaMovil.visitEnemigo(this);
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        int alturaTroll = hitbox[1];

        // Si viene cayendo y toca la parte superior de la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() >= yPlataforma) {
            // Alinear con la plataforma
            xyposition.setSecond(yPlataforma + alturaTroll);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        else{
            if(velocidadActual.getSecond()==0){
                tocandoPiso= true;
                System.out.println("llegue");
            }
            else{
                tocandoPiso= false;
            }
        }   
        
        
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        // TODO
        nivel.eliminarEntidad(plataformaQuebradiza);
        moverse();
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        eliminarse();
        nivel.eliminarEnemigo(this);
        nivel.eliminarMovibleColisionante(this);
        if(getNivelDeCongelamiento()>=5){
            setEstado(new EstadoEnemigoCongelado(this));           
        } else {setEstado(new EstadoEnemigoSemiCongelado(this));}
        //updateEstado(); //todo 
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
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
import States.EstadoEnemigos.EstadoEnemigoCaminando;
import States.EstadoEnemigos.EstadoEnemigoCayendo;
import States.EstadoEnemigos.EstadoEnemigoEstatico;
import States.EstadoEnemigos.EstadoEnemigoSaltando;
import Visitor.MovibleColisionante;

public class Fantasma extends EnemigoNoCongelable{
    private char aplicoMovimientoEnY;

    public Fantasma(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel);
        this.direccion=direccion;
        estadoActual= new EstadoEnemigoCaminando(this);
        setVelocidad(velocidadActual.getFirst()+2, 3);
        tocandoPiso= true;
    }

    public void accionar(){
        System.out.println("hola");
        ((EstadoEnemigo) estadoActual).accionar();
        observer.actualizar();          
    }

    public void actualizarEstado(){
        setEstado(new EstadoEnemigoCaminando(this));
    }

    public void elegirDireccion(){
        int numeroRandom = RandomGenerator.getDefault().nextInt(4); 
            switch(numeroRandom) {
                case 0: {
                    setDireccion('r');
                    aplicoMovimientoEnY= 'u';
                    break;
                }
                case 1: {
                    setDireccion('l'); 
                    aplicoMovimientoEnY= 'u';
                    break;
                }
                case 2: {
                    setDireccion('r'); 
                    aplicoMovimientoEnY= 'd';
                    break;
                }
                case 3: {   
                    setDireccion('l'); 
                    aplicoMovimientoEnY= 'd';
                    break;
                }
            }
    }

    public void moverse() {
        switch (getDireccion()) {
            case 'r':{
                moverADere();
                break;
            }
            case 'l':{
                moverAIzq();
                break;
            }

        }

        switch (aplicoMovimientoEnY) {
            case 'u':{
                moverAArriba();
                break;
            }
            case 'd':{
                moverAAbajo();
                break;
            }
        }
    }

    private void moverAIzq(){
        if(xyposition.getFirst()-hitbox[0]/2>0){   
            xyposition.setFirst(xyposition.getFirst()-velocidadActual.getFirst());
        }
    }

    private void moverADere(){
        if(xyposition.getFirst()+hitbox[0]/2< ConstantesVista.PANEL_ANCHO){
            xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());
        }
    }

    private void moverAAbajo(){
        if(xyposition.getSecond()-hitbox[1]/2>0){
            xyposition.setSecond(xyposition.getSecond()-velocidadActual.getSecond());
        }
    }

    private void moverAArriba(){
        if(xyposition.getSecond()+hitbox[1]/2< ConstantesVista.PANEL_ALTO){
            xyposition.setSecond(xyposition.getSecond()+velocidadActual.getSecond());
        }
    }

    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigo(this);
    }

    public void visitBro(Bro bro){
        bro.restarVida();
    }

    public void visitPowerUp(PowerUp powerUp) {}

    public void visitEnemigo(Enemigo enemigo) {}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}
 
    public void visitParedDestructible(ParedDestructible paredDestructible) {}

    public void visitTrampa(Trampa trampa) {}

    public void visitEscalera(Escalera escalera) {}

    public void visitPared(Pared pared) {}

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {}

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {}

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {}

    public void visitProyectil(Proyectil proyectil) {}

    public void aplicarGravedad() {}

    public void resetarVelocidad() {}
    
}

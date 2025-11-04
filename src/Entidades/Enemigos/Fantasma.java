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
import States.EstadoEnemigos.EstadoFantasma.EstadoFantasma;
import States.EstadoEnemigos.EstadoFantasma.EstadoFantasmaCaminando;
import Visitor.MovibleColisionante;

public class Fantasma extends EnemigoNoCongelable{
    private char aplicoMovimientoEnY;
    private EstadoFantasma estadoActual;

    public Fantasma(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel);
        this.direccion=direccion;
        estadoActual= new EstadoFantasmaCaminando(this);
        setVelocidad(velocidadActual.getFirst()+2, 3);
        tocandoPiso= true;
    }

    public void setEstado(EstadoFantasma estado){
        estadoActual=estado;
    }

    public void accionar(){
        estadoActual.accionar();
        observer.actualizar();         
    }

    public char getMovimientoEnY(){
        return aplicoMovimientoEnY;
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
    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigoNoCongelable(this);
    }

    public void visitBro(Bro bro){
        bro.restarVida();
    }

    public void visitPowerUp(PowerUp powerUp) {}

    public void visitEnemigoCongelable(EnemigoCongelable enemigo) {}

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}
 
    public void visitParedDestructible(ParedDestructible paredDestructible) {}

    public void visitTrampa(Trampa trampa) {}

    public void visitEscalera(Escalera escalera) {}

    public void visitPared(Pared pared){}

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {}

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {}

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {}

    public void visitProyectil(Proyectil proyectil) {}

    public void aplicarGravedad() {}

    public void resetarVelocidad() {}
    
}

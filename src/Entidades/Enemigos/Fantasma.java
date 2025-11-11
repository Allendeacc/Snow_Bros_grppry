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

import java.util.random.RandomGenerator;

import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoCalabaza.EstadoCalabazaQuieto;
import States.EstadoEnemigos.EstadoFantasma.*;
import Visitor.MovibleColisionante;

public class Fantasma extends EnemigoNoCongelable{
    private char aplicoMovimientoEnY;
    private EstadoFantasma estadoActual;

    public Fantasma(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel);
        this.direccion=direccion;
        estadoActual= new EstadoFantasmaApareciendo(this);
        setVelocidad(velocidadActual.getFirst()+2, 3);
        tocandoPiso= true;
    }

    public void setEstado(EstadoFantasma estado){
        estadoActual=estado;
    }

    @Override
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
                case 0 ->  {
                    setDireccion('r');
                    aplicoMovimientoEnY= 'u';
                }
                case 1 ->  {
                    setDireccion('l'); 
                    aplicoMovimientoEnY= 'u';
                }
                case 2 ->  {
                    setDireccion('r'); 
                    aplicoMovimientoEnY= 'd';
                }
                case 3 ->  {   
                    setDireccion('l'); 
                    aplicoMovimientoEnY= 'd';
                }
            }
    }
    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigoNoCongelable(this);
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        estadoActual.visitBolaDeNieve(bolaDeNieve);
    }

    @Override
    public void visitBro(Bro bro){
        estadoActual.visitBro(bro);
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        estadoActual.visitEnemigoCongelable(enemigo);
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){
        estadoActual.visitEnemigoNoCongelable(enemigo);
    }
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        estadoActual.visitPlataformaEstatica(plataformaEstatica);
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        estadoActual.visitPlataformaMovil(plataformaMovil);
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        estadoActual.visitPlataformaQuebradiza(plataformaQuebradiza);
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        estadoActual.visitSueloResbaladizo(sueloResbaladizo);
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        estadoActual.visitParedDestructible(paredDestructible);
    }

    @Override
    public void visitPared(Pared pared){
        estadoActual.visitPared(pared);
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){
        estadoActual.visitPowerUp(powerUp);
    }

    @Override
    public void visitTrampa(Trampa trampa){
        estadoActual.visitTrampa(trampa);
    }

    @Override
    public void visitEscalera(Escalera escalera){
        estadoActual.visitEscalera(escalera);
    }

    @Override
    public void visitProyectil(Proyectil proyectil){
        estadoActual.visitProyectil(proyectil);
    }

    public void aplicarGravedad() {}

    public void resetarVelocidad() {}

    public boolean getPuedeGolpear() {
        return puedeGolpear;
    }

    @Override
    public void dormirse(){
        estadoActual = new EstadoFantasmaQuieto(this);
    }

    @Override
    public void despertarse(){
        estadoActual.actualizarEstado();
    }
    
}

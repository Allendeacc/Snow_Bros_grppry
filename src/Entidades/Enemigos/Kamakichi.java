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
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;
import States.EstadoEnemigos.EstadoKamakichi.*;
import Utilities.Pair;
import Visitor.MovibleColisionante;
import java.util.random.RandomGenerator;

public class Kamakichi extends Jefe {

    protected EstadoKamakichi estadoActual;
    private char aplicoMovimientoEnY;

    public Kamakichi(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        velocidadActual = new Pair<>(0, 2);
        hitbox = new int[] {ConstantesVista.TAMANIO_TILES*6, ConstantesVista.TAMANIO_TILES*3};
        tocandoPiso = true;
        estadoActual = new EstadoKamakichiApareciendo(this);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigoCongelable(this);
    }

    public void accionar() {
        estadoActual.accionar();
        observer.actualizar();
    }
    
    public void visitPowerUp(PowerUp powerUp) {}

    public void visitEnemigo(Enemigo enemigo) {}

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        if(!bolaDeNieve.getEstadoInterrumpido()){
            nivelDeCongelamiento += bolaDeNieve.getDanio();
            if (nivelDeCongelamiento>30) estadoInterrumpido = true;
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
        }
    }

    public void visitBro(Bro bro) {
        if(puedeGolpear){
            bro.restarVida();
        }
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}
    public void visitParedDestructible(ParedDestructible paredDestructible) {}
    public void visitTrampa(Trampa trampa) {}
    public void visitEscalera(Escalera escalera) {}
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {}
    public void visitProyectil(Proyectil proyectil) {}

    public void resetarVelocidad() {}

    public void elegirDireccion(){
        int numeroAleatorio = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroAleatorio) {
            case 0: {aplicoMovimientoEnY = 'u'; break;}
            case 1: {aplicoMovimientoEnY = 'd'; break;}
        }
    }

    public char getIntencionVertical(){
        return aplicoMovimientoEnY;
    }

    public void setIntencionVertical(char intencion){
        aplicoMovimientoEnY = intencion;
    }

    public void visitPared(Pared pared) {}

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {}

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {}

    public void descongelarse() {
        //todo
    }

    public void visitEnemigoCongelable(EnemigoCongelable enemigo) {
        if(getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            setNivelDeCongelamiento(this.getNivelDeCongelamiento() + 5);
        }
        else{
            setEstado(new EstadoKamakichiMuriendo(this));
        }
    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {}

    public void aplicarGravedad() {}

    public void setEstado(EstadoKamakichi estadoActual){
        this.estadoActual = estadoActual;
    }
    
    public void eliminarse(){
        nivel.eliminarEnemigo(this);
        nivel.eliminarEnemigoMatable(this);
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
        nivel.agregarPuntaje(5000);
    }
}
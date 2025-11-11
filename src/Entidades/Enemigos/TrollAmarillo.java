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
import States.EstadoEnemigos.EstadoTrollAmarillo.*;
import Utilities.Pair;
import Visitor.MovibleColisionante;
import java.util.random.RandomGenerator;

public class TrollAmarillo extends EnemigoCongelable{

    private EstadoTrollAmarillo estadoActual;
    private boolean bajando;

    public TrollAmarillo(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES*2/3, ConstantesVista.TAMANIO_TILES-2};
        velocidadActual = new Pair<>(4, 0);
        estadoActual = new EstadoTrollAmarilloApareciendo(this);
        bajando = false;
    }

    public void setEstado(EstadoTrollAmarillo estado){
        this.estadoActual = estado;
    }

    public void accionar() {
        tocandoPiso = false;
        aplicarGravedad();
        estadoActual.accionar();
        observer.actualizar();
    }

    public void elegirDireccion(){
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroRandom) {
            case 0 -> setDireccion('r'); 
            case 1 -> setDireccion('l');
        }
    }

    public void aplicarGravedad() {
        if(!tocandoPiso && velocidadActual.getSecond()>ConstantesJuego.VELOCIDAD_MAXIMA_CAIDA){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
        }
        nivel.chequearColisiones(this);
        xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
    }

    public void descongelarse(){
        nivelDeCongelamiento --;
        if(nivelDeCongelamiento == 0){
            estadoInterrumpido=false;
            setEstado(new EstadoTrollAmarilloEstatico(this));
        } else{
            setEstado(new EstadoTrollAmarilloSemiCongelado(this));
        }
    }
    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigoCongelable(this);
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        estadoActual.visitBolaDeNieve(bolaDeNieve);
    }

    public void visitBro(Bro bro){
        estadoActual.visitBro(bro);
    }

    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        estadoActual.visitEnemigoCongelable(enemigo);
    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){
        estadoActual.visitEnemigoNoCongelable(enemigo);
    }
    
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        estadoActual.visitPlataformaEstatica(plataformaEstatica);
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        estadoActual.visitPlataformaMovil(plataformaMovil);
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        estadoActual.visitPlataformaQuebradiza(plataformaQuebradiza);
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        estadoActual.visitSueloResbaladizo(sueloResbaladizo);
    }

    public void visitParedDestructible(ParedDestructible paredDestructible){
        estadoActual.visitParedDestructible(paredDestructible);
    }

    public void visitPared(Pared pared){
        estadoActual.visitPared(pared);
    }

    public void visitPowerUp(PowerUp powerUp){
        estadoActual.visitPowerUp(powerUp);
    }

    public void visitTrampa(Trampa trampa){
        estadoActual.visitTrampa(trampa);
    }

    public void visitEscalera(Escalera escalera){
        estadoActual.visitEscalera(escalera);
    }

    public void visitProyectil(Proyectil proyectil){
        estadoActual.visitProyectil(proyectil);
    }

    public void resetarVelocidad(){
        setVelocidad(2, 0);
    }

    public boolean getPuedeGolpear() {
        return puedeGolpear;
    }

    public void setEstadoInterrumpido(boolean estadoInterrumpido){
        this.estadoInterrumpido = estadoInterrumpido;
    }

    public void setBajando(boolean bajando){
        this.bajando = bajando;
    }

    public boolean getBajando(){
        return bajando;
    }

    @Override
    public void dormirse(){
        estadoActual = new EstadoTrollAmarilloQuieto(this);
    }

    @Override
    public void despertarse(){
        estadoActual.actualizarEstado();
    }
}
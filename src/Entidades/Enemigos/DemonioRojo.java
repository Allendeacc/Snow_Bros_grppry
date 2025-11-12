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
import States.EstadoEnemigos.EstadoDemonioRojo.*;
import Visitor.MovibleColisionante;
import java.util.random.RandomGenerator;

public class DemonioRojo extends EnemigoCongelable {

    private boolean tocandoEscalera;
    private EstadoDemonioRojo estadoActual;
    
    public DemonioRojo(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        estadoActual = new EstadoDemonioRojoApareciendo(this);
        tocandoEscalera = false;
        hitbox = new int[]{6*ConstantesVista.TAMANIO_TILES/8,ConstantesVista.TAMANIO_TILES-2};
    }

    public void accionar(){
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
        if(!tocandoPiso && !tocandoEscalera && velocidadActual.getSecond()>ConstantesJuego.VELOCIDAD_MAXIMA_CAIDA){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
        }

        tocandoEscalera = false;
        nivel.chequearColisiones(this);
        xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
    }

    public void resetarVelocidad(){
        setVelocidad(2, 0);
    }
    
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitEnemigoCongelable(this);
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

    public void descongelarse(){
        nivelDeCongelamiento --;

        if(nivelDeCongelamiento == 0){
            estadoInterrumpido = false;
            setEstado(new EstadoDemonioRojoEstatico(this));
            resetarVelocidad();

        } else{
            setEstado(new EstadoDemonioSemiCongelado(this));
        }
    }

    public void setEstado(EstadoDemonioRojo estadoActual){
        this.estadoActual = estadoActual;
    }

    public boolean isPuedeGolpear(){
        return puedeGolpear;
    }

    public void setEstadoInterrumpido(boolean estadoInterrumpido){
        this.estadoInterrumpido = estadoInterrumpido;
    }

    public boolean isTocandoEscalera() {
        return tocandoEscalera;
    }

    public void setTocandoEscalera(boolean tocandoEscalera){
        this.tocandoEscalera = tocandoEscalera;
    }

    @Override
    public void dormirse(){
        estadoActual = new EstadoDemonioRojoQuieto(this);
    }
    
    @Override
    public void despertarse(){
        estadoActual.actualizarEstado();
    }
}

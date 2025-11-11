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
import States.EstadoEnemigos.EstadoCalabaza.*;
import java.util.random.RandomGenerator;
public class Calabaza extends EnemigoNoCongelable{
    private EstadoCalabaza estadoActual;
    
    public Calabaza(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        estadoActual = new EstadoCalabazaApareciendo(this);
        hitbox = new int[]{6*ConstantesVista.TAMANIO_TILES/8,ConstantesVista.TAMANIO_TILES-2};
    }

    @Override
    public void accionar() {
        tocandoPiso = false;
        aplicarGravedad();
        estadoActual.accionar();
        observer.actualizar();
    }

    @Override
    public void aplicarGravedad() {
        if(!tocandoPiso){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        } 
        nivel.chequearColisiones(this);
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

    @Override
    public void elegirDireccion() {
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroRandom) {
            case 0 -> setDireccion('r');
            case 1 -> setDireccion('l');
        }
    }

    public void setEstado(EstadoCalabaza estadoCalabaza){
        estadoActual = estadoCalabaza;
    }

    public void descongelarse() {}

    public void setEstadoInterrumpido(boolean interrumpido){
        estadoInterrumpido = interrumpido;
    }

    public boolean getPuedeGolpear(){
        return puedeGolpear;
    }

    @Override
    public void dormirse(){
        estadoActual = new EstadoCalabazaQuieto(this);
    }

    @Override
    public void despertarse(){
        estadoActual.actualizarEstado();
    }
}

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
import Juego.Nivel.Nivel;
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

    @Override
    public void accionar() {
        estadoActual.accionar();
        observer.actualizar();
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

    public void resetarVelocidad() {}

    public void elegirDireccion(){
        int posicionEnY = getPosition().getSecond();
        int numeroAleatorio = RandomGenerator.getDefault().nextInt(4); 

        // Si kamachiki esta por debajo de la mitad de la pantalla que tienda a subir
        if (posicionEnY <= ConstantesVista.PANEL_ALTO/2) {
            switch(numeroAleatorio) {
                case 0,2,3: {aplicoMovimientoEnY = 'u'; break;}
                case 1: {aplicoMovimientoEnY = 'd'; break;}
            }
        }
        // Caso contrario que baje
        else {
            switch(numeroAleatorio) {
                case 0,2,3: {aplicoMovimientoEnY = 'd'; break;}
                case 1: {aplicoMovimientoEnY = 'u'; break;}
            }
        }
    }

    public char getIntencionVertical(){
        return aplicoMovimientoEnY;
    }

    public void setIntencionVertical(char intencion){
        aplicoMovimientoEnY = intencion;
    }

    public void descongelarse() {
        //todo
    }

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

    public boolean getPuedeGolpear() {
        return puedeGolpear;
    }

    public void setEstadoInterrumpido(boolean estadoInterrumpido) {
        this.estadoInterrumpido = estadoInterrumpido;
    }

    @Override
    public void dormirse(){
        estadoActual = new EstadoKamakichiQuieto(this);
    }

    @Override
    public void despertarse(){
        estadoActual.actualizarEstado();
    }
}
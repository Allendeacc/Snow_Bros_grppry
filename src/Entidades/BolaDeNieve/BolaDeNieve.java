package Entidades.BolaDeNieve;

import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Entidad;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoBolaDeNieve.*;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class BolaDeNieve extends Entidad implements MovibleColisionante{
    protected int danio, contadorHastaCaida;
    protected Pair<Integer, Integer> velocidadActual;
    protected EstadoBolaDeNieve estadoActual;
    protected boolean estadoInterrumpido;

    public BolaDeNieve(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x, y, skin, nivel);

        velocidadActual = new Pair<>(8, 0);

        hitbox = new int[]{ConstantesVista.TAMANIO_ESTANDAR_TILES/2,ConstantesVista.TAMANIO_ESTANDAR_TILES/2};
        this.direccion = direccion;

        contadorHastaCaida = 0;
        
        estadoActual = new EstadoBolaDeNieveDesplazandose(this);
        estadoInterrumpido = false;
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

    public void moverse(){
        aplicarGravedad();
        nivel.chequearColisiones(this);
        int nuevaX;
        
        if (direccion == 'r'){
            nuevaX = (int) (xyposition.getFirst() + velocidadActual.getFirst());
        } else {
            nuevaX = (int) (xyposition.getFirst() - velocidadActual.getFirst());
        }
        
        xyposition.setFirst(nuevaX);
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitBolaDeNieve(this);
    }

    public void accionar(){
        estadoActual.accionar();
        observer.actualizar();
    }

    public void eliminarse(){
        nivel.eliminarEntidad(this);
        nivel.eliminarMovibleColisionante(this);

        if (observer != null){
            observer.eliminarse();
        }
    }

    public void aplicarGravedad() {
        contadorHastaCaida++;

        if(contadorHastaCaida>ConstantesVista.FPS ){
            velocidadActual.setSecond(velocidadActual.getSecond()-ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond()+velocidadActual.getSecond());
        }

        if (contadorHastaCaida % 15 == 0 && velocidadActual.getFirst() > 0){
            velocidadActual.setFirst(velocidadActual.getFirst() - 1);
        }

        nivel.chequearColisiones(this); 
        observer.actualizar();
    }

    public boolean isEstadoInterrumpido() {
        return estadoInterrumpido;
    }

    public void setEstadoInterrumpido(boolean estadoInterrumpido){
        this.estadoInterrumpido = estadoInterrumpido;
    }

    public void setEstado(EstadoBolaDeNieve estado){
        estadoActual = estado;
    }

    public int getDanio(){
        return danio;
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public Pair<Integer, Integer> getVelocidad(){
        return velocidadActual;
    }

    public void setVelocidad(int velocidadX, int velocidadY){
        velocidadActual.setFirst(velocidadX);
        velocidadActual.setSecond(velocidadY);
    }
}
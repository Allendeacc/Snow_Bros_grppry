package Entidades.Plataformas;

import Entidades.*;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class PlataformaMovil extends Plataforma implements MovibleColisionante {
    protected String estado;
    protected Pair<Integer, Integer> velocidad;
    protected int posicionDeInicioEnX;
    protected int posicionDeInicioEnY;
    protected char tipoDeMovimiento;

    public PlataformaMovil(int x, int y, Skin skin, Nivel nivel, char tipoDeMovimiento){
        super(x,y,skin,nivel);
        velocidad = new Pair<>(1,1);
        skin.setTexturas("static.png");
        posicionDeInicioEnX=x;
        posicionDeInicioEnY=y;
        if(tipoDeMovimiento=='h'){
            direccion='r';
        }
        else{
            direccion='u';
        }
    }

    public void accionar(){
        moverse(); 
        observer.actualizar();
    }
    
    public void moverse(){
        if(tipoDeMovimiento=='v'){
            if(xyposition.getSecond() == posicionDeInicioEnY+(2*ConstantesVista.TAMANIO_TILES)){
                direccion='d';
            }
            else if(xyposition.getSecond()==posicionDeInicioEnY){
                direccion='u';
            }
        }
        else{
            if(xyposition.getFirst() == posicionDeInicioEnX+(2*ConstantesVista.TAMANIO_TILES)){
                System.out.println("a izq");
                direccion='l';
            }
            else if(xyposition.getFirst()==posicionDeInicioEnX){
                System.out.println("a dere");
                direccion='r';
            }
        }

        switch (direccion) {
            case 'd':{
                xyposition.setSecond(xyposition.getSecond()-velocidad.getSecond());
                break;
            }
        
            case 'u':{
                xyposition.setSecond(xyposition.getSecond()+velocidad.getSecond());
                break;
            }

            case 'l':{
                xyposition.setFirst(xyposition.getFirst()- velocidad.getFirst());
                break;
            }

            case 'r':{
                xyposition.setFirst(xyposition.getFirst()+ velocidad.getFirst());
                break;
            }
        }
    }

    @Override
    public void accept(MovibleColisionante colisionante) {
        colisionante.visitPlataformaMovil(this);
    }

    @Override
    public void visitPowerUp(PowerUp powerUp) {
        powerUp.getPosition().setFirst(xyposition.getFirst());
        powerUp.getPosition().setSecond(xyposition.getSecond()+hitbox[1]/2);
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo) {
        enemigo.visitPlataformaMovil(this);
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {
        enemigo.visitPlataformaMovil(this);
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        bolaDeNieve.visitPlataformaMovil(this);
    }

    @Override
    public void visitBro(Bro bro) {
        bro.visitPlataformaMovil(this);
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible) {
    }

    @Override
    public void visitTrampa(Trampa trampa) {
    }

    @Override
    public void visitEscalera(Escalera escalera) {
    }

    @Override
    public void visitPared(Pared pared) {
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
    }

    @Override
    public void visitProyectil(Proyectil proyectil) {
    }

    @Override
    public void setVelocidad(int velocidadX, int velocidadY) {
        velocidad.setFirst(velocidadX);
        velocidad.setSecond(velocidadY);
    }

    @Override
    public Pair<Integer, Integer> getVelocidad() {
        return velocidad;
    }

    @Override
    public void aplicarGravedad() {
    }

}

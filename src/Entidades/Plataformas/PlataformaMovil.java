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
        String nombreTextura;
        String grupoDePisos;
        switch (nivel.getNroPisoActual()) {
            case 3,4 -> {grupoDePisos = "2";}
            case 5,6 -> {grupoDePisos = "3";}
            case 7,8 -> {grupoDePisos = "4";}
            case 9 -> {grupoDePisos = "5";}
            case 10 -> {grupoDePisos = "6";}
            default -> {grupoDePisos = "1";}
        }
        nombreTextura = "plataformaMovil_"+grupoDePisos+".png";
        skin.setTexturas(nombreTextura);
        posicionDeInicioEnX=x;
        posicionDeInicioEnY=y;
        this.tipoDeMovimiento=tipoDeMovimiento;
        if(tipoDeMovimiento=='h'){
            direccion='r';
            velocidad.setSecond(0);
        }
        else{
            direccion='u';
            velocidad.setFirst(0);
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
                velocidad.setSecond(-1);
            }
            else if(xyposition.getSecond()==posicionDeInicioEnY){
                direccion='u';
                velocidad.setSecond(1);
            }
        }
        else{
            if(xyposition.getFirst() == posicionDeInicioEnX+(2*ConstantesVista.TAMANIO_TILES)){
                direccion='l';
                velocidad.setFirst(-1);
            }
            else if(xyposition.getFirst()==posicionDeInicioEnX){
                direccion='r';
                velocidad.setFirst(1);
            }
        }

        switch (direccion) {
            case 'd':{
                xyposition.setSecond(xyposition.getSecond()+ velocidad.getSecond());
                break;
            }
        
            case 'u':{
                xyposition.setSecond(xyposition.getSecond()+velocidad.getSecond());
                break;
            }

            case 'l':{
                xyposition.setFirst(xyposition.getFirst()+ velocidad.getFirst());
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
    public void visitProyectil(Proyectil proyectil) {
        nivel.eliminarEntidad(proyectil);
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
    public void aplicarGravedad() {}

    //metodos que no son necesarios implementar 
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}
    public void visitParedDestructible(ParedDestructible paredDestructible) {}
    public void visitTrampa(Trampa trampa) {}
    public void visitEscalera(Escalera escalera) {}
    public void visitPared(Pared pared) {}
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {}
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {}
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {}

    public char getTipoDeMovimiento(){
        return tipoDeMovimiento;
    }

    public void eliminarse(){
        nivel.eliminarEntidad(this);
        nivel.eliminarEntidadPisable(this);
        nivel.eliminarMovibleColisionante(this);
        
        observer.eliminarse();
    }
}

package Entidades.Proyectiles;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Entidad;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import States.EstadoProyectil.EstadoProyectil;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public abstract class Proyectil extends Entidad implements MovibleColisionante{ 
    protected Pair<Integer,Integer> velocidadActual;
    protected EstadoProyectil estadoActual;

    public Proyectil(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x,y,skin,nivel);
        velocidadActual = new Pair<>(8, 0);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES/ConstantesVista.ESCALADO_TILES/2,ConstantesVista.TAMANIO_TILES/ConstantesVista.ESCALADO_TILES/2};
        this.direccion = direccion;

        
    }

    public void setVelocidad(int vx, int vy) {
        velocidadActual.setFirst(vx);
        velocidadActual.setSecond(vy);
    }

    public Pair<Integer, Integer> getVelocidad() {
        return velocidadActual;
    }

    public void moverse(){
        nivel.chequearColisiones(this);
        int nuevaX;
        if (direccion == 'r'){
            nuevaX = xyposition.getFirst() + velocidadActual.getFirst();
        } else {
            nuevaX = xyposition.getFirst() - velocidadActual.getFirst();
        }
        
        xyposition.setFirst(nuevaX);
        observer.actualizar();
    }
    
    public abstract void accionar();

    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){
        bro.restarVida();
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
    }

    public void visitTrampa(Trampa trampa) {
        this.eliminarse();
    }

    public void visitParedDestructible(ParedDestructible plataforma){
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
    }

    public void visitEscalera(Escalera escalera){}

    public void visitPared(Pared pared){
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataforma) {
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        nivel.eliminarEntidad(plataforma);
        observer.eliminarse();
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataforma) {
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataforma) {
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
    }

    public void visitProyectil(Proyectil proyectil) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}

    public void accept(MovibleColisionante colisionante){
        colisionante.visitProyectil(this);
    }

}

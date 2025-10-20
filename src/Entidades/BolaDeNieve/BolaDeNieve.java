package Entidades.BolaDeNieve;

import Entidades.Entidad;
import Entidades.Skin;
import Entidades.Bro.Bro;
import Entidades.Enemigos.Enemigo;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.Plataforma;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class BolaDeNieve extends Entidad implements MovibleColisionante{
    protected int danio;
    protected float velocidad;
    protected boolean direccion; //true=dere, false=izq

    public BolaDeNieve(int x, int y, Skin skin, Nivel nivel, boolean direccion){
        super(x, y, skin, nivel, new int[]{3, 3}); // a chequear
        velocidad = 1.5f;
        this.direccion = direccion;
        danio = 1;
    }

    public int getDanio(){
        return danio;
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public float getVelocidad(){
        return velocidad;
    }

    public void setVelocidad(float velocidad){
        this.velocidad= velocidad;
    }

    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigo(Enemigo enemigo){
        enemigo.visitBolaDeNieve(this);
        eliminarse();
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}

    public void visitBro(Bro bro){}

    public void visitPlataforma(Plataforma plataforma){
        eliminarse();
    }
    
    public void visitProyectil(Proyectil proyectil){
    }

    public void moverse(float velocidad){
        int nuevaY = (int)(xyposition.getSecond() + nivel.GRAVEDAD/this.velocidad);
        if (direccion){
            int nuevaX = (int)(xyposition.getFirst() + velocidad);
            this.velocidad = velocidad - 0.1f;
            xyposition = new Pair<Integer,Integer>(nuevaX, nuevaY);
        }else{
            int nuevaX = (int)(xyposition.getFirst() - velocidad);
            this.velocidad = velocidad - 0.1f;
            xyposition = new Pair<Integer,Integer>(nuevaX, nuevaY);
        }
    }

    public void accept(MovibleColisionante colisionante) {
        colisionante.visitBolaDeNieve(this);
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        eliminarse();
    }

    public void visitParedDestructible(ParedDestructible paredDestructible){
        paredDestructible.eliminarse();
        eliminarse();
    }

    public void visitTrampa(Trampa trampa){
        eliminarse();
    }

    public void visitEscalera(Escalera escalera){}

    public void visitPared(Pared pared) {
        eliminarse();
    }
}
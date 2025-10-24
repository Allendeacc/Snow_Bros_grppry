package Entidades.BolaDeNieve;

import Juego.ConstantesJuego;
import Entidades.Entidad;
import Entidades.Skin;
import Entidades.Bro.Bro;
import Entidades.Enemigos.Enemigo;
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
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class BolaDeNieve extends Entidad implements MovibleColisionante{
    protected int danio;
    protected Pair<Integer, Integer> velocidadActual;

    public BolaDeNieve(int x, int y, Skin skin, Nivel nivel){
        super(x, y, skin, nivel);
        velocidadActual = new Pair<Integer,Integer>(2, 0);
        danio = 1;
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

    public void setVelocidad(int vx, int vy){
        velocidadActual.setFirst(vx);
        velocidadActual.setSecond(vy);
    }

    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigo(Enemigo enemigo){
        enemigo.visitBolaDeNieve(this); //muy bien no parece esto
        eliminarse();
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}

    public void visitBro(Bro bro){}

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        eliminarse();
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        eliminarse();
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        eliminarse();
        plataformaQuebradiza.eliminarse();
    }
    
    public void visitProyectil(Proyectil proyectil){
    }

    public void moverse(){ //TODO: arreglar este bolonqui
        int nuevaY = (int)(xyposition.getSecond() + ConstantesJuego.GRAVEDAD/this.velocidadActual.getSecond());
        if (direccion == 'r'){
            int nuevaX = (int)(xyposition.getFirst() + velocidadActual.getFirst());
            velocidadActual.setFirst((Integer)velocidadActual.getFirst() + 1);
            xyposition = new Pair<Integer,Integer>(nuevaX, nuevaY);
        }else{
            int nuevaX = (int)(xyposition.getFirst() - velocidadActual.getFirst());
            this.velocidadActual.setFirst(velocidadActual.getFirst() - 1);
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
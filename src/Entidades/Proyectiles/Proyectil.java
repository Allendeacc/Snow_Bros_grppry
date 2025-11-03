package Entidades.Proyectiles;

import Entidades.Entidad;
import Entidades.Skin;
import Entidades.BolaDeNieve.BolaDeNieve;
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
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public abstract class Proyectil extends Entidad implements MovibleColisionante{ 
    protected Pair<Integer,Integer> velocidadActual;

    public Proyectil(int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        hitbox = new int[] {ConstantesVista.TAMANIO_TILES/ConstantesVista.ESCALADO_TILES/2,ConstantesVista.TAMANIO_TILES/ConstantesVista.ESCALADO_TILES/2};
        velocidadActual = new Pair<>(2, 0); //generalizar en lo posible
    }

    public void moverse(){
        nivel.chequearColisiones(this);
        int nuevaX;
        if (direccion == 'r'){
            nuevaX = (int) (xyposition.getFirst() + velocidadActual.getFirst());
        } else {
            nuevaX = (int) (xyposition.getFirst() - velocidadActual.getFirst());
        }
        
        xyposition.setFirst(nuevaX);
    }
    
    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigo(Enemigo enemigo){}

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){
        bro.visitProyectil(this);
    }

    public void visitTrampa(Trampa trampa){}

    public void visitParedDestructible(ParedDestructible plataforma){
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
    }

    public void visitEscalera(Escalera escalera){}

    public void visitPared(Pared pared){
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataforma) {
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        nivel.eliminarEntidad(plataforma);
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataforma) {
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataforma) {
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
    }

    public void visitProyectil(Proyectil proyectil) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {}

    public void accept(MovibleColisionante colisionante){
        colisionante.visitProyectil(this);
    }

    public abstract void accionar();
}

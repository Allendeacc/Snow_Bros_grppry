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
import Entidades.Plataformas.Plataforma;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Entidades.Plataformas.PlataformaQuebradiza;
import Entidades.PowerUps.PowerUp;
import Juego.Nivel.Nivel;
import Visitor.MovibleColisionante;

public abstract class Proyectil extends Entidad implements MovibleColisionante{ 
    protected char direccion; // r right, l left, u up, d down
    protected float velocidad;

    public Proyectil(int x, int y, Skin skin, Nivel nivel){
        super(x , y,skin,nivel);
    }

    public abstract void moverse(float velocidad);
    public void visitPowerUp(PowerUp powerUp){
        powerUp.aplicarEfecto();
    }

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

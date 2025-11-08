package States.EstadoEnemigos.EstadoFantasma;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Enemigos.Fantasma;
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
import States.EstadoEntidad;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoFantasma implements EstadoEntidad, EstadoMovibleColisionante{
    protected Fantasma fantasma;
    protected int contadorAcciones;

    public EstadoFantasma(Fantasma fantasma){
        this.fantasma = fantasma;
        contadorAcciones = 0;
    }

    public abstract void accionar();
    public abstract void actualizarEstado();

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){ }

    @Override
    public void visitBro(Bro bro){
        if(fantasma.getPuedeGolpear()){
            bro.restarVida();
        }
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){}

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){}

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){}

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){}

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){}

    @Override
    public void visitPared(Pared pared){}

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){}

    @Override
    public void visitEscalera(Escalera escalera){}

    @Override
    public void visitProyectil(Proyectil proyectil){}
}

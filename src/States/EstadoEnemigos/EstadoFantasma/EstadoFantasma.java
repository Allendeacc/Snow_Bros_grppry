package States.EstadoEnemigos.EstadoFantasma;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import States.EstadoEntidad;
import States.EstadoQueAccionaYActualiza;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoFantasma implements EstadoEntidad, EstadoMovibleColisionante, EstadoQueAccionaYActualiza{
    protected Fantasma fantasma;
    protected int contadorAcciones;

    public EstadoFantasma(Fantasma fantasma){
        this.fantasma = fantasma;
        contadorAcciones = 0;
    }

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

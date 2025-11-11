package States.EstadoProyectil.EstadoBomba;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Entidades.Plataformas.PlataformaQuebradiza;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Bomba;
import Entidades.Proyectiles.Proyectil;
import States.EstadoEntidad;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoBomba implements EstadoEntidad, EstadoMovibleColisionante{

    protected Bomba bomba;

    public EstadoBomba(Bomba bomba){
        this.bomba = bomba;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();

    @Override
    public void visitBro(Bro bro) {
        bro.restarVida();
        bomba.setEstado(new EstadoBombaMuriendo(bomba));
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {}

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
    public void visitPared(Pared pared){
        bomba.setEstado(new EstadoBombaMuriendo(bomba));
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){}

    @Override
    public void visitEscalera(Escalera escalera){}

    @Override
    public void visitProyectil(Proyectil proyectil){}
}

package States.EstadoBolaDeNieve;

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
import Entidades.Proyectiles.Proyectil;
import States.EstadoEntidad;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoBolaDeNieve implements EstadoEntidad, EstadoMovibleColisionante{
    protected BolaDeNieve bolaDeNieve;
    
    public EstadoBolaDeNieve(BolaDeNieve bolaDeNieve){
        this.bolaDeNieve = bolaDeNieve;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}
    @Override
    public void visitBro(Bro bro){}

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        if(!bolaDeNieve.getEstadoInterrumpido()) enemigo.visitBolaDeNieve(bolaDeNieve);
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){
        if(!bolaDeNieve.getEstadoInterrumpido()) enemigo.visitBolaDeNieve(bolaDeNieve);
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
    }
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
        plataformaQuebradiza.eliminarse();
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
        paredDestructible.restarVida();
    }

    @Override
    public void visitPared(Pared pared){
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){
        bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
    }

    @Override
    public void visitEscalera(Escalera escalera){}

    @Override
    public void visitProyectil(Proyectil proyectil){}
}

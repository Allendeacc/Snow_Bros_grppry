package States.EstadoProyectil.EstadoBolaDeFuego;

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
import Entidades.Proyectiles.BolaDeFuego;
import Entidades.Proyectiles.Proyectil;
import States.EstadoEntidad;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoBolaDeFuego implements EstadoEntidad, EstadoMovibleColisionante{

    protected BolaDeFuego bolaDeFuego;

    public EstadoBolaDeFuego(BolaDeFuego bolaDeFuego){
        this.bolaDeFuego = bolaDeFuego;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();

    @Override
    public void visitBro(Bro bro) {
        bro.restarVida();
        bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {}

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
        plataformaQuebradiza.eliminarse();
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
    }

    @Override
    public void visitPared(Pared pared){
        bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){
        bolaDeFuego.setEstado(new EstadoBolaDeFuegoMuriendo(bolaDeFuego));
    }

    @Override
    public void visitEscalera(Escalera escalera){}

    @Override
    public void visitProyectil(Proyectil proyectil){}
}

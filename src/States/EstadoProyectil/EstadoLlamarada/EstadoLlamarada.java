package States.EstadoProyectil.EstadoLlamarada;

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
import Entidades.Proyectiles.Llamarada;
import Entidades.Proyectiles.Proyectil;
import States.EstadoEntidad;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoLlamarada implements EstadoEntidad, EstadoMovibleColisionante{

    protected Llamarada llamarada;

    public EstadoLlamarada(Llamarada llamarada){
        this.llamarada = llamarada;
    }

    public abstract void accionar();

    public abstract void onEnter();

    public abstract void onExit();

    @Override
    public void visitBro(Bro bro) {
        bro.restarVida();
        llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {}

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
        plataformaQuebradiza.eliminarse();
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
    }

    @Override
    public void visitPared(Pared pared){
        llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){
        llamarada.setEstado(new EstadoLlamaradaMuriendo(llamarada));
    }

    @Override
    public void visitEscalera(Escalera escalera){}

    @Override
    public void visitProyectil(Proyectil proyectil){}
}

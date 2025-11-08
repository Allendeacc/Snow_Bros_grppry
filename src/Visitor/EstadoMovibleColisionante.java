package Visitor;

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

public interface EstadoMovibleColisionante {
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve);
    public void visitBro(Bro bro);

    public void visitEnemigoCongelable(EnemigoCongelable enemigo);
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo);
    
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica);
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil);
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza);
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo);

    public void visitParedDestructible(ParedDestructible paredDestructible);
    public void visitPared(Pared pared);

    public void visitPowerUp(PowerUp powerUp);

    public void visitTrampa(Trampa trampa);
    public void visitEscalera(Escalera escalera);

    public void visitProyectil(Proyectil proyectil);
}

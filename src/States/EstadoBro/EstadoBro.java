package States.EstadoBro;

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
import Grafica.ConstantesTeclado;
import States.EstadoEntidad;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoBro implements EstadoEntidad, EstadoMovibleColisionante {
    protected Bro bro;
    
    public EstadoBro(Bro bro){
        this.bro = bro;
    }

    public abstract void accionar();

    // llamado cuando se entra a este estado (opcional) 
    public abstract void onEnter();

    // llamado cuando se sale de este estado (opcional) 
    public abstract void onExit();

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}
    @Override
    public void visitBro(Bro bro){}

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        enemigo.visitBro(bro);
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){
        enemigo.visitBro(bro);
    }
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (bro.getVelocidad().getSecond() < 0 && bro.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]/2) {
            bro.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);
            bro.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        int yPlataforma = plataformaMovil.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (bro.getVelocidad().getSecond() < 0 && bro.getPosition().getSecond() > yPlataforma+plataformaMovil.getHitBox()[1]/2) {
            bro.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + bro.getHitBox()[1]/2);
            bro.getPosition().setSecond(bro.getPosition().getSecond() + plataformaMovil.getVelocidad().getSecond());
            bro.getVelocidad().setSecond(0);
            bro.setTocandoPiso(true);
        }
        bro.getPosition().setFirst(bro.getPosition().getFirst() + plataformaMovil.getVelocidad().getFirst());
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (bro.getVelocidad().getSecond() < 0 && bro.getPosition().getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]/2) {
            bro.getPosition().setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);
            bro.setTocandoPiso(true);
            plataformaQuebradiza.eliminarse();
        }
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (bro.getVelocidad().getSecond() < 0 && bro.getPosition().getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]/2) {
            bro.getPosition().setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);
            bro.setTocandoPiso(true);

            if(bro.getVelocidad().getFirst() >= 2){
                bro.getVelocidad().setFirst(1);
            }
        }
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        int xPared = paredDestructible.getPosition().getFirst();
        int yPared = paredDestructible.getPosition().getSecond();
    
        if (xPared-paredDestructible.getHitBox()[0]/2>bro.getPosition().getFirst()+bro.getHitBox()[0]/3) {
            bro.getPosition().setFirst(xPared - paredDestructible.getHitBox()[0]/2 - bro.getHitBox()[0]/2 - bro.getVelocidad().getFirst());
            bro.setDireccion('l');

        } else if (xPared+paredDestructible.getHitBox()[0]/2<bro.getPosition().getFirst()-bro.getHitBox()[0]/3) {
            bro.getPosition().setFirst(xPared + paredDestructible.getHitBox()[0]/2 + bro.getHitBox()[0]/2 + bro.getVelocidad().getFirst());
            bro.setDireccion('r');

        } else if (yPared-paredDestructible.getHitBox()[1]/2>bro.getPosition().getSecond()+bro.getHitBox()[1]/3){
            bro.getPosition().setSecond(yPared - paredDestructible.getHitBox()[1]/2 - bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);

        } else if (yPared+paredDestructible.getHitBox()[1]/2<bro.getPosition().getSecond()-bro.getHitBox()[1]/3){
            bro.getPosition().setSecond(yPared + paredDestructible.getHitBox()[1]/2 + bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);
            bro.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPared(Pared pared){
        int xPared = pared.getPosition().getFirst();
        int yPared = pared.getPosition().getSecond();
    
        if (xPared-pared.getHitBox()[0]/2>bro.getPosition().getFirst()+bro.getHitBox()[0]/3) {
            bro.getPosition().setFirst(xPared - pared.getHitBox()[0]/2 - bro.getHitBox()[0]/2 - bro.getVelocidad().getFirst());
            bro.setDireccion('l');

        } else if (xPared+pared.getHitBox()[0]/2<bro.getPosition().getFirst()-bro.getHitBox()[0]/3) {
            bro.getPosition().setFirst(xPared + pared.getHitBox()[0]/2 + bro.getHitBox()[0]/2 + bro.getVelocidad().getFirst());
            bro.setDireccion('r');

        } else if (yPared-pared.getHitBox()[1]/2>bro.getPosition().getSecond()+bro.getHitBox()[1]/3){
            bro.getPosition().setSecond(yPared - pared.getHitBox()[1]/2 - bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);

        } else if (yPared+pared.getHitBox()[1]/2<bro.getPosition().getSecond()-bro.getHitBox()[1]/3){
            bro.getPosition().setSecond(yPared + pared.getHitBox()[1]/2 + bro.getHitBox()[1]/2);
            bro.getVelocidad().setSecond(0);
            bro.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){
        powerUp.aplicarEfecto();
    }

    @Override
    public void visitTrampa(Trampa trampa){
        bro.restarVida();
    }

    @Override
    public void visitEscalera(Escalera escalera){
        if(bro.getTeclasPresionadas().contains(ConstantesTeclado.ARRIBA) || bro.getTeclasPresionadas().contains(ConstantesTeclado.ABAJO)){
            bro.setEstado(new EstadoBroEscalando(bro));
            bro.setTocandoEscalera(true);
        }
    }

    @Override
    public void visitProyectil(Proyectil proyectil){
        proyectil.visitBro(bro);
    }
}

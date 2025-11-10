package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Enemigos.Kamakichi;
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
import Juego.ConstantesJuego;
import States.EstadoEntidad;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoKamakichi implements EstadoEntidad, EstadoMovibleColisionante{

    protected int contadorAcciones;
    protected Kamakichi kamakichi;

    public EstadoKamakichi(Kamakichi kamakichi){
        this.kamakichi = kamakichi;
        contadorAcciones = 0;
    }

    public abstract void accionar();
    
    public abstract void actualizarEstado();

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        if(!bolaDeNieve.getEstadoInterrumpido()){
            kamakichi.setNivelDeCongelamiento(kamakichi.getNivelDeCongelamiento()+bolaDeNieve.getDanio());
            if (kamakichi.getNivelDeCongelamiento()>30) kamakichi.setEstadoInterrumpido(true);
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
        }
    }

    @Override
    public void visitBro(Bro bro){
        if(kamakichi.getPuedeGolpear()){
            bro.restarVida();
        }
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        if (enemigo.getNivelDeCongelamiento()==ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            if(kamakichi.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                kamakichi.setNivelDeCongelamiento(kamakichi.getNivelDeCongelamiento() + 5);
            }
            else{
                kamakichi.setEstado(new EstadoKamakichiMuriendo(kamakichi));
            }
        }
    }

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

package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Juego.ConstantesJuego;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;
import States.EstadoEnemigos.EstadoEnemigo;

public abstract class EstadoKamakichi extends EstadoEnemigo{

    protected int contadorAcciones;
    protected Kamakichi kamakichi;

    public EstadoKamakichi(Kamakichi kamakichi){
        this.kamakichi = kamakichi;
        contadorAcciones = 0;
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        if(!bolaDeNieve.isEstadoInterrumpido()){
            kamakichi.setNivelDeCongelamiento(kamakichi.getNivelDeCongelamiento()+bolaDeNieve.getDanio());
            if (kamakichi.getNivelDeCongelamiento()>30) {
                kamakichi.setEstadoInterrumpido(true);
            }
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
        }
    }

    @Override
    public void visitBro(Bro bro){
        if(kamakichi.isPuedeGolpear()){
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

    public void dormirse(){
        kamakichi.setEstado(new EstadoKamakichiQuieto(kamakichi));
    }
}

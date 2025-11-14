package States.EstadoEnemigos.EstadoMoghera;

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

public abstract class EstadoMoghera extends EstadoEnemigo{

    protected int contadorAcciones;
    protected Moghera moghera;

    public EstadoMoghera(Moghera moghera){
        this.moghera = moghera;
        contadorAcciones = 0;
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        if(!bolaDeNieve.isEstadoInterrumpido()){
            moghera.setNivelDeCongelamiento(moghera.getNivelDeCongelamiento()+bolaDeNieve.getDanio());
            if (moghera.getNivelDeCongelamiento()>30){
                moghera.setEstadoInterrumpido(true);
            }
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
        }
    }

    @Override
    public void visitBro(Bro bro){
        if(moghera.getPuedeGolpear() && moghera.getNivelDeCongelamiento() < 30){
            bro.restarVida();
        }
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        if (enemigo.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            if(moghera.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                moghera.setNivelDeCongelamiento(moghera.getNivelDeCongelamiento() + 5);
            }
            else{
                moghera.setEstado(new EstadoMogheraMuriendo(moghera));
            }
        }
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        boolean vieneCayendoYCruzaConPlataforma = !moghera.isBajando() && moghera.getVelocidad().getSecond() < 0 && moghera.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3;
        
        if (vieneCayendoYCruzaConPlataforma) {
            moghera.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + moghera.getHitBox()[1]/2);
            moghera.getVelocidad().setSecond(0);
            moghera.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        plataformaMovil.visitEnemigoCongelable(moghera);
        moghera.setTocandoPiso(true);
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        boolean vieneCayendoYCruzaConPlataforma = !moghera.isBajando() && moghera.getVelocidad().getSecond() < 0 && moghera.getPosition().getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]*2/3;
        
        if (vieneCayendoYCruzaConPlataforma) {
            moghera.getPosition().setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + moghera.getHitBox()[1]/2);
            moghera.getVelocidad().setSecond(0);
            moghera.setTocandoPiso(true);
        }
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        boolean vieneCayendoYCruzaConPlataforma = !moghera.isBajando() && moghera.getVelocidad().getSecond() < 0 && moghera.getPosition().getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]*2/3;
        
        if (vieneCayendoYCruzaConPlataforma) {
            moghera.getPosition().setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + moghera.getHitBox()[1]/2);
            moghera.getVelocidad().setSecond(0);
            moghera.setTocandoPiso(true);
        }
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        if (paredDestructible.getPosition().getFirst()>moghera.getPosition().getFirst()){
            moghera.getPosition().setFirst(moghera.getPosition().getFirst()-1);
            moghera.setDireccion('l');
        }
        else {
            moghera.getPosition().setFirst(moghera.getPosition().getFirst()+1);
            moghera.setDireccion('r');
        }
    }

    @Override
    public void visitPared(Pared pared){
        if (pared.getPosition().getFirst()>moghera.getPosition().getFirst()){
            moghera.getPosition().setFirst(moghera.getPosition().getFirst()-1);
            moghera.setDireccion('l');
        }
        else { 
            moghera.getPosition().setFirst(moghera.getPosition().getFirst()+1);
            moghera.setDireccion('r');
        }
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){}

    @Override
    public void visitEscalera(Escalera escalera){}

    @Override
    public void visitProyectil(Proyectil proyectil){}

    public void dormirse(){
        moghera.setEstado(new EstadoMogheraQuieto(moghera));
    }
}

package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Enemigos.RanaDeFuego;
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
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import States.EstadoEntidad;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;
import States.EstadoBro.EstadoBroEmpujando;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoRanaDeFuego implements EstadoEntidad, EstadoMovibleColisionante{
    protected RanaDeFuego ranaDeFuego;
    protected int contadorAcciones;

    public EstadoRanaDeFuego(RanaDeFuego ranaDeFuego){
        this.ranaDeFuego = ranaDeFuego;
        contadorAcciones = 0;
    }

    public abstract void accionar();
    public abstract void actualizarEstado();

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        if (ranaDeFuego.getPuedeGolpear() && ranaDeFuego.getNivelDeCongelamiento()!=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && !bolaDeNieve.getEstadoInterrumpido()){
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
            if (ranaDeFuego.getNivelDeCongelamiento()<=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX) {      
                if(ranaDeFuego.getNivelDeCongelamiento()==0){
                    ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
                    ranaDeFuego.setEstadoInterrumpido(true);
                }
                int nuevoNivel = ranaDeFuego.getNivelDeCongelamiento() + bolaDeNieve.getDanio();
                ranaDeFuego.setNivelDeCongelamiento(
                    nuevoNivel < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX 
                        ? nuevoNivel 
                        : ConstantesJuego.NIVEL_CONGELAMIENTO_MAX
                );
                if (ranaDeFuego.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                    ranaDeFuego.setEstado(new EstadoRanaDeFuegoCongelado(ranaDeFuego));
                    ranaDeFuego.setEstadoInterrumpido(true);
                }
            }
            ranaDeFuego.getObserver().actualizar();
        }
    }

    @Override
    public void visitBro(Bro bro){
        int yBro = bro.getPosition().getSecond();
        // Si el enemigo visita al bro, es porque esta congelado
        if(ranaDeFuego.getNivelDeCongelamiento()>=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && ranaDeFuego.getPuedeGolpear() && yBro >= ranaDeFuego.getPosition().getSecond() && ranaDeFuego.getVelocidad().getFirst()==0){
            ranaDeFuego.setDireccion(bro.getDireccion());
            if(bro.estaListoParaPatear()){
                ranaDeFuego.setVelocidad(ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X, 0);
            }
            else {
                if(bro.getDireccion() == 'l'){ranaDeFuego.getPosition().setFirst(bro.getPosition().getFirst() - bro.getHitBox()[0]);}
                else{ranaDeFuego.getPosition().setFirst(bro.getPosition().getFirst() + bro.getHitBox()[0]);}
                bro.setEstado(new EstadoBroEmpujando(bro));
                bro.setColisionandoEnemigo(true);
            }
        }
        else if(ranaDeFuego.getNivelDeCongelamiento()<=0 && ranaDeFuego.getPuedeGolpear()){
            bro.restarVida();
        }
        else if(ranaDeFuego.getNivelDeCongelamiento()>0 && ranaDeFuego.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && ranaDeFuego.getPuedeGolpear() && yBro >= ranaDeFuego.getPosition().getSecond() && ranaDeFuego.getVelocidad().getFirst()==0){
            bro.setColisionandoEnemigo(false);
        }
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        if(enemigo.getNivelDeCongelamiento()>= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && enemigo.getVelocidad().getFirst() != 0){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
        }
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (ranaDeFuego.getVelocidad().getSecond() < 0 && ranaDeFuego.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            ranaDeFuego.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + ranaDeFuego.getHitBox()[1]/2);
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);
        }
        else if (ranaDeFuego.getVelocidad().getSecond() < 0 && ranaDeFuego.getPosition().getSecond() <= yPlataforma+plataformaEstatica.getHitBox()[1]*2/3 && ranaDeFuego.getPosition().getSecond() >yPlataforma+plataformaEstatica.getHitBox()[1]*1/6){
            switch (ranaDeFuego.getDireccion()) {
                case 'l' -> {ranaDeFuego.setDireccion('r');}
                case 'r' -> {ranaDeFuego.setDireccion('l');}
            }
        }
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        int xPlataform = plataformaMovil.getPosition().getFirst();
        int yPlataforma = plataformaMovil.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (ranaDeFuego.getVelocidad().getSecond() < 0 && ranaDeFuego.getPosition().getSecond() > yPlataforma || ((ranaDeFuego.getPosition().getFirst() > xPlataform - plataformaMovil.getHitBox()[0]/2) 
            && (ranaDeFuego.getPosition().getFirst() < xPlataform + plataformaMovil.getHitBox()[0]/2) && (ranaDeFuego.getPosition().getSecond()+ranaDeFuego.getHitBox()[1]/2> yPlataforma+plataformaMovil.getHitBox()[1]*3/4))){

            ranaDeFuego.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + ranaDeFuego.getHitBox()[1]/2);
            ranaDeFuego.getPosition().setSecond(ranaDeFuego.getPosition().getSecond() + plataformaMovil.getVelocidad().getSecond());
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);
        }
        ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() + plataformaMovil.getVelocidad().getFirst());

        if (ranaDeFuego.getVelocidad().getSecond() < 0 && ranaDeFuego.getPosition().getSecond() <= yPlataforma+plataformaMovil.getHitBox()[1]*2/3 && ranaDeFuego.getPosition().getSecond() >yPlataforma+plataformaMovil.getHitBox()[1]*1/6){
            switch (ranaDeFuego.getDireccion()) {
                case 'l' -> {ranaDeFuego.setDireccion('r');}
                case 'r' -> {ranaDeFuego.setDireccion('l');}
            }
        }
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (ranaDeFuego.getVelocidad().getSecond() < 0 && ranaDeFuego.getPosition().getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]*2/3) {
            ranaDeFuego.getPosition().setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + ranaDeFuego.getHitBox()[1]/2);
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);
        }
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (ranaDeFuego.getVelocidad().getSecond() < 0 && ranaDeFuego.getPosition().getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]*2/3) {
            ranaDeFuego.getPosition().setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + ranaDeFuego.getHitBox()[1]/2);
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);

            if(ranaDeFuego.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                ranaDeFuego.getVelocidad().setFirst( 1);
            }
        }
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        // Posiciones centrales
        int xranaDeFuego = ranaDeFuego.getPosition().getFirst();
        int yranaDeFuego = ranaDeFuego.getPosition().getSecond();
        int xPared = paredDestructible.getPosition().getFirst();
        int yPared = paredDestructible.getPosition().getSecond();
        
        // Dimensiones (mitades para cálculos desde el centro)
        int anchoranaDeFuegoMitad = ranaDeFuego.getHitBox()[0] / 2;
        int altoranaDeFuegoMitad = ranaDeFuego.getHitBox()[1] / 2;
        int anchoParedMitad = paredDestructible.getHitBox()[0] / 2;
        int altoParedMitad = paredDestructible.getHitBox()[1] / 2;

        if (xranaDeFuego <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            if (yranaDeFuego <= yPared + altoParedMitad){
                ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad - ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('l');
            }
        } else if (xPared + anchoParedMitad <= xranaDeFuego){ //Esta a derecha de la pared
            if (yranaDeFuego <= yPared + altoParedMitad){
                ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad + ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('r');
            }
        } else if (yranaDeFuego + altoranaDeFuegoMitad <= yPared){ //Esta por debajo de la pared
            ranaDeFuego.getPosition().setSecond(yPared-altoParedMitad-altoranaDeFuegoMitad);
            ranaDeFuego.getVelocidad().setSecond(0);
        } else if (yranaDeFuego - altoranaDeFuegoMitad >= yPared ){ //Esta por arriba
            ranaDeFuego.getPosition().setSecond(yPared+altoParedMitad+altoranaDeFuegoMitad);
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPared(Pared pared){
        // Posiciones centrales
        int xranaDeFuego = ranaDeFuego.getPosition().getFirst();
        int yranaDeFuego = ranaDeFuego.getPosition().getSecond();
        int xPared = pared.getPosition().getFirst();
        int yPared = pared.getPosition().getSecond();
        
        // Dimensiones (mitades para cálculos desde el centro)
        int anchoranaDeFuegoMitad = ranaDeFuego.getHitBox()[0] / 2;
        int altoranaDeFuegoMitad = ranaDeFuego.getHitBox()[1] / 2;
        int anchoParedMitad = pared.getHitBox()[0] / 2;
        int altoParedMitad = pared.getHitBox()[1] / 2;

        if (xranaDeFuego <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            if (yranaDeFuego <= yPared + altoParedMitad){
                ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad - ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('l');
            }
        } else if (xPared + anchoParedMitad <= xranaDeFuego){ //Esta a derecha de la pared
            if (yranaDeFuego <= yPared + altoParedMitad){
                ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad + ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('r');
            }
        } else if (yranaDeFuego + altoranaDeFuegoMitad <= yPared){ //Esta por debajo de la pared
            ranaDeFuego.getPosition().setSecond(yPared-altoParedMitad-altoranaDeFuegoMitad);
            ranaDeFuego.getVelocidad().setSecond(0);
        } else if (yranaDeFuego - altoranaDeFuegoMitad >= yPared ){ //Esta por arriba
            ranaDeFuego.getPosition().setSecond(yPared+altoParedMitad+altoranaDeFuegoMitad);
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);
        }

        if(ranaDeFuego.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && (ranaDeFuego.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3)){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
        }
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){
        if(ranaDeFuego.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && ranaDeFuego.getPosition().getSecond() >= trampa.getPosition().getSecond() + trampa.getHitBox()[1]/2){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
        }
        else if(ranaDeFuego.getPosition().getSecond() < trampa.getPosition().getSecond() + trampa.getHitBox()[1]/2){
            if(ranaDeFuego.getDireccion() == 'r'){
                ranaDeFuego.setDireccion('l');
            }
            else {
                ranaDeFuego.setDireccion('r');
            }
        }
        else if(ranaDeFuego.getNivelDeCongelamiento() >= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
        }
    }

    @Override
    public void visitEscalera(Escalera escalera){
        if((ranaDeFuego.getTocandoPiso() || ranaDeFuego.getTocandoEscalera()) && ranaDeFuego.getNivelDeCongelamiento() == 0){
            int numeroAleatorio = (int) (Math.random() * 2) + 1;
            if(numeroAleatorio == 1){
                ranaDeFuego.setTocandoEscalera(true);
                ranaDeFuego.setEstado(new EstadoRanaDeFuegoEscalando(ranaDeFuego));
            }
        }
    }

    @Override
    public void visitProyectil(Proyectil proyectil){}
}

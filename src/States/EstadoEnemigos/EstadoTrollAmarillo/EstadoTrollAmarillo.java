package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Enemigos.EnemigoNoCongelable;
import Entidades.Enemigos.TrollAmarillo;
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

public abstract class EstadoTrollAmarillo implements EstadoEntidad, EstadoMovibleColisionante{
    protected int contadorAcciones;
    protected TrollAmarillo trollAmarillo;

    public EstadoTrollAmarillo(TrollAmarillo trollAmarillo){
        this.trollAmarillo = trollAmarillo;
        contadorAcciones = 0;
    }

    public abstract void accionar();

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        if (trollAmarillo.getPuedeGolpear() && trollAmarillo.getNivelDeCongelamiento()!=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && !bolaDeNieve.getEstadoInterrumpido()){
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
            if (trollAmarillo.getNivelDeCongelamiento()<=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX) {      
                if(trollAmarillo.getNivelDeCongelamiento()==0){
                    trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
                    trollAmarillo.setEstadoInterrumpido(true);
                }
                int nuevoNivel = trollAmarillo.getNivelDeCongelamiento() + bolaDeNieve.getDanio();
                trollAmarillo.setNivelDeCongelamiento(
                    nuevoNivel < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX 
                        ? nuevoNivel 
                        : ConstantesJuego.NIVEL_CONGELAMIENTO_MAX
                );
                if (trollAmarillo.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                    trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
                    trollAmarillo.setEstadoInterrumpido(true);
                }
            }
            trollAmarillo.getObserver().actualizar();
        }
    }

    @Override
    public void visitBro(Bro bro){
        int yBro = bro.getPosition().getSecond();
        // Si el enemigo visita al bro, es porque esta congelado
        if(trollAmarillo.getNivelDeCongelamiento()>=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && trollAmarillo.getPuedeGolpear() && yBro >= trollAmarillo.getPosition().getSecond() && trollAmarillo.getVelocidad().getFirst()==0){
            trollAmarillo.setDireccion(bro.getDireccion());
            if(bro.estaListoParaPatear()){
                trollAmarillo.setVelocidad(ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X, 0);
            }
            else {
                if(bro.getDireccion() == 'l'){trollAmarillo.getPosition().setFirst(bro.getPosition().getFirst() - bro.getHitBox()[0]);}
                else{trollAmarillo.getPosition().setFirst(bro.getPosition().getFirst() + bro.getHitBox()[0]);}
                bro.setEstado(new EstadoBroEmpujando(bro));
                bro.setColisionandoEnemigo(true);
            }
        }
        else if(trollAmarillo.getNivelDeCongelamiento()<=0 && trollAmarillo.getPuedeGolpear()){
            bro.restarVida();
        }
        else if(trollAmarillo.getNivelDeCongelamiento()>0 && trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && trollAmarillo.getPuedeGolpear() && yBro >= trollAmarillo.getPosition().getSecond() && trollAmarillo.getVelocidad().getFirst()==0){
            bro.setColisionandoEnemigo(false);
        }
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        if(enemigo.getNivelDeCongelamiento()>= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && enemigo.getVelocidad().getFirst() != 0){
            trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
        }
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (!trollAmarillo.getBajando() && trollAmarillo.getVelocidad().getSecond() < 0 && trollAmarillo.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            trollAmarillo.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + trollAmarillo.getHitBox()[1]/2);
            trollAmarillo.getVelocidad().setSecond(0);
            trollAmarillo.setTocandoPiso(true);
        }
        else if (trollAmarillo.getVelocidad().getSecond() < 0 && trollAmarillo.getPosition().getSecond() <= yPlataforma+plataformaEstatica.getHitBox()[1]*2/3 && trollAmarillo.getPosition().getSecond() >yPlataforma+plataformaEstatica.getHitBox()[1]*1/6){
            switch (trollAmarillo.getDireccion()) {
                case 'l' -> {trollAmarillo.setDireccion('r');}
                case 'r' -> {trollAmarillo.setDireccion('l');}
            }
        }
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        int xPlataform = plataformaMovil.getPosition().getFirst();
        int yPlataforma = plataformaMovil.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (!trollAmarillo.getBajando() && (trollAmarillo.getVelocidad().getSecond() < 0 && trollAmarillo.getPosition().getSecond() > yPlataforma || ((trollAmarillo.getPosition().getFirst() > xPlataform - plataformaMovil.getHitBox()[0]/2) 
            && (trollAmarillo.getPosition().getFirst() < xPlataform + plataformaMovil.getHitBox()[0]/2) && (trollAmarillo.getPosition().getSecond()+trollAmarillo.getHitBox()[1]/2> yPlataforma+plataformaMovil.getHitBox()[1]*3/4)))){

            trollAmarillo.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + trollAmarillo.getHitBox()[1]/2);
            trollAmarillo.getPosition().setSecond(trollAmarillo.getPosition().getSecond() + plataformaMovil.getVelocidad().getSecond());
            trollAmarillo.getVelocidad().setSecond(0);
            trollAmarillo.setTocandoPiso(true);
        }
        trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() + plataformaMovil.getVelocidad().getFirst());
        
        // TODO: que carajos hace esto? osea porque
        if (trollAmarillo.getVelocidad().getSecond() < 0 && trollAmarillo.getPosition().getSecond() <= yPlataforma+plataformaMovil.getHitBox()[1]*2/3 && trollAmarillo.getPosition().getSecond() >yPlataforma+plataformaMovil.getHitBox()[1]*1/6){
            switch (trollAmarillo.getDireccion()) {
                case 'l' -> {trollAmarillo.setDireccion('r');}
                case 'r' -> {trollAmarillo.setDireccion('l');}
            }
        }
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (!trollAmarillo.getBajando() && trollAmarillo.getVelocidad().getSecond() < 0 && trollAmarillo.getPosition().getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]*2/3) {
            trollAmarillo.getPosition().setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + trollAmarillo.getHitBox()[1]/2);
            trollAmarillo.getVelocidad().setSecond(0);
            trollAmarillo.setTocandoPiso(true);
        }
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (!trollAmarillo.getBajando() && trollAmarillo.getVelocidad().getSecond() < 0 && trollAmarillo.getPosition().getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]*2/3) {
            trollAmarillo.getPosition().setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + trollAmarillo.getHitBox()[1]/2);
            trollAmarillo.getVelocidad().setSecond(0);
            trollAmarillo.setTocandoPiso(true);

            if(trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                trollAmarillo.getVelocidad().setFirst( 1);
            }
        }
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
            // Posiciones centrales
        int xtrollAmarillo = trollAmarillo.getPosition().getFirst();
        int ytrollAmarillo = trollAmarillo.getPosition().getSecond();
        int xPared = paredDestructible.getPosition().getFirst();
        int yPared = paredDestructible.getPosition().getSecond();
        
        // Dimensiones (mitades para cálculos desde el centro)
        int anchotrollAmarilloMitad = trollAmarillo.getHitBox()[0] / 2;
        int altotrollAmarilloMitad = trollAmarillo.getHitBox()[1] / 2;
        int anchoParedMitad = paredDestructible.getHitBox()[0] / 2;
        int altoParedMitad = paredDestructible.getHitBox()[1] / 2;

        if (xtrollAmarillo <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            if (ytrollAmarillo <= yPared + altoParedMitad){
                trollAmarillo.getPosition().setFirst(xPared - anchoParedMitad - anchotrollAmarilloMitad - trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('l');
            }
        } else if (xPared + anchoParedMitad <= xtrollAmarillo){ //Esta a derecha de la pared
            if (ytrollAmarillo <= yPared + altoParedMitad){
                trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad + trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('r');
            }
        } else if (ytrollAmarillo + altotrollAmarilloMitad <= yPared){ //Esta por debajo de la pared
            trollAmarillo.getPosition().setSecond(yPared-altoParedMitad-altotrollAmarilloMitad);
            trollAmarillo.getVelocidad().setSecond(0);
        } else if (ytrollAmarillo - altotrollAmarilloMitad >= yPared ){ //Esta por arriba
            trollAmarillo.getPosition().setSecond(yPared+altoParedMitad+altotrollAmarilloMitad);
            trollAmarillo.getVelocidad().setSecond(0);
            trollAmarillo.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPared(Pared pared){
        // Posiciones centrales
        int xtrollAmarillo = trollAmarillo.getPosition().getFirst();
        int ytrollAmarillo = trollAmarillo.getPosition().getSecond();
        int xPared = pared.getPosition().getFirst();
        int yPared = pared.getPosition().getSecond();
        
        // Dimensiones (mitades para cálculos desde el centro)
        int anchotrollAmarilloMitad = trollAmarillo.getHitBox()[0] / 2;
        int altotrollAmarilloMitad = trollAmarillo.getHitBox()[1] / 2;
        int anchoParedMitad = pared.getHitBox()[0] / 2;
        int altoParedMitad = pared.getHitBox()[1] / 2;

        if (xtrollAmarillo <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            if (ytrollAmarillo <= yPared + altoParedMitad){
                trollAmarillo.getPosition().setFirst(xPared - anchoParedMitad - anchotrollAmarilloMitad - trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('l');
            }
        } else if (xPared + anchoParedMitad <= xtrollAmarillo){ //Esta a derecha de la pared
            if (ytrollAmarillo <= yPared + altoParedMitad){
                trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad + trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('r');
            }
        } else if (ytrollAmarillo + altotrollAmarilloMitad <= yPared){ //Esta por debajo de la pared
            trollAmarillo.getPosition().setSecond(yPared-altoParedMitad-altotrollAmarilloMitad);
            trollAmarillo.getVelocidad().setSecond(0);
        } else if (ytrollAmarillo - altotrollAmarilloMitad >= yPared ){ //Esta por arriba
            trollAmarillo.getPosition().setSecond(yPared+altoParedMitad+altotrollAmarilloMitad);
            trollAmarillo.getVelocidad().setSecond(0);
            trollAmarillo.setTocandoPiso(true);
        }
        if(trollAmarillo.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && (trollAmarillo.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3)){
            trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
        }
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){
        if(trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && trollAmarillo.getPosition().getSecond() >= trampa.getPosition().getSecond() + trampa.getHitBox()[1]/2){
            trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
        }
        else if(trollAmarillo.getPosition().getSecond() < trampa.getPosition().getSecond() + trampa.getHitBox()[1]/2){
            if(trollAmarillo.getDireccion() == 'r'){
                trollAmarillo.setDireccion('l');
            }
            else {
                trollAmarillo.setDireccion('r');
            }
        }
        else if(trollAmarillo.getNivelDeCongelamiento() >= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
        }
    }

    @Override
    public void visitEscalera(Escalera escalera){}

    @Override
    public void visitProyectil(Proyectil proyectil){}
}

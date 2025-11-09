package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.DemonioRojo;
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
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import States.EstadoEntidad;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;
import States.EstadoBro.EstadoBroEmpujando;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoDemonio implements EstadoEntidad, EstadoMovibleColisionante{
    protected DemonioRojo demonio;
    protected int contadorAcciones;

    public EstadoDemonio(DemonioRojo demonio){
        contadorAcciones = 0;
        this.demonio = demonio;
    }

    public abstract void accionar();
    public abstract void actualizarEstado();

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        if (demonio.getPuedeGolpear() && demonio.getNivelDeCongelamiento()!=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && !bolaDeNieve.getEstadoInterrumpido()){
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
            if (demonio.getNivelDeCongelamiento()<=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX) {      
                if(demonio.getNivelDeCongelamiento()==0){
                    demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
                    demonio.setEstadoInterrumpido(true);
                }
                int nuevoNivel = demonio.getNivelDeCongelamiento() + bolaDeNieve.getDanio();
                demonio.setNivelDeCongelamiento(
                    nuevoNivel < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX 
                        ? nuevoNivel 
                        : ConstantesJuego.NIVEL_CONGELAMIENTO_MAX
                );
                if (demonio.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                    demonio.setEstado(new EstadoDemonioCongelado(demonio));
                    demonio.setEstadoInterrumpido(true);
                }
            }
            demonio.getObserver().actualizar();
        }
    }

    @Override
    public void visitBro(Bro bro){
        int yBro = bro.getPosition().getSecond();
        // Si el enemigo visita al bro, es porque esta congelado
        if(demonio.getNivelDeCongelamiento()>=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && demonio.getPuedeGolpear() && yBro >= demonio.getPosition().getSecond() && demonio.getVelocidad().getFirst()==0){
            demonio.setDireccion(bro.getDireccion());
            if(bro.estaListoParaPatear()){
                demonio.setVelocidad(ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X, 0);
            }
            else {
                if(bro.getDireccion() == 'l'){demonio.getPosition().setFirst(bro.getPosition().getFirst() - bro.getHitBox()[0]);}
                else{demonio.getPosition().setFirst(bro.getPosition().getFirst() + bro.getHitBox()[0]);}
                bro.setEstado(new EstadoBroEmpujando(bro));
                bro.setColisionandoEnemigo(true);
            }
        }
        else if(demonio.getNivelDeCongelamiento()<=0 && demonio.getPuedeGolpear()){
            bro.restarVida();
        }
        else if(demonio.getNivelDeCongelamiento()>0 && demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && demonio.getPuedeGolpear() && yBro >= demonio.getPosition().getSecond() && demonio.getVelocidad().getFirst()==0){
            bro.setColisionandoEnemigo(false);
        }
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        if(enemigo.getNivelDeCongelamiento()>= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && enemigo.getVelocidad().getFirst() != 0){
            demonio.setEstado(new EstadoDemonioMuriendo(demonio));
        }
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (demonio.getVelocidad().getSecond() < 0 && demonio.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            demonio.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + demonio.getHitBox()[1]/2);
            demonio.getVelocidad().setSecond(0);
            demonio.setTocandoPiso(true);
        }
        else if (demonio.getVelocidad().getSecond() < 0 && demonio.getPosition().getSecond() <= yPlataforma+plataformaEstatica.getHitBox()[1]*2/3 && demonio.getPosition().getSecond() >yPlataforma+plataformaEstatica.getHitBox()[1]*1/6){
            switch (demonio.getDireccion()) {
                case 'l' -> {demonio.setDireccion('r');}
                case 'r' -> {demonio.setDireccion('l');}
            }
        }
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        int xPlataform = plataformaMovil.getPosition().getFirst();
        int yPlataforma = plataformaMovil.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (demonio.getVelocidad().getSecond() < 0 && demonio.getPosition().getSecond() > yPlataforma || ((demonio.getPosition().getFirst() > xPlataform - plataformaMovil.getHitBox()[0]/2) 
            && (demonio.getPosition().getFirst() < xPlataform + plataformaMovil.getHitBox()[0]/2) && (demonio.getPosition().getSecond()+demonio.getHitBox()[1]/2> yPlataforma+plataformaMovil.getHitBox()[1]*3/4))){

            demonio.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + demonio.getHitBox()[1]/2);
            demonio.getPosition().setSecond(demonio.getPosition().getSecond() + plataformaMovil.getVelocidad().getSecond());
            demonio.getVelocidad().setSecond(0);
            demonio.setTocandoPiso(true);
        }
        demonio.getPosition().setFirst(demonio.getPosition().getFirst() + plataformaMovil.getVelocidad().getFirst());
        
        if (demonio.getVelocidad().getSecond() < 0 && demonio.getPosition().getSecond() <= yPlataforma+plataformaMovil.getHitBox()[1]*2/3 && demonio.getPosition().getSecond() >yPlataforma+plataformaMovil.getHitBox()[1]*1/6){
            switch (demonio.getDireccion()) {
                case 'l' -> {demonio.setDireccion('r');}
                case 'r' -> {demonio.setDireccion('l');}
            }
        }
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (demonio.getVelocidad().getSecond() < 0 && demonio.getPosition().getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]*2/3) {
            demonio.getPosition().setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + demonio.getHitBox()[1]/2);
            demonio.getVelocidad().setSecond(0);
            demonio.setTocandoPiso(true);
        }
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (demonio.getVelocidad().getSecond() < 0 && demonio.getPosition().getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]*2/3) {
            demonio.getPosition().setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + demonio.getHitBox()[1]/2);
            demonio.getVelocidad().setSecond(0);
            demonio.setTocandoPiso(true);

            if(demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
                demonio.getVelocidad().setFirst( 1);
            }
        }
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        // Posiciones centrales
        int xdemonio = demonio.getPosition().getFirst();
        int ydemonio = demonio.getPosition().getSecond();
        int xPared = paredDestructible.getPosition().getFirst();
        int yPared = paredDestructible.getPosition().getSecond();
        
        // Dimensiones (mitades para cálculos desde el centro)
        int anchodemonioMitad = demonio.getHitBox()[0] / 2;
        int altodemonioMitad = demonio.getHitBox()[1] / 2;
        int anchoParedMitad = paredDestructible.getHitBox()[0] / 2;
        int altoParedMitad = paredDestructible.getHitBox()[1] / 2;

        if (xdemonio <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            if (ydemonio <= yPared + altoParedMitad){
                demonio.getPosition().setFirst(xPared - anchoParedMitad - anchodemonioMitad - demonio.getVelocidad().getFirst());
                demonio.setDireccion('l');
            }
        } else if (xPared + anchoParedMitad <= xdemonio){ //Esta a derecha de la pared
            if (ydemonio <= yPared + altoParedMitad){
                demonio.getPosition().setFirst(xPared + anchoParedMitad + anchodemonioMitad + demonio.getVelocidad().getFirst());
                demonio.setDireccion('r');
            }
        } else if (ydemonio + altodemonioMitad <= yPared){ //Esta por debajo de la pared
            demonio.getPosition().setSecond(yPared-altoParedMitad-altodemonioMitad);
            demonio.getVelocidad().setSecond(0);
        } else if (ydemonio - altodemonioMitad >= yPared ){ //Esta por arriba
            demonio.getPosition().setSecond(yPared+altoParedMitad+altodemonioMitad);
            demonio.getVelocidad().setSecond(0);
            demonio.setTocandoPiso(true);
        }
    }

    @Override
    public void visitPared(Pared pared){
        // Posiciones centrales
        int xdemonio = demonio.getPosition().getFirst();
        int ydemonio = demonio.getPosition().getSecond();
        int xPared = pared.getPosition().getFirst();
        int yPared = pared.getPosition().getSecond();
        
        // Dimensiones (mitades para cálculos desde el centro)
        int anchodemonioMitad = demonio.getHitBox()[0] / 2;
        int altodemonioMitad = demonio.getHitBox()[1] / 2;
        int anchoParedMitad = pared.getHitBox()[0] / 2;
        int altoParedMitad = pared.getHitBox()[1] / 2;

        if (xdemonio <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            if (ydemonio <= yPared + altoParedMitad){
                demonio.getPosition().setFirst(xPared - anchoParedMitad - anchodemonioMitad - demonio.getVelocidad().getFirst());
                demonio.setDireccion('l');
            }
        } else if (xPared + anchoParedMitad <= xdemonio){ //Esta a derecha de la pared
            if (ydemonio <= yPared + altoParedMitad){
                demonio.getPosition().setFirst(xPared + anchoParedMitad + anchodemonioMitad + demonio.getVelocidad().getFirst());
                demonio.setDireccion('r');
            }
        } else if (ydemonio + altodemonioMitad <= yPared){ //Esta por debajo de la pared
            demonio.getPosition().setSecond(yPared-altoParedMitad-altodemonioMitad);
            demonio.getVelocidad().setSecond(0);
        } else if (ydemonio - altodemonioMitad >= yPared ){ //Esta por arriba
            demonio.getPosition().setSecond(yPared+altoParedMitad+altodemonioMitad);
            demonio.getVelocidad().setSecond(0);
            demonio.setTocandoPiso(true);
        }
        if(demonio.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && (demonio.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3)){
            demonio.setEstado(new EstadoDemonioMuriendo(demonio));
        }
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){}

    @Override
    public void visitTrampa(Trampa trampa){
        if(demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && demonio.getPosition().getSecond() >= trampa.getPosition().getSecond() + trampa.getHitBox()[1]/2){
            demonio.setEstado(new EstadoDemonioMuriendo(demonio));
        }
        else if(demonio.getPosition().getSecond() < trampa.getPosition().getSecond() + trampa.getHitBox()[1]/2){
            if(demonio.getDireccion() == 'r'){
                demonio.setDireccion('l');
            }
            else {
                demonio.setDireccion('r');
            }
        }
        else if(demonio.getNivelDeCongelamiento() >= ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            demonio.setEstado(new EstadoDemonioMuriendo(demonio));
        }
    }

    @Override
    public void visitEscalera(Escalera escalera){
        if((demonio.getTocandoPiso() || demonio.getTocandoEscalera()) && demonio.getNivelDeCongelamiento() == 0){
            int numeroAleatorio = (int) (Math.random() * 2) + 1;
            if(numeroAleatorio == 1){
                demonio.setTocandoEscalera(true);
                demonio.setEstado(new EstadoDemonioEscalando(demonio));
            }
        }
    }

    @Override
    public void visitProyectil(Proyectil proyectil){}
}

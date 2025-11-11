package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Bro.Bro;
import Entidades.Enemigos.RanaDeFuego;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import States.EstadoBro.EstadoBroEmpujando;

public class EstadoRanaDeFuegoCongelado extends EstadoRanaDeFuego{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private Bro broski;

    public EstadoRanaDeFuegoCongelado(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
        contadorRebotes = 0;
        ranaDeFuego.getNivel().agregarPuntaje(150);
        ranaDeFuego.setVelocidad(0, 0);
    }
    
    @Override
    public void accionar() {
        if(contadorRebotes>ConstantesJuego.REBOTES_MAXIMOS_BOLA_ENEMIGO){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
        }

        if (ranaDeFuego.getVelocidad().getFirst()==0) ranaDeFuego.getSkin().setTexturas("congelado3.png");
        else ranaDeFuego.getSkin().setTexturas("rolling_"+(ranaDeFuego.getDireccion()=='r'?"right":"left")+".gif");

        contadorAcciones++;
        if(ranaDeFuego.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            ranaDeFuego.descongelarse();
            ranaDeFuego.resetarVelocidad();
            actualizarEstado();
        }
        else if (ranaDeFuego.getVelocidad().getFirst() == ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(ranaDeFuego.getDireccion()){
                case 'l' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() - ranaDeFuego.getVelocidad().getFirst());}
                case 'r' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() + ranaDeFuego.getVelocidad().getFirst());}
            }
        }
    }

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

        if(ranaDeFuego.getVelocidad().getFirst() >= ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){

            if (xranaDeFuego <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
                ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad - ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('l');
                contadorRebotes++;
            } else if (xPared + anchoParedMitad <= xranaDeFuego){ //Esta a derecha de la pared
                ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad + ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('r');
                contadorRebotes++;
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

            if(ranaDeFuego.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3){
                ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
                ranaDeFuego.getNivel().cargarSonido("enemigochocandomuerte", "src/Assets/audio/audioEfectos/enemigochocandomuerte.wav");
                ranaDeFuego.getNivel().reproducirSonido("enemigochocandomuerte", false);
            } else{
                ranaDeFuego.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
                ranaDeFuego.getNivel().reproducirSonido("enemigochocando", false);
            }
            
        } else if (ranaDeFuego.getVelocidad().getFirst() == 0){

            if ((xranaDeFuego> xPared - anchoParedMitad ||
                xranaDeFuego< xPared + anchoParedMitad) && broski!=null) {
            
                if (xranaDeFuego < xPared) {
                    ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad - broski.getHitBox()[0]);
                    broski.setDireccion('l');

                } else {
                    ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad + broski.getHitBox()[0]);
                    broski.setDireccion('r');
                }
                contadorRebotes++;

                ranaDeFuego.setTocandoPiso(true);
                ranaDeFuego.getObserver().actualizar();

                ranaDeFuego.setEstadoInterrumpido(false);

                ranaDeFuego.setEstado(new EstadoRanaDeFuegoCongelado(ranaDeFuego));
            }
        }
    }
    
    @Override
    public void actualizarEstado() {
        if(ranaDeFuego.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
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

        if(ranaDeFuego.getVelocidad().getFirst() >= ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){

            if (xranaDeFuego <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
                ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad - ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('l');
                contadorRebotes++;
            } else if (xPared + anchoParedMitad <= xranaDeFuego){ //Esta a derecha de la pared
                ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad + ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('r');
                contadorRebotes++;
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
            
            if(ranaDeFuego.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3){
                ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
                ranaDeFuego.getNivel().cargarSonido("enemigochocandomuerte", "src/Assets/audio/audioEfectos/enemigochocandomuerte.wav");
                ranaDeFuego.getNivel().reproducirSonido("enemigochocandomuerte", false);
            } else{
                ranaDeFuego.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
                ranaDeFuego.getNivel().reproducirSonido("enemigochocando", false);
            }

        } else if (ranaDeFuego.getVelocidad().getFirst() == 0){

            if ((xranaDeFuego> xPared - anchoParedMitad ||
                xranaDeFuego< xPared + anchoParedMitad) && broski!=null) {
            
                if (xranaDeFuego < xPared) {
                    ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad - broski.getHitBox()[0]);
                    broski.setDireccion('l');

                } else {
                    ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad + broski.getHitBox()[0]);
                    broski.setDireccion('r');
                }
                contadorRebotes++;

                ranaDeFuego.setTocandoPiso(true);
                ranaDeFuego.getObserver().actualizar();

                ranaDeFuego.setEstadoInterrumpido(false);

                ranaDeFuego.setEstado(new EstadoRanaDeFuegoCongelado(ranaDeFuego));
            }
        }

        paredDestructible.eliminarse();
    }

    public void visitBro(Bro bro){
        broski = bro;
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

    public void visitEscalera(Escalera escalera) {}

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        int xPlataform = plataformaMovil.getPosition().getFirst();
        int yPlataforma = plataformaMovil.getPosition().getSecond();
        int yranaDeFuego = ranaDeFuego.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (ranaDeFuego.getVelocidad().getSecond() < 0 && ranaDeFuego.getPosition().getSecond() > yPlataforma || ((ranaDeFuego.getPosition().getFirst() > xPlataform - plataformaMovil.getHitBox()[0]/2) 
            && (ranaDeFuego.getPosition().getFirst() < xPlataform + plataformaMovil.getHitBox()[0]/2) && (ranaDeFuego.getPosition().getSecond()+ranaDeFuego.getHitBox()[1]/2> yPlataforma+plataformaMovil.getHitBox()[1]*3/4))){

            ranaDeFuego.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + ranaDeFuego.getHitBox()[1]/2);
            ranaDeFuego.getPosition().setSecond(ranaDeFuego.getPosition().getSecond() + plataformaMovil.getVelocidad().getSecond());
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);
        
            ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() + plataformaMovil.getVelocidad().getFirst());

            // Si esta por debajo y la plataforma lo aplasta
            if (ranaDeFuego.getPosition().getSecond() <= (yPlataforma)){
                ranaDeFuego.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + ranaDeFuego.getHitBox()[1]/2);
            }
        }
        else if (ranaDeFuego.getVelocidad().getSecond() < 0 && yranaDeFuego + ranaDeFuego.getHitBox()[1]/2 <= yPlataforma+plataformaMovil.getHitBox()[1]*2/3 && yranaDeFuego > yPlataforma+plataformaMovil.getHitBox()[1]*1/6){
            switch (ranaDeFuego.getDireccion()) {
                case 'l' -> {ranaDeFuego.setDireccion('r');}
                case 'r' -> {ranaDeFuego.setDireccion('l');}
            }
            contadorRebotes++;
            ranaDeFuego.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
            ranaDeFuego.getNivel().reproducirSonido("enemigochocando", false);
        }
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        int yranaDeFuego = ranaDeFuego.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (ranaDeFuego.getVelocidad().getSecond() < 0 && ranaDeFuego.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            ranaDeFuego.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + ranaDeFuego.getHitBox()[1]/2);
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);
        }
        else if (ranaDeFuego.getVelocidad().getSecond() < 0 && yranaDeFuego + ranaDeFuego.getHitBox()[1]/2 <= yPlataforma + plataformaEstatica.getHitBox()[1]*2/3 && yranaDeFuego + ranaDeFuego.getHitBox()[1]/2 > plataformaEstatica.getHitBox()[1]*1/4){
            switch (ranaDeFuego.getDireccion()) {
                case 'l' -> {ranaDeFuego.setDireccion('r');}
                case 'r' -> {ranaDeFuego.setDireccion('l');}
            }
            contadorRebotes++;
            ranaDeFuego.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
            ranaDeFuego.getNivel().reproducirSonido("enemigochocando", false);
        }
    }

    public void visitTrampa(Trampa trampa){
        ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
    }
}
package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.Bro.Bro;
import Entidades.Enemigos.DemonioRojo;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import States.EstadoBro.EstadoBroEmpujando;

public class EstadoDemonioRojoCongelado extends EstadoDemonioRojo{ 
    
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private Bro broski;

    public EstadoDemonioRojoCongelado(DemonioRojo demonio){
        super(demonio);
        contadorRebotes = 0;
        demonio.getNivel().agregarPuntaje(150);
        demonio.setVelocidad(0, 0);
    }

    @Override
    public void accionar() {
        if(contadorRebotes>ConstantesJuego.REBOTES_MAXIMOS_BOLA_ENEMIGO){
            demonio.setEstado(new EstadoDemonioRojoMuriendo(demonio));
        }

        if (demonio.getVelocidad().getFirst()==0) demonio.getSkin().setTexturas("congelado3.png");
        else demonio.getSkin().setTexturas("rolling_"+(demonio.getDireccion()=='r'?"right":"left")+".gif");

        contadorAcciones++;
        if(demonio.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            demonio.descongelarse();
            
            actualizarEstado();
        }
        else if(demonio.getVelocidad().getFirst() == ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X) {
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(demonio.getDireccion()){
                case 'l' -> {demonio.getPosition().setFirst(demonio.getPosition().getFirst() - demonio.getVelocidad().getFirst());}
                case 'r' -> {demonio.getPosition().setFirst(demonio.getPosition().getFirst() + demonio.getVelocidad().getFirst());}
            }
        }
    }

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

        if(demonio.getVelocidad().getFirst() >= ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){

            if (xdemonio <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
                demonio.getPosition().setFirst(xPared - anchoParedMitad - anchodemonioMitad - demonio.getVelocidad().getFirst());
                demonio.setDireccion('l');
                contadorRebotes++;
            } else if (xPared + anchoParedMitad <= xdemonio){ //Esta a derecha de la pared
                demonio.getPosition().setFirst(xPared + anchoParedMitad + anchodemonioMitad + demonio.getVelocidad().getFirst());
                demonio.setDireccion('r');
                contadorRebotes++;
            } else if (ydemonio + altodemonioMitad <= yPared){ //Esta por debajo de la pared
                demonio.getPosition().setSecond(yPared-altoParedMitad-altodemonioMitad);
                demonio.getVelocidad().setSecond(0);
            } else if (ydemonio - altodemonioMitad >= yPared ){ //Esta por arriba
                demonio.getPosition().setSecond(yPared+altoParedMitad+altodemonioMitad);
                demonio.getVelocidad().setSecond(0);
                demonio.setTocandoPiso(true);
            }
            if(demonio.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && (demonio.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3)){
                demonio.setEstado(new EstadoDemonioRojoMuriendo(demonio));
            }

            if(demonio.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3){
                demonio.setEstado(new EstadoDemonioRojoMuriendo(demonio));
                demonio.getNivel().cargarSonido("enemigochocandomuerte", "src/Assets/audio/audioEfectos/enemigochocandomuerte.wav");
                demonio.getNivel().reproducirSonido("enemigochocandomuerte", false);
            } else{
                demonio.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
                demonio.getNivel().reproducirSonido("enemigochocando", false);
            }
            
        } else if (demonio.getVelocidad().getFirst() == 0){

            if ((xdemonio> xPared - anchoParedMitad ||
                xdemonio< xPared + anchoParedMitad) && broski!=null) {
            
                if (xdemonio < xPared) {
                    demonio.getPosition().setFirst(xPared - anchoParedMitad - anchodemonioMitad - broski.getHitBox()[0]);
                    broski.setDireccion('l');

                } else {
                    demonio.getPosition().setFirst(xPared + anchoParedMitad + anchodemonioMitad + broski.getHitBox()[0]);
                    broski.setDireccion('r');
                }
                contadorRebotes++;

                demonio.setTocandoPiso(true);
                demonio.getObserver().actualizar();

                demonio.setEstadoInterrumpido(false);

                demonio.setEstado(new EstadoDemonioRojoCongelado(demonio));
            }
        }
    }
    
    @Override
    public void actualizarEstado() {
        if(demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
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

        if(demonio.getVelocidad().getFirst() >= ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){

            if (xdemonio <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
                demonio.getPosition().setFirst(xPared - anchoParedMitad - anchodemonioMitad - demonio.getVelocidad().getFirst());
                demonio.setDireccion('l');
                contadorRebotes++;
            } else if (xPared + anchoParedMitad <= xdemonio){ //Esta a derecha de la pared
                demonio.getPosition().setFirst(xPared + anchoParedMitad + anchodemonioMitad + demonio.getVelocidad().getFirst());
                demonio.setDireccion('r');
                contadorRebotes++;
            } else if (ydemonio + altodemonioMitad <= yPared){ //Esta por debajo de la pared
                demonio.getPosition().setSecond(yPared-altoParedMitad-altodemonioMitad);
                demonio.getVelocidad().setSecond(0);
            } else if (ydemonio - altodemonioMitad >= yPared ){ //Esta por arriba
                demonio.getPosition().setSecond(yPared+altoParedMitad+altodemonioMitad);
                demonio.getVelocidad().setSecond(0);
                demonio.setTocandoPiso(true);
            }
            if(demonio.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && (demonio.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3)){
                demonio.setEstado(new EstadoDemonioRojoMuriendo(demonio));
            }

            if(demonio.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3){
                demonio.setEstado(new EstadoDemonioRojoMuriendo(demonio));
                demonio.getNivel().cargarSonido("enemigochocandomuerte", "src/Assets/audio/audioEfectos/enemigochocandomuerte.wav");
                demonio.getNivel().reproducirSonido("enemigochocandomuerte", false);
            } else{
                demonio.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
                demonio.getNivel().reproducirSonido("enemigochocando", false);
            }

        } else if (demonio.getVelocidad().getFirst() == 0){

            if ((xdemonio> xPared - anchoParedMitad ||
                xdemonio< xPared + anchoParedMitad) && broski!=null) {
            
                if (xdemonio < xPared) {
                    demonio.getPosition().setFirst(xPared - anchoParedMitad - anchodemonioMitad - broski.getHitBox()[0]);
                    broski.setDireccion('l');

                } else {
                    demonio.getPosition().setFirst(xPared + anchoParedMitad + anchodemonioMitad + broski.getHitBox()[0]);
                    broski.setDireccion('r');
                }
                contadorRebotes++;

                demonio.setTocandoPiso(true);
                demonio.getObserver().actualizar();

                demonio.setEstadoInterrumpido(false);

                demonio.setEstado(new EstadoDemonioRojoCongelado(demonio));
            }
        }

        paredDestructible.eliminarse();
    }

    public void visitBro(Bro bro){
        broski = bro;
        int yBro = bro.getPosition().getSecond();
        // Si el enemigo visita al bro, es porque esta congelado
        if(demonio.getNivelDeCongelamiento()>=ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && demonio.isPuedeGolpear() && yBro >= demonio.getPosition().getSecond() && demonio.getVelocidad().getFirst()==0){
            demonio.setDireccion(bro.getDireccion());
            if(bro.isListoParaPatear()){
                demonio.setVelocidad(ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X, 0);
            }
            else {
                if(bro.getDireccion() == 'l'){demonio.getPosition().setFirst(bro.getPosition().getFirst() - bro.getHitBox()[0]);}
                else{demonio.getPosition().setFirst(bro.getPosition().getFirst() + bro.getHitBox()[0]);}
                bro.setEstado(new EstadoBroEmpujando(bro));
                bro.setColisionandoEnemigo(true);
            }
        }

        else if(demonio.getNivelDeCongelamiento()>0 && demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX && demonio.isPuedeGolpear() && yBro >= demonio.getPosition().getSecond() && demonio.getVelocidad().getFirst()==0){
            bro.setColisionandoEnemigo(false);
        }
    }
    
    public void visitEscalera(Escalera escalera){}

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        int xPlataform = plataformaMovil.getPosition().getFirst();
        int yPlataforma = plataformaMovil.getPosition().getSecond();
        int ydemonio = demonio.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (demonio.getVelocidad().getSecond() < 0 && demonio.getPosition().getSecond() > yPlataforma || ((demonio.getPosition().getFirst() > xPlataform - plataformaMovil.getHitBox()[0]/2) 
            && (demonio.getPosition().getFirst() < xPlataform + plataformaMovil.getHitBox()[0]/2) && (demonio.getPosition().getSecond()+demonio.getHitBox()[1]/2> yPlataforma+plataformaMovil.getHitBox()[1]*3/4))){

            demonio.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + demonio.getHitBox()[1]/2);
            demonio.getPosition().setSecond(demonio.getPosition().getSecond() + plataformaMovil.getVelocidad().getSecond());
            demonio.getVelocidad().setSecond(0);
            demonio.setTocandoPiso(true);
        
            demonio.getPosition().setFirst(demonio.getPosition().getFirst() + plataformaMovil.getVelocidad().getFirst());

            // Si esta por debajo y la plataforma lo aplasta
            if (demonio.getPosition().getSecond() <= (yPlataforma)){
                demonio.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + demonio.getHitBox()[1]/2);
            }
        }
        else if (demonio.getVelocidad().getSecond() < 0 && ydemonio + demonio.getHitBox()[1]/2 <= yPlataforma+plataformaMovil.getHitBox()[1]*2/3 && ydemonio > yPlataforma + plataformaMovil.getHitBox()[1]*1/6){
            switch (demonio.getDireccion()) {
                case 'l' -> {demonio.setDireccion('r');}
                case 'r' -> {demonio.setDireccion('l');}
            }
            contadorRebotes++;
            demonio.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
            demonio.getNivel().reproducirSonido("enemigochocando", false);
        }
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        int ydemonio = demonio.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (demonio.getVelocidad().getSecond() < 0 && demonio.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            demonio.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + demonio.getHitBox()[1]/2);
            demonio.getVelocidad().setSecond(0);
            demonio.setTocandoPiso(true);
        }
        else if (demonio.getVelocidad().getSecond() < 0 && ydemonio + demonio.getHitBox()[1]/2 <= yPlataforma + plataformaEstatica.getHitBox()[1]*2/3 && ydemonio + demonio.getHitBox()[1]/2 > plataformaEstatica.getHitBox()[1]*1/4){
            switch (demonio.getDireccion()) {
                case 'l' -> {demonio.setDireccion('r');}
                case 'r' -> {demonio.setDireccion('l');}
            }
            contadorRebotes++;
            demonio.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
            demonio.getNivel().reproducirSonido("enemigochocando", false);
        }
    }

    public void visitTrampa(Trampa trampa){
        demonio.setEstado(new EstadoDemonioRojoMuriendo(demonio));
    }
}

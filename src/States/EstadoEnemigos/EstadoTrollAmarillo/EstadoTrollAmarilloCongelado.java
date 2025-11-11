package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Bro.Bro;
import Entidades.Enemigos.TrollAmarillo;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import States.EstadoBro.EstadoBroEmpujando;
public class EstadoTrollAmarilloCongelado extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private Bro broski;

    public EstadoTrollAmarilloCongelado(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        contadorRebotes = 0;
        trollAmarillo.getNivel().agregarPuntaje(300);
        trollAmarillo.setVelocidad(0, 0);
    }
    
    @Override
    public void accionar() {
        if(contadorRebotes>ConstantesJuego.REBOTES_MAXIMOS_BOLA_ENEMIGO){
            trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
        }
        if (trollAmarillo.getVelocidad().getFirst()==0) trollAmarillo.getSkin().setTexturas("congelado3.png");
        else trollAmarillo.getSkin().setTexturas("rolling_"+(trollAmarillo.getDireccion()=='r'?"right":"left")+".gif");

        contadorAcciones++;
        if(trollAmarillo.getVelocidad().getFirst() == 0 && contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            trollAmarillo.descongelarse();
            trollAmarillo.resetarVelocidad();
            actualizarEstado();
        }
        else if (trollAmarillo.getVelocidad().getFirst() == ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){
            // Aplico logica de movimiento si es que tiene velocidad seteada
            switch(trollAmarillo.getDireccion()){
                case 'l' -> {trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() - trollAmarillo.getVelocidad().getFirst());}
                case 'r' -> {trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() + trollAmarillo.getVelocidad().getFirst());}
            }
        }
    }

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

        if(trollAmarillo.getVelocidad().getFirst() >= ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){

            if (xtrollAmarillo <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
                trollAmarillo.getPosition().setFirst(xPared - anchoParedMitad - anchotrollAmarilloMitad - trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('l');
                contadorRebotes++;
            } else if (xPared + anchoParedMitad <= xtrollAmarillo){ //Esta a derecha de la pared
                trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad + trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('r');
                contadorRebotes++;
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

            if(trollAmarillo.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3){
                trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
                trollAmarillo.getNivel().cargarSonido("enemigochocandomuerte", "src/Assets/audio/audioEfectos/enemigochocandomuerte.wav");
                trollAmarillo.getNivel().reproducirSonido("enemigochocandomuerte", false);
            } else{
                trollAmarillo.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
                trollAmarillo.getNivel().reproducirSonido("enemigochocando", false);
            }

        }else if (trollAmarillo.getVelocidad().getFirst() == 0){

            if ((xtrollAmarillo> xPared - anchoParedMitad ||
                xtrollAmarillo< xPared + anchoParedMitad) && broski!=null) {
            
                if (xtrollAmarillo < xPared) {
                    trollAmarillo.getPosition().setFirst(xPared - anchoParedMitad - anchotrollAmarilloMitad - broski.getHitBox()[0]);
                    broski.setDireccion('l');

                } else {
                    trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad + broski.getHitBox()[0]);
                    broski.setDireccion('r');
                }

                trollAmarillo.setTocandoPiso(true);
                trollAmarillo.getObserver().actualizar();

                trollAmarillo.setEstadoInterrumpido(false);

                trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
            }
        }
    }
    
    public void actualizarEstado() {
        if(trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            trollAmarillo.setEstado(new EstadoTrollAmarilloSemiCongelado(trollAmarillo));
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

        if(trollAmarillo.getVelocidad().getFirst() >= ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){

            if (xtrollAmarillo <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
                trollAmarillo.getPosition().setFirst(xPared - anchoParedMitad - anchotrollAmarilloMitad - trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('l');
                contadorRebotes++;
            } else if (xPared + anchoParedMitad <= xtrollAmarillo){ //Esta a derecha de la pared
                trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad + trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('r');
                contadorRebotes++;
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

            if(trollAmarillo.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3){
                trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
                trollAmarillo.getNivel().cargarSonido("enemigochocandomuerte", "src/Assets/audio/audioEfectos/enemigochocandomuerte.wav");
                trollAmarillo.getNivel().reproducirSonido("enemigochocandomuerte", false);
            } else{
                trollAmarillo.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
                trollAmarillo.getNivel().reproducirSonido("enemigochocando", false);
            }
        }else if (trollAmarillo.getVelocidad().getFirst() == 0){

            if ((xtrollAmarillo> xPared - anchoParedMitad ||
                xtrollAmarillo< xPared + anchoParedMitad) && broski!=null) {
            
                if (xtrollAmarillo < xPared) {
                    trollAmarillo.getPosition().setFirst(xPared - anchoParedMitad - anchotrollAmarilloMitad - broski.getHitBox()[0]);
                    broski.setDireccion('l');

                } else {
                    trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad + broski.getHitBox()[0]);
                    broski.setDireccion('r');
                }
                contadorRebotes++;

                trollAmarillo.setTocandoPiso(true);
                trollAmarillo.getObserver().actualizar();

                trollAmarillo.setEstadoInterrumpido(false);

                trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
            }
        }
    }

    public void visitBro(Bro bro){
        broski = bro;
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

    public void visitEscalera(Escalera escalera){}
    
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        int xPlataform = plataformaMovil.getPosition().getFirst();
        int yPlataforma = plataformaMovil.getPosition().getSecond();
        int ytrollAmarillo = trollAmarillo.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (trollAmarillo.getVelocidad().getSecond() < 0 && trollAmarillo.getPosition().getSecond() > yPlataforma || ((trollAmarillo.getPosition().getFirst() > xPlataform - plataformaMovil.getHitBox()[0]/2) 
            && (trollAmarillo.getPosition().getFirst() < xPlataform + plataformaMovil.getHitBox()[0]/2) && (trollAmarillo.getPosition().getSecond()+trollAmarillo.getHitBox()[1]/2> yPlataforma+plataformaMovil.getHitBox()[1]*3/4))){

            trollAmarillo.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + trollAmarillo.getHitBox()[1]/2);
            trollAmarillo.getPosition().setSecond(trollAmarillo.getPosition().getSecond() + plataformaMovil.getVelocidad().getSecond());
            trollAmarillo.getVelocidad().setSecond(0);
            trollAmarillo.setTocandoPiso(true);
        
            trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst() + plataformaMovil.getVelocidad().getFirst());

            // Si esta por debajo y la plataforma lo aplasta
            if (trollAmarillo.getPosition().getSecond() <= (yPlataforma)){
                trollAmarillo.getPosition().setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + trollAmarillo.getHitBox()[1]/2);
            }
        }
        else if (trollAmarillo.getVelocidad().getSecond() < 0 && ytrollAmarillo + trollAmarillo.getHitBox()[1]/2 <= yPlataforma+plataformaMovil.getHitBox()[1]*2/3 && ytrollAmarillo > yPlataforma+plataformaMovil.getHitBox()[1]*1/6){
            switch (trollAmarillo.getDireccion()) {
                case 'l' -> {trollAmarillo.setDireccion('r');}
                case 'r' -> {trollAmarillo.setDireccion('l');}
            }
            contadorRebotes++;
            trollAmarillo.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
            trollAmarillo.getNivel().reproducirSonido("enemigochocando", false);
        }
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        int ytrollAmarillo = trollAmarillo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (trollAmarillo.getVelocidad().getSecond() < 0 && trollAmarillo.getPosition().getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            trollAmarillo.getPosition().setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + trollAmarillo.getHitBox()[1]/2);
            trollAmarillo.getVelocidad().setSecond(0);
            trollAmarillo.setTocandoPiso(true);
        }
        else if (trollAmarillo.getVelocidad().getSecond() < 0 && ytrollAmarillo + trollAmarillo.getHitBox()[1]/2 <= yPlataforma + plataformaEstatica.getHitBox()[1]*2/3 && ytrollAmarillo + trollAmarillo.getHitBox()[1]/2 > plataformaEstatica.getHitBox()[1]*1/4){
            switch (trollAmarillo.getDireccion()) {
                case 'l' -> {trollAmarillo.setDireccion('r');}
                case 'r' -> {trollAmarillo.setDireccion('l');}
            }
            contadorRebotes++;
            trollAmarillo.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
            trollAmarillo.getNivel().reproducirSonido("enemigochocando", false);
        }
    }

    public void visitTrampa(Trampa trampa){
        trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
    }
}

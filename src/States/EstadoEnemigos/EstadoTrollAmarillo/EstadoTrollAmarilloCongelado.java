package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Bro.Bro;
import Entidades.Enemigos.TrollAmarillo;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import States.EstadoBro.EstadoBroEmpujando;
public class EstadoTrollAmarilloCongelado extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private char direccionPrevia;
    private Bro broski;

    public EstadoTrollAmarilloCongelado(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        contadorRebotes = 0;
        direccionPrevia = trollAmarillo.getDireccion();
        trollAmarillo.getNivel().agregarPuntaje(300);
        trollAmarillo.setVelocidad(0, 0);
    }
    
    @Override
    public void accionar() {
        if(contadorRebotes>ConstantesJuego.REBOTES_MAXIMOS_BOLA_ENEMIGO){
            trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
        } else if(direccionPrevia != trollAmarillo.getDireccion()){
            contadorRebotes++;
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

        direccionPrevia = trollAmarillo.getDireccion();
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
            } else if (xPared + anchoParedMitad <= xtrollAmarillo){ //Esta a derecha de la pared
                trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad + trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('r');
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
            } else if (xPared + anchoParedMitad <= xtrollAmarillo){ //Esta a derecha de la pared
                trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad + trollAmarillo.getVelocidad().getFirst());
                trollAmarillo.setDireccion('r');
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

    public void visitEscalera(){}
}

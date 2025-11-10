package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoTrollAmarilloCongelado extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private char direccionPrevia;

    public EstadoTrollAmarilloCongelado(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        contadorRebotes = 0;
        direccionPrevia = trollAmarillo.getDireccion();
        trollAmarillo.getNivel().agregarPuntaje(150);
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
        if(trollAmarillo.getVelocidad().getFirst() >= ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){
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

            trollAmarillo.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
            trollAmarillo.getNivel().reproducirSonido("enemigochocando", false);

            if(trollAmarillo.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3){
                trollAmarillo.setEstado(new EstadoTrollAmarilloMuriendo(trollAmarillo));
            }
            else if (trollAmarillo.getVelocidad().getFirst() == 0){

                if (xtrollAmarillo + anchotrollAmarilloMitad > xPared - anchoParedMitad ||
                    xtrollAmarillo - anchotrollAmarilloMitad < xPared + anchoParedMitad) {

                    if (xtrollAmarillo < xPared) {
                        trollAmarillo.getPosition().setFirst(xPared - anchoParedMitad - anchotrollAmarilloMitad);
                    } else {
                        trollAmarillo.getPosition().setFirst(xPared + anchoParedMitad + anchotrollAmarilloMitad);
                    }

                    trollAmarillo.setVelocidad(0, 0);
                    trollAmarillo.setTocandoPiso(true);
                    trollAmarillo.getObserver().actualizar();

                    trollAmarillo.setEstadoInterrumpido(false);

                    trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
                }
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

        paredDestructible.eliminarse();
        trollAmarillo.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
        trollAmarillo.getNivel().reproducirSonido("enemigochocando", false);
    }
}

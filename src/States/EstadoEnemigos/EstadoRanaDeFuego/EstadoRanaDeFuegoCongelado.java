package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoRanaDeFuegoCongelado extends EstadoRanaDeFuego{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    private int contadorRebotes;
    private char direccionPrevia;

    public EstadoRanaDeFuegoCongelado(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
        contadorRebotes = 0;
        direccionPrevia = ranaDeFuego.getDireccion();
        ranaDeFuego.getNivel().agregarPuntaje(150);
        ranaDeFuego.setVelocidad(0, 0);
    }
    
    @Override
    public void accionar() {
        if(contadorRebotes>ConstantesJuego.REBOTES_MAXIMOS_BOLA_ENEMIGO){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
        } else if(direccionPrevia != ranaDeFuego.getDireccion()){
            contadorRebotes++;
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

        direccionPrevia = ranaDeFuego.getDireccion();
    }

    public void visitPared(Pared pared){
        if(ranaDeFuego.getVelocidad().getFirst() >= ConstantesJuego.VELOCIDAD_BOLA_NIEVE_X){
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
                ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad - ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('l');
            } else if (xPared + anchoParedMitad <= xranaDeFuego){ //Esta a derecha de la pared
                ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad + ranaDeFuego.getVelocidad().getFirst());
                ranaDeFuego.setDireccion('r');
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
            ranaDeFuego.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
            ranaDeFuego.getNivel().reproducirSonido("enemigochocando", false);

            if(ranaDeFuego.getPosition().getSecond()<=ConstantesVista.TAMANIO_TILES*3){
                ranaDeFuego.setEstado(new EstadoRanaDeFuegoMuriendo(ranaDeFuego));
            }
            else if (ranaDeFuego.getVelocidad().getFirst() == 0){

                if (xranaDeFuego + anchoranaDeFuegoMitad > xPared - anchoParedMitad ||
                    xranaDeFuego - anchoranaDeFuegoMitad < xPared + anchoParedMitad) {

                    if (xranaDeFuego < xPared) {
                        ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad);
                    } else {
                        ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad);
                    }

                    ranaDeFuego.setVelocidad(0, 0);
                    ranaDeFuego.setTocandoPiso(true);
                    ranaDeFuego.getObserver().actualizar();

                    ranaDeFuego.setEstadoInterrumpido(false);

                    ranaDeFuego.setEstado(new EstadoRanaDeFuegoCongelado(ranaDeFuego));
                }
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

        if (xranaDeFuego <= xPared - anchoParedMitad ){ //Esta a izquierda de la pared
            ranaDeFuego.getPosition().setFirst(xPared - anchoParedMitad - anchoranaDeFuegoMitad - ranaDeFuego.getVelocidad().getFirst());
            ranaDeFuego.setDireccion('l');
        } else if (xPared + anchoParedMitad <= xranaDeFuego){ //Esta a derecha de la pared
            ranaDeFuego.getPosition().setFirst(xPared + anchoParedMitad + anchoranaDeFuegoMitad + ranaDeFuego.getVelocidad().getFirst());
            ranaDeFuego.setDireccion('r');
        } else if (yranaDeFuego + altoranaDeFuegoMitad <= yPared){ //Esta por debajo de la pared
            ranaDeFuego.getPosition().setSecond(yPared-altoParedMitad-altoranaDeFuegoMitad);
            ranaDeFuego.getVelocidad().setSecond(0);
        } else if (yranaDeFuego - altoranaDeFuegoMitad >= yPared ){ //Esta por arriba
            ranaDeFuego.getPosition().setSecond(yPared+altoParedMitad+altoranaDeFuegoMitad);
            ranaDeFuego.getVelocidad().setSecond(0);
            ranaDeFuego.setTocandoPiso(true);
        }
        paredDestructible.eliminarse();

        ranaDeFuego.getNivel().cargarSonido("enemigochocando", "src/Assets/audio/audioEfectos/enemigochocando.wav");
        ranaDeFuego.getNivel().reproducirSonido("enemigochocando", false);
    }
}
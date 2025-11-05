package States.EstadoEnemigos.EstadoFantasma;

import Entidades.Enemigos.Fantasma;
import Grafica.ConstantesVista;

public class EstadoFantasmaCaminando extends EstadoFantasma{
    
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2;

    public EstadoFantasmaCaminando(Fantasma fantasma){
        super(fantasma);
    }
    
    public void accionar(){
        fantasma.getSkin().setTexturas("walking_"+(fantasma.getDireccion() == 'r' ? "right" : "left")+".gif");
        contadorAcciones++;
        if(contadorAcciones==1){
            fantasma.elegirDireccion();
        }
        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && fantasma.getTocandoPiso() && !fantasma.getEstadoInterrumpido()){
            switch (fantasma.getDireccion()) {
                case 'r':{
                    moverADere();
                    break;
                }
                case 'l':{
                    moverAIzq();
                    break;
                }

            }
            switch (fantasma.getMovimientoEnY()) {
                case 'u':{
                    moverAArriba();
                    break;
                }
                case 'd':{
                    moverAAbajo();
                    break;
                }
            }
        }
        else {
            actualizarEstado();
        }
    }

    private void moverAIzq(){
        if(fantasma.getPosition().getFirst()-fantasma.getHitBox()[0]/2>0){   
            fantasma.getPosition().setFirst(fantasma.getPosition().getFirst()-fantasma.getVelocidad().getFirst());
        }
    }

    private void moverADere(){
        if(fantasma.getPosition().getFirst()+fantasma.getHitBox()[0]/2< ConstantesVista.PANEL_ANCHO){
            fantasma.getPosition().setFirst(fantasma.getPosition().getFirst()+fantasma.getVelocidad().getFirst());
        }
    }

    private void moverAAbajo(){
        if(fantasma.getPosition().getSecond()-fantasma.getHitBox()[1]/2>0){
            fantasma.getPosition().setSecond(fantasma.getPosition().getSecond()-fantasma.getVelocidad().getSecond());
        }
    }

    private void moverAArriba(){
        if(fantasma.getPosition().getSecond()+fantasma.getHitBox()[1]/2< ConstantesVista.PANEL_ALTO){
            fantasma.getPosition().setSecond(fantasma.getPosition().getSecond()+fantasma.getVelocidad().getSecond());
        }
    }
    
    public void actualizarEstado(){
        fantasma.setEstado(new EstadoFantasmaCaminando(fantasma));
    }
}

package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloCaminando extends EstadoTrollAmarillo {

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2; //Simula 2 segundos 
    
    public EstadoTrollAmarilloCaminando(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    @Override
    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            trollAmarillo.elegirDireccion();// definir direccion
        }
        else{
            if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && trollAmarillo.getTocandoPiso() && !trollAmarillo.getEstadoInterrumpido()) {
                switch(trollAmarillo.getDireccion()) {
                    case 'r' -> moverADere();
                    case 'l' -> moverAIzq();
                }
            } 
            else{
                trollAmarillo.actualizarEstado();
            }
        }
    }

    @Override
    public String getClaveState() {
        return "walking";
    }


    private void moverAIzq(){
        trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst()-trollAmarillo.getVelocidad().getFirst());
    }

    private void moverADere(){
        trollAmarillo.getPosition().setFirst(trollAmarillo.getPosition().getFirst()+trollAmarillo.getVelocidad().getFirst());
    }
}



/*
public class EstadoRanaDeFuegoCaminando extends EstadoRanaDeFuego{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2;

    public EstadoRanaDeFuegoCaminando(RanaDeFuego enemigo){
        super(enemigo);
    }

    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones==1){
            ranaDeFuego.elegirDireccion();
        }
        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && ranaDeFuego.getTocandoPiso() && !ranaDeFuego.getEstadoInterrumpido()){
            switch(ranaDeFuego.getDireccion()){
                case 'l' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() - ranaDeFuego.getVelocidad().getFirst());}
                case 'r' -> {ranaDeFuego.getPosition().setFirst(ranaDeFuego.getPosition().getFirst() + ranaDeFuego.getVelocidad().getFirst());}
            }
        }
        else {
            siguienteAccionAleatoria();
        }
    }

    public String getClaveState() {
        return "walking";
    }

    private void siguienteAccionAleatoria(){
        if(!ranaDeFuego.getEstadoInterrumpido() && ranaDeFuego.getTocandoPiso()){
            int r = RandomGenerator.getDefault().nextInt(3);
            switch (r){
                case 0 -> {ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatica(ranaDeFuego));}
                case 1 -> {ranaDeFuego.setEstado(new EstadoRanaDeFuegoCaminando(ranaDeFuego));}
                case 2 -> {ranaDeFuego.setEstado(new EstadoRanaDeFuegoAtacando(ranaDeFuego));}
            }
        }
        else if (ranaDeFuego.getEstadoInterrumpido()){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
        }
        else if (!ranaDeFuego.getTocandoPiso()){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoCayendo(ranaDeFuego));
        }
    }
}
 */
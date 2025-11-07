package States.EstadoEnemigos.EstadoRanaDeFuego;

import Entidades.Enemigos.RanaDeFuego;
import Grafica.ConstantesVista;

public class EstadoRanaDeFuegoAtacando extends EstadoRanaDeFuego{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoRanaDeFuegoAtacando(RanaDeFuego ranaDeFuego){
        super(ranaDeFuego);
    }

    public void accionar() {
        ranaDeFuego.getSkin().setTexturas("attacking_"+(ranaDeFuego.getDireccion() == 'r' ? "right" : "left")+".gif");
        contadorAcciones++;
        if (contadorAcciones == 1) {
            //ranaDeFuego.getNivel().reproducirSonido("src/Assets/audio/audioEstadosRanaDeFuego/ranaDeFuegoAtacando.wav");
            ranaDeFuego.getNivel().cargarSonido("ranaDeFuegoAtacando", "src/Assets/audio/audioEstadosRanaDeFuego/ranaDeFuegoAtacando.wav");
            ranaDeFuego.getNivel().reproducirSonido("ranaDeFuegoAtacando", false);
        
            switch (ranaDeFuego.getDireccion()){
                case 'r' -> {
                    ranaDeFuego.getNivel().getCreadorDeEntidad().createEntity('g', ranaDeFuego.getPosition().getFirst()+ConstantesVista.TAMANIO_TILES/2,ranaDeFuego.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2,ranaDeFuego.getDireccion());
                }
                case 'l' -> {
                    ranaDeFuego.getNivel().getCreadorDeEntidad().createEntity('g', ranaDeFuego.getPosition().getFirst()-ConstantesVista.TAMANIO_TILES/2,ranaDeFuego.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2,ranaDeFuego.getDireccion());
                }
            }
        }
        else{
            if(contadorAcciones>= INTERVALO_CAMBIO_ESTADO){ 
                actualizarEstado();
            }
        }
    }

    public void actualizarEstado(){
        if(!ranaDeFuego.getEstadoInterrumpido()){
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoEstatico(ranaDeFuego));
        }
        else {
            ranaDeFuego.setEstado(new EstadoRanaDeFuegoSemiCongelada(ranaDeFuego));
        }
    }
}
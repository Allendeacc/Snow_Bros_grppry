package States.EstadoEnemigos.EstadoMoghera;

import Entidades.Enemigos.Moghera;
import Grafica.ConstantesVista;

public class EstadoMogheraAtacando extends EstadoMoghera{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoMogheraAtacando(Moghera moghera) {
        super(moghera);
    }

    public void accionar() {
        moghera.getSkin().setTexturas("attacking_"+(moghera.getDireccion() == 'r' ? "right" : "left")+".png");
        contadorAcciones++;
        if (contadorAcciones == 1) {
            moghera.getNivel().cargarSonido("mogheraAtacando", "src/Assets/audio/audioEstadosMoghera/mogheraAtacando.wav");
            moghera.getNivel().reproducirSonido("mogheraAtacando", false);
            switch (moghera.getDireccion()){
                case 'r' -> {
                    moghera.getNivel().getCreadorDeEntidad().createEntity('l', moghera.getPosition().getFirst()+ConstantesVista.TAMANIO_TILES/2 , moghera.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2 + 35 , moghera.getDireccion());
                }
                case 'l' -> {
                    moghera.getNivel().getCreadorDeEntidad().createEntity('l', moghera.getPosition().getFirst()-ConstantesVista.TAMANIO_TILES/2, moghera.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2 + 35, moghera.getDireccion());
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
        if (!moghera.getEstadoInterrumpido()){
            moghera.setEstado(new EstadoMogheraEstatico(moghera));
        } else moghera.setEstado(new EstadoMogheraMuriendo(moghera));
    }
}

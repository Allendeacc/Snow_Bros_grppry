package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;

public class EstadoKamakichiAtacando extends EstadoKamakichi{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoKamakichiAtacando(Kamakichi kamakichi){
        super(kamakichi);
    }

    public void accionar(){
        contadorAcciones++;
        if (contadorAcciones == 1) {
            kamakichi.getNivel().reproducirSonido("src/Assets/audio/audioEstadosKamakichi/kamakichiAtacando.wav");

            switch (kamakichi.getDireccion()){
                case 'r' -> {
                    kamakichi.getNivel().getCreadorDeEntidad().createEntity('j', kamakichi.getPosition().getFirst()+ConstantesVista.TAMANIO_TILES/2,kamakichi.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2,kamakichi.getDireccion());
                }
                case 'l' -> {
                    kamakichi.getNivel().getCreadorDeEntidad().createEntity('j', kamakichi.getPosition().getFirst()-ConstantesVista.TAMANIO_TILES/2,kamakichi.getPosition().getSecond()+ConstantesVista.TAMANIO_TILES/2,kamakichi.getDireccion());
                }
            }
        }
        else{
            if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
                actualizarEstado();
            }
        }
    }

    public void actualizarEstado(){
        if (!kamakichi.getEstadoInterrumpido()){
            kamakichi.setEstado(new EstadoKamakichiEstatico(kamakichi));
        } else kamakichi.setEstado(new EstadoKamakichiMuriendo(kamakichi));
    }

    public String getClaveState() {
        return "attacking";
    }
}
package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;

public class EstadoKamakichiAtacando extends EstadoKamakichi{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;

    public EstadoKamakichiAtacando(Kamakichi kamakichi){
        super(kamakichi);
    }

    public void accionar(){
        kamakichi.getSkin().setTexturas("attacking.png");

        contadorAcciones++;

        if (contadorAcciones == 1) {
            kamakichi.getNivel().cargarSonido("kamakichiAtacando", "src/Assets/audio/audioEstadosKamakichi/kamakichiAtacando.wav");
            kamakichi.getNivel().reproducirSonido("kamakichiAtacando", false);
        
            kamakichi.getNivel().getCreadorDeEntidad().createEntity('j', kamakichi.getPosition().getFirst()-kamakichi.getHitBox()[0]/2,kamakichi.getPosition().getSecond(),'l');
            kamakichi.getNivel().getCreadorDeEntidad().createEntity('j', kamakichi.getPosition().getFirst()-kamakichi.getHitBox()[0]/4,kamakichi.getPosition().getSecond()+kamakichi.getHitBox()[1]/2,'l');
            kamakichi.getNivel().getCreadorDeEntidad().createEntity('j', kamakichi.getPosition().getFirst()+kamakichi.getHitBox()[0]/2,kamakichi.getPosition().getSecond(),'r');
            kamakichi.getNivel().getCreadorDeEntidad().createEntity('j', kamakichi.getPosition().getFirst()+kamakichi.getHitBox()[0]/4-ConstantesVista.TAMANIO_TILES/2,kamakichi.getPosition().getSecond()+kamakichi.getHitBox()[1]/2,'r');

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
        } else {
            kamakichi.setEstado(new EstadoKamakichiMuriendo(kamakichi));
        }
    }
}
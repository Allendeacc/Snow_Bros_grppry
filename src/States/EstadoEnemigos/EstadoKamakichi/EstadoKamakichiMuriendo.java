package States.EstadoEnemigos.EstadoKamakichi;

import Entidades.Enemigos.Kamakichi;
import Grafica.ConstantesVista;

public class EstadoKamakichiMuriendo extends EstadoKamakichi{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS;
    
    public EstadoKamakichiMuriendo(Kamakichi kamakichi){
        super(kamakichi);
        kamakichi.setPuedeGolpear(false);
        kamakichi.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        kamakichi.getSkin().setTexturas("attacking.png");

        contadorAcciones++;

        if(contadorAcciones==1){
            kamakichi.getNivel().cargarSonido("kamakichiMuriendo", "src/Assets/audio/audioEstadosKamakichi/kamakichiMuriendo.wav");
            kamakichi.getNivel().reproducirSonido("kamakichiMuriendo", false);
        }
        
        if (contadorAcciones>=INTERVALO_CAMBIO_ESTADO){
            kamakichi.eliminarse();
        }
    }

    public void actualizarEstado(){}

    public void dormirse(){}
}

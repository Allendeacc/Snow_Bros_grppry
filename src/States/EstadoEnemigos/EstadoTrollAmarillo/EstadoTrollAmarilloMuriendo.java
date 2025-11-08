package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;

public class EstadoTrollAmarilloMuriendo extends EstadoTrollAmarillo {

    public EstadoTrollAmarilloMuriendo(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
        trollAmarillo.setPuedeGolpear(false);
        trollAmarillo.setNivelDeCongelamiento(0);
    }

    public void accionar() {
        contadorAcciones++;

        trollAmarillo.getSkin().setTexturas("dying.gif");
        if (contadorAcciones>=ConstantesVista.FPS){
            trollAmarillo.eliminarse();
            trollAmarillo.getNivel().agregarPuntaje(300);
        }
    }
}

package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoCongelable;
import Grafica.ConstantesVista;

public class EstadoEnemigoSemiCongelado extends EstadoEnemigo{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2; 

    public EstadoEnemigoSemiCongelado(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){

        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO && enemigo.getVelocidad().getFirst() == 0 && ((EnemigoCongelable)enemigo).getNivelDeCongelamiento() > 0){
            ((EnemigoCongelable)enemigo).descongelarse();
        }
        else{
                enemigo.actualizarEstado();
            }
    }

    public String getClaveState() {
        return "semi-frozen";
    }
}

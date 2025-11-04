package States.EstadoEnemigos;
import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoCongelable;
import Grafica.ConstantesVista;
import Juego.Nivel.ConstanteEntidades;

public class EstadoEnemigoCongelado extends EstadoEnemigo{

    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3; 

    public EstadoEnemigoCongelado(Enemigo enemigo){
        super(enemigo);
        ((EnemigoCongelable)enemigo).setNivelDeCongelamiento(100);
    }

    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO && enemigo.getVelocidad().getFirst() == 0){//==0 aporq cuando se congela queda en 0
            ((EnemigoCongelable)enemigo).descongelarse();
            enemigo.setEstado(new EstadoEnemigoSemiCongelado(enemigo));
        } 
        else if (enemigo.getVelocidad().getFirst() == ConstanteEntidades.VELOCIDAD_BOLA_NIEVE_X){// El enemigo se esta moviendo
            enemigo.moverse();
        }
        enemigo.getObserver().actualizar();
    }

    public String getClaveState() {
        return "frozen";
    }
}

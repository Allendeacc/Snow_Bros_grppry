package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoCongelable;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoEnemigoSemiCongelado extends EstadoEnemigo{

    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1.5; 

    public EstadoEnemigoSemiCongelado(Enemigo enemigo){
        super(enemigo);
    }

    public void accionar(){

        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO && ((EnemigoCongelable)enemigo).getNivelDeCongelamiento() > 0){
            ((EnemigoCongelable)enemigo).descongelarse();
        }
        enemigo.getObserver().actualizar();
    }

    public String getClaveState() {
        return "semi-frozen" + (((EnemigoCongelable)enemigo).getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX ? "1" : "2");
    }
}

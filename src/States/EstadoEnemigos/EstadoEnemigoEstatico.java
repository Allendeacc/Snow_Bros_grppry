package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;

public class EstadoEnemigoEstatico extends EstadoEnemigo {
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = 45; 

    public EstadoEnemigoEstatico(Enemigo enemigo){
        super(enemigo);
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO ) {
            enemigo.actualizarEstado();
        }
    }

    public String getClaveState() {
        return "static";
    }
}

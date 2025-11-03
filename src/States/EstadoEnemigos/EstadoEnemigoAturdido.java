package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoNoCongelable;

public class EstadoEnemigoAturdido extends EstadoEnemigo {
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = 90; 
    
    public EstadoEnemigoAturdido(Enemigo enemigo){
        super(enemigo);
        contadorAcciones=0;
    }

    public void accionar(){
        contadorAcciones++;
        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO ) {
            ((EnemigoNoCongelable) enemigo).aturdido();//implementar metodo en enemigos no congelables
        }
        else{
            enemigo.actualizarEstado();
        }
    }

    public String getClaveState() {
        return "stunned";
    }
}

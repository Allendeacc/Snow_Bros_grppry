package States.EstadoEnemigos;

import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoCongelable;

public class EstadoEnemigoSemiCongelado extends EstadoEnemigo{

    private long tiempoUltimoTick;

    public EstadoEnemigoSemiCongelado(Enemigo enemigo){
        super(enemigo);
        tiempoUltimoTick = System.currentTimeMillis();
    }

    public void accionar(){
        long ahora = System.currentTimeMillis();

        // cada 100 ms reducimos el nivel de congelado
        if (ahora - tiempoUltimoTick >= 100) {
            tiempoUltimoTick = ahora;
            ((EnemigoCongelable)enemigo).descongelarse();

            if (((EnemigoCongelable)enemigo).getNivelDeCongelamiento() <= 0) {
                enemigo.setEstado(new EstadoEnemigoEstatico(enemigo));
            }
        }
    }

    public String getClaveState() {
        return "semi-frozen";
    }
}

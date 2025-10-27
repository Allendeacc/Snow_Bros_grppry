package States.EstadoEnemigos.Congelables;

import Entidades.Enemigos.EnemigoCongelable;
import States.EstadoEnemigos.EstadoEnemigo;

public class EstadoCongelado extends EstadoEnemigo{

    public EstadoCongelado(EnemigoCongelable enemigo){
        super(enemigo);
        claveState = "frozen";
    }

    public void accionar(){
        ((EnemigoCongelable)enemigo).descongelarse();
    }
}

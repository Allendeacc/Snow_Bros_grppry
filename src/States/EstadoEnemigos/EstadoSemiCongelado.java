package States.EstadoEnemigos;

import Entidades.Enemigos.EnemigoCongelable;
import States.EstadoEntidad;

public class EstadoSemiCongelado implements EstadoEntidad{
    private EnemigoCongelable enemigo;

    public EstadoSemiCongelado(EnemigoCongelable enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        enemigo.descongelarse();
    }

    @Override
    public String getClaveState() {
        return "semi-frozen";
    }
}

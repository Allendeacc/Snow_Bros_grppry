package States;

import Entidades.Enemigos.EnemigoCongelable;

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

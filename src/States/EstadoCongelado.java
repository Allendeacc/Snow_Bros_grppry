package States;

import Entidades.Enemigos.EnemigoCongelable;

public class EstadoCongelado implements EstadoEntidad{
    private EnemigoCongelable enemigo;

    public EstadoCongelado(EnemigoCongelable enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        enemigo.descongelarse();
    }

    @Override
    public String getClaveState() {
        return "frozen";
    }
}

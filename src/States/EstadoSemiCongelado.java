package States;

import Entidades.Enemigos.EnemigoCongelable;

public class EstadoSemiCongelado implements EstadoEntidad{
    private EnemigoCongelable enemigo;

    public EstadoSemiCongelado(EnemigoCongelable enemigo){
        this.enemigo = enemigo;
    }

    public void accionar(){
        enemigo.moverse();
    }

    @Override
    public String getClaveState() {
        return "semi-frozen";
    }
}

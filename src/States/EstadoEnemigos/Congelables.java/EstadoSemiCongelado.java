package States.EstadoEnemigos.Congelables;

import Entidades.Enemigos.EnemigoCongelable;
import States.EstadoEnemigos.EstadoEnemigo;
import States.EstadoEnemigos.Congelables.EstadoCongelado;

public class EstadoSemiCongelado extends EstadoEnemigo{

    protected EnemigoCongelable enemigoCongelable;

    public EstadoSemiCongelado(EnemigoCongelable enemigo){
        super(enemigo,"semi-frozen");
        enemigoCongelable = enemigo;
    }

    public void accionar() {
        enemigoCongelable.setNivelDeCongelamiento(enemigoCongelable.getNivelDeCongelamiento() + 1);
        if (enemigoCongelable.getNivelDeCongelamiento() >= 5) {
            enemigoCongelable.setEstado(new EstadoCongelado(enemigoCongelable));
        }
    }
}
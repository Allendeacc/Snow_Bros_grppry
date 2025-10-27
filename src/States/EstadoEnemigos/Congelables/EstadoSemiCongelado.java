package States.EstadoEnemigos.Congelables;

import Entidades.Enemigos.EnemigoCongelable;
import States.EstadoEnemigos.EstadoEnemigo;

public class EstadoSemiCongelado extends EstadoEnemigo{

    public EstadoSemiCongelado(EnemigoCongelable enemigo){
        super(enemigo);
        claveState = "semi-frozen";
    }

    public void accionar() {
        ((EnemigoCongelable)enemigo).setNivelDeCongelamiento(((EnemigoCongelable)enemigo).getNivelDeCongelamiento() + 1);
        if (((EnemigoCongelable)enemigo).getNivelDeCongelamiento() == 5) {
            ((EnemigoCongelable)enemigo).setEstado(new EstadoCongelado(((EnemigoCongelable)enemigo)));
        }
    }
}
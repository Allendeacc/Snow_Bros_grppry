package States.EstadoEnemigos;

import Entidades.Enemigos.EnemigoCongelable;

public class EstadoEnemigoCongelado extends EstadoEnemigo{

    private long tiempoInicio;
    private long duracion;

    public EstadoEnemigoCongelado(EnemigoCongelable enemigo){
        super(enemigo);
        enemigo.setNivelDeCongelamiento(100);
        duracion = 3000; // 3 segundos congelado total
        tiempoInicio = System.currentTimeMillis();
    }

    public void accionar(){
        long transcurrido = System.currentTimeMillis() - tiempoInicio;
        if (transcurrido >= duracion) {
            enemigo.setEstado(new EstadoEnemigoSemiCongelado(enemigo));
        }
        // Congelado completamente → no se mueve ni se descongela todavía
        ((EnemigoCongelable)enemigo).descongelarse();
    }

    public void moverEnemigoCongelado(){
        enemigo.aplicarGravedad();
        enemigo.moverse();
    }

    public String getClaveState() {
        return "frozen";
    }
}

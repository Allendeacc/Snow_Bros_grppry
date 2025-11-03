package States.EstadoEnemigos;
import Entidades.Enemigos.Enemigo;
import Entidades.Enemigos.EnemigoCongelable;

public class EstadoEnemigoCongelado extends EstadoEnemigo{

    //private long tiempoInicio;
    //private long duracion;
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = 135; 

    public EstadoEnemigoCongelado(Enemigo enemigo){
        super(enemigo);
        ((EnemigoCongelable)enemigo).setNivelDeCongelamiento(100);
        //duracion = 3000; // 3 segundos congelado total
        // tiempoInicio = System.currentTimeMillis();
        contadorAcciones= 0;
    }

    public void accionar(){
        //long transcurrido = System.currentTimeMillis() - tiempoInicio;
        contadorAcciones++;
        if(contadorAcciones>= INTERVALO_CAMBIO_ESTADO && enemigo.getVelocidad().getFirst()==0){//==0 aporq cuando se congela queda en 0
            enemigo.setEstado(new EstadoEnemigoSemiCongelado(enemigo));
        }
        // if (transcurrido >= duracion) {
        //     enemigo.setEstado(new EstadoEnemigoSemiCongelado(enemigo));
        // }
        // // Congelado completamente → no se mueve ni se descongela todavía
        // ((EnemigoCongelable)enemigo).descongelarse();
    }

    // public void moverEnemigoCongelado(){
    //     enemigo.aplicarGravedad();
    //     enemigo.moverse();
    // }

    public String getClaveState() {
        return "frozen";
    }
}

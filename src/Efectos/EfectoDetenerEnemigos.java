package Efectos;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class EfectoDetenerEnemigos extends Efecto{

    private final Nivel nivel;

    public EfectoDetenerEnemigos(Nivel nivel){
        this.nivel = nivel;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * 3;
    }

    @Override
    public void decrementarTiempo(){
        tiempoDeDuracionEnIntervalosDeActualizacion--;
        if (tiempoDeDuracionEnIntervalosDeActualizacion <= 0){
            hiloEfectosPowerUps.eliminarEfectoDetenerEnemigos();
        }
    }

    @Override
    public void eliminarEfecto() {
        nivel.reanudarHiloEnemigos();
    }
    
    @Override
    public void aplicarEfecto() {
        nivel.detenerHiloEnemigos();
    }

    

}

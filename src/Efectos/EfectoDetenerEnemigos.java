package Efectos;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class EfectoDetenerEnemigos extends Efecto {

    private final Nivel nivel;

    public EfectoDetenerEnemigos(Nivel nivel){
        super();
        this.nivel = nivel;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * 3;
    }

    @Override
    public void decrementarTiempo(){
        if (!activo) return;
        tiempoDeDuracionEnIntervalosDeActualizacion--;
        if (tiempoDeDuracionEnIntervalosDeActualizacion <= 0){
            activo = false;
        }
    }
    
    @Override
    public void eliminarEfecto() {
        nivel.despertarEnemigos();
    }
    
    @Override
    public void aplicarEfecto() {
        nivel.dormirEnemigos();
    }
}
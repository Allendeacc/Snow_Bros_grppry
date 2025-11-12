package Efectos;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class EfectoDetenerEnemigos extends Efecto {

    private final Nivel nivel;

    public EfectoDetenerEnemigos(Nivel nivel){
        this.nivel = nivel;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * 3;
    }

    public void decrementarTiempo(){
        if (!activo) return;
        tiempoDeDuracionEnIntervalosDeActualizacion--;
        if (tiempoDeDuracionEnIntervalosDeActualizacion <= 0){
            activo = false;
        }
    }

    public void eliminarEfecto() {
        nivel.despertarEnemigos();
    }

    public void aplicarEfecto() {
        nivel.dormirEnemigos();
    }
}
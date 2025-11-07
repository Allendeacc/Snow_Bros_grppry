package Efectos;

import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;

public class EfectoDetenerEnemigos extends Efecto{

    private Nivel nivel;

    public EfectoDetenerEnemigos(Nivel nivel){
        this.nivel = nivel;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * 3;
    }

    public void eliminarEfecto() {
        nivel.reanudarHiloEnemigos();
    }

    public void aplicarEfecto() {
        nivel.detenerHiloEnemigos();
    }

    public EfectoDetenerEnemigos getEfectoDetenerEnemigos(){
        return this;
    }
}

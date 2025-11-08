package Efectos;

import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;

public class EfectoDetenerEnemigos extends Efecto{

    private Nivel nivel;

    public EfectoDetenerEnemigos(Nivel nivel){
        this.nivel = nivel;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * ConstantesJuego.TIEMPO_ESTANDAR_POCION;
        ID = '3';
    }

    public void eliminarEfecto() {
        nivel.reanudarHiloEnemigos();
    }

    public void aplicarEfecto() {
        nivel.detenerHiloEnemigos();
    }

}

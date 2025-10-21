package Efectos;

import Juego.Nivel.Nivel;

public class EfectoDetenerEnemigos extends Efecto{

    private Nivel nivel;

    public EfectoDetenerEnemigos(Nivel nivel){
        this.nivel = nivel;
    }

    @Override
    public void eliminarEfecto() {
        nivel.renaudarHiloEnemigos();
    }

    @Override
    public void aplicarEfecto() {
        nivel.detenerHiloEnemigos();
    }

    
    
}

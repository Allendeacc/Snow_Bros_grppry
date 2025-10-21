package Efectos;

import Entidades.Bro.Bro;
import Juego.Nivel.Nivel;

public class EfectoDetenerEnemigos extends Efecto{

    private Nivel nivel;

    public EfectoVelocidad(Bro bro){
        sujetoAfectado = bro;
    }

    @Override
    public void eliminarEfecto() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarEfecto'");
    }

    @Override
    public void aplicarEfecto() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'aplicarEfecto'");
    }

    
    
}

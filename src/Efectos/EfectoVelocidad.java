package Efectos;

import Entidades.Bro.Bro;

public class EfectoVelocidad extends Efecto{

    private Bro sujetoAfectado;

    public EfectoVelocidad(Bro bro){
        sujetoAfectado = bro;
    }

    @Override
    public void eliminarEfecto() {
        sujetoAfectado.resetarVelocidad();
    }

    @Override
    public void aplicarEfecto() {
        sujetoAfectado.alterarVelocidad(10);
    }

    
}

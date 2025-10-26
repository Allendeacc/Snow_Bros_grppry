package Efectos;

import Entidades.Bro.Bro;

public class EfectoVelocidad extends Efecto{

    private Bro sujetoAfectado;

    public EfectoVelocidad(Bro bro){
        sujetoAfectado = bro;
        tiempoDeDuracionEnMilisegundos = 100;
    }

    public void eliminarEfecto() {
        sujetoAfectado.resetarVelocidad();
    }

    public void aplicarEfecto() {
        sujetoAfectado.alterarVelocidad(4,0);
    }

    
}

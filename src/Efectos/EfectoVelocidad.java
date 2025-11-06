package Efectos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class EfectoVelocidad extends Efecto{

    private Bro sujetoAfectado;

    public EfectoVelocidad(Bro bro){
        sujetoAfectado = bro;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * 5;
    }

    public void eliminarEfecto() {
        sujetoAfectado.resetarVelocidad();
    }

    public void aplicarEfecto() {
        sujetoAfectado.alterarVelocidad(4,0);
    }

    
}

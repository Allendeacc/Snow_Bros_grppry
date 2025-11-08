package Efectos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EfectoVelocidad extends Efecto{

    private Bro sujetoAfectado;

    public EfectoVelocidad(Bro bro){
        sujetoAfectado = bro;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * ConstantesJuego.TIEMPO_ESTANDAR_POCION;
        ID = '1';
    }

    public void eliminarEfecto() {
        sujetoAfectado.resetarVelocidad();
    }

    public void aplicarEfecto() {
        sujetoAfectado.alterarVelocidad(4,0);
    }

    public EfectoVelocidad getEfectoVelocidad(){
        return this;
    }
}

package Efectos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EfectoMasDanio extends Efecto {

    private Bro sujetoAfectado;

    public EfectoMasDanio(Bro bro){
        sujetoAfectado = bro;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * ConstantesJuego.TIEMPO_ESTANDAR_POCION;
    }

    public void eliminarEfecto() {
        sujetoAfectado.resetearDanio();
    }

    public void aplicarEfecto() {
        sujetoAfectado.alterarDanio(3);
    }

    public EfectoMasDanio getEfectoMasDanio(){
        return this;
    }
}
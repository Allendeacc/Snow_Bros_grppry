package Efectos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EfectoMasDanio extends Efecto {

    private final Bro sujetoAfectado;

    public EfectoMasDanio(Bro bro){
        sujetoAfectado = bro;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * ConstantesJuego.TIEMPO_ESTANDAR_POCION;
        ID = '2';
    }
    
    @Override
    public void eliminarEfecto() {
        sujetoAfectado.resetearDanio();
    }
    
    @Override
    public void aplicarEfecto() {
        sujetoAfectado.alterarDanio(3);
    }

    public EfectoMasDanio getEfectoMasDanio(){
        return this;
    }
}
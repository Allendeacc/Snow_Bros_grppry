package Efectos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class EfectoMasDanio extends Efecto {

    private Bro sujetoAfectado;

    public EfectoMasDanio(Bro bro){
        sujetoAfectado = bro;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * 4;
    }

    public void eliminarEfecto() {
        sujetoAfectado.resetearDanio();
    }

    public void aplicarEfecto() {
        sujetoAfectado.alterarDanio(2);
    }
    
}
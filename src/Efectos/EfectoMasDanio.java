package Efectos;

import Entidades.Bro.Bro;

public class EfectoMasDanio extends Efecto {

    private Bro sujetoAfectado;

    public EfectoMasDanio(Bro bro){
        sujetoAfectado = bro;
    }

    @Override
    public void eliminarEfecto() {
        sujetoAfectado.resetearDanio();
    }

    @Override
    public void aplicarEfecto() {
        sujetoAfectado.alterarDanio(10);
    }
    
}
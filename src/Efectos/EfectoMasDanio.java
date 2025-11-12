package Efectos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EfectoMasDanio extends Efecto {

    private final Bro sujetoAfectado;

    public EfectoMasDanio(Bro bro){
        sujetoAfectado = bro;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * ConstantesJuego.TIEMPO_ESTANDAR_POCION;
    }

    public void decrementarTiempo(){
        if (!activo) return;

        tiempoDeDuracionEnIntervalosDeActualizacion--;
        if (tiempoDeDuracionEnIntervalosDeActualizacion <= 0){
            activo = false;
        }
    }
    
    public void eliminarEfecto() {
        sujetoAfectado.resetearDanio();
    }
    
    public void aplicarEfecto() {
        sujetoAfectado.alterarDanio(3);
    }
}


package Efectos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EfectoVelocidad extends Efecto{

    private final Bro sujetoAfectado;

    public EfectoVelocidad(Bro bro){
        sujetoAfectado = bro;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * ConstantesJuego.TIEMPO_ESTANDAR_POCION;
    }

    @Override
    public void decrementarTiempo(){
        tiempoDeDuracionEnIntervalosDeActualizacion--;
        if (tiempoDeDuracionEnIntervalosDeActualizacion <= 0){
            hiloEfectosPowerUps.eliminarEfectoVelocidad();
        }
    }
    
    @Override
    public void eliminarEfecto() {
        int velocidadIAntigua = sujetoAfectado.getVelocidadAntigua().getFirst();
        if (velocidadIAntigua != sujetoAfectado.getVelocidadBaseX()){
            sujetoAfectado.getVelocidadAntigua().setFirst(velocidadIAntigua - 4);
        }
        
        if(!sujetoAfectado.seResbala()){
            sujetoAfectado.setVelocidad(sujetoAfectado.getVelocidadAntigua().getFirst(), 0);
        }
    }
    
    @Override
    public void aplicarEfecto() {
        sujetoAfectado.alterarVelocidad(4,0);
    }

    public EfectoVelocidad getEfectoVelocidad(){
        return this;
    }
}

package Efectos;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EfectoVelocidad extends Efecto{

    private final Bro sujetoAfectado;

    public EfectoVelocidad(Bro bro){
        super();
        sujetoAfectado = bro;
        tiempoDeDuracionEnIntervalosDeActualizacion = ConstantesVista.FPS * ConstantesJuego.TIEMPO_ESTANDAR_POCION;
    }
    
    @Override
    public void decrementarTiempo(){
        if (!activo) return;
        tiempoDeDuracionEnIntervalosDeActualizacion--;
        if (tiempoDeDuracionEnIntervalosDeActualizacion <= 0){
            activo = false;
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
}

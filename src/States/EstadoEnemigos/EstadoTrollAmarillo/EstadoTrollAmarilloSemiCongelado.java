package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.TrollAmarillo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoTrollAmarilloSemiCongelado extends EstadoTrollAmarillo {

    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1.5; 

    public EstadoTrollAmarilloSemiCongelado(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    @Override
    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO && trollAmarillo.getNivelDeCongelamiento() > 0 && trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            trollAmarillo.descongelarse();
        }
        else{
            cambiarEstado();
        }
        trollAmarillo.getObserver().actualizar();
    }

    private void cambiarEstado() {
        if(trollAmarillo.getNivelDeCongelamiento() == 0){
            trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
        }
        else if(trollAmarillo.getNivelDeCongelamiento() == ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            trollAmarillo.setEstado(new EstadoTrollAmarilloCongelado(trollAmarillo));
        }
    }

    @Override
    public String getClaveState() {
        return "semi-frozen" + (trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX ? "1" : "2");
    }
}

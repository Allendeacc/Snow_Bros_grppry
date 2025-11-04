package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Enemigos.EnemigoCongelable;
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
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO && ((EnemigoCongelable)trollAmarillo).getNivelDeCongelamiento() > 0){
            trollAmarillo.descongelarse();
        }
        trollAmarillo.getObserver().actualizar();
    }

    @Override
    public void actualizarEstado() {
        // TODO Auto-generated method stub
    }

    @Override
    public String getClaveState() {
        return "semi-frozen" + (trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX ? "1" : "2");
    }
}

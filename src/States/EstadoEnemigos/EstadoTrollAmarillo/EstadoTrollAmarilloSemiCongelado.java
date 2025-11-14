package States.EstadoEnemigos.EstadoTrollAmarillo;

import Entidades.Bro.Bro;
import Entidades.Enemigos.TrollAmarillo;
import Entidades.Obstaculos.Escalera;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoTrollAmarilloSemiCongelado extends EstadoTrollAmarillo {

    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1.5; 

    public EstadoTrollAmarilloSemiCongelado(TrollAmarillo trollAmarillo){
        super(trollAmarillo);
    }

    public void accionar() {
        trollAmarillo.getSkin().setTexturas("congelado"+(trollAmarillo.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX/2 ? "1" : "2")+"_"+(trollAmarillo.getDireccion()=='r' ? "right" : "left")+".png");
        
        contadorAcciones++;
        
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }

    public void actualizarEstado() {
        if(trollAmarillo.getNivelDeCongelamiento() > 0){
            trollAmarillo.descongelarse();
        }
        else{
            trollAmarillo.setEstado(new EstadoTrollAmarilloEstatico(trollAmarillo));
            trollAmarillo.resetarVelocidad();
        }
    }
    
    public void visitEscalera(Escalera escalera){}

    public void visitBro(Bro bro){}

    public void dormirse(){}
}

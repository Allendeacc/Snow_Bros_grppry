package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.Bro.Bro;
import Entidades.Enemigos.DemonioRojo;
import Entidades.Obstaculos.Escalera;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoDemonioSemiCongelado extends EstadoDemonioRojo{

    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1.5;
    
    public EstadoDemonioSemiCongelado(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        demonio.getSkin().setTexturas("congelado"+(demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX/2 ? "1" : "2")+"_"+(demonio.getDireccion()=='r' ? "right" : "left")+".png");
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO){
            actualizarEstado();
        }
    }

    public void actualizarEstado() {
        if(demonio.getNivelDeCongelamiento() > 0){
            demonio.descongelarse();
        }
        else{
            demonio.setEstado(new EstadoDemonioRojoEstatico(demonio));
            demonio.resetarVelocidad();
        }
    }

    public void visitEscalera(Escalera escalera){}

    public void visitBro(Bro bro){}

    public void dormirse(){}
}

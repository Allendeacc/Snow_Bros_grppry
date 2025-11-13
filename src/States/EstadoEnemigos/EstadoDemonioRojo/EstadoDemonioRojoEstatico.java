package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;

public class EstadoDemonioRojoEstatico extends EstadoDemonioRojo {
    
    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoDemonioRojoEstatico( DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        demonio.getSkin().setTexturas("static_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");

        contadorAcciones++;
        
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO) {
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        if(!demonio.getEstadoInterrumpido()){
            demonio.setEstado(new EstadoDemonioRojoCaminando(demonio));
        }
        else {
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
    }
}

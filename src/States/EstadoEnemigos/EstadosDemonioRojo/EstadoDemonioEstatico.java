package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;

public class EstadoDemonioEstatico extends EstadosDemonio {
    
    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoDemonioEstatico( DemonioRojo demonio){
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
            demonio.setEstado(new EstadoDemonioCaminando(demonio));
        }
        else {
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
    }
}

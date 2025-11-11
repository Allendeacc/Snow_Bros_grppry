package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;

public class EstadoDemonioQuieto extends EstadoDemonio{
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    public EstadoDemonioQuieto(DemonioRojo demonioRojo){
        super(demonioRojo);
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        if(contadorAcciones==1){
            demonio.getSkin().setTexturas("static_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");
        }

        actualizarEstado();
       
    }

    public void actualizarEstado() {
        if(contadorAcciones==INTERVALO_CAMBIO_ESTADO){
            demonio.setEstado(new EstadoDemonioEstatico(demonio));
        }
    }
    
}

package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;

public class EstadoDemonioEstatico extends EstadosDemonio {
    
    private int contadorAcciones;
    private DemonioRojo demonio;
    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*0.6;

    public EstadoDemonioEstatico( DemonioRojo demonio){
        this.demonio= demonio;//harcode desp generalizar TODO
        contadorAcciones=0;
    }

    public void accionar() {
        System.out.println("estatico sinentrar");
        contadorAcciones++;
        //demonio.setTocandoPiso(false);
        if (contadorAcciones >= INTERVALO_CAMBIO_ESTADO && demonio.getTocandoPiso() && !demonio.getEstadoInterrumpido()) {
            
            demonio.setEstado(new EstadoDemonioCaminando(demonio));
        }
        else if(!demonio.getTocandoPiso()){
                demonio.setEstado(new EstadoDemonioCayendo(demonio));
            }
    }

    public String getClaveState() {
        return "static";
    }
    
}

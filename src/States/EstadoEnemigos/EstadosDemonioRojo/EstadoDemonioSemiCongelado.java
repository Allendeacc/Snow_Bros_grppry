package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoDemonioSemiCongelado extends EstadosDemonio{
    private static final double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*1.5; 
    private int contadorAcciones;
    private DemonioRojo demonio;
    public EstadoDemonioSemiCongelado(DemonioRojo demonio){
        this.demonio=demonio;
    }

    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO && demonio.getNivelDeCongelamiento() > 0){
            demonio.descongelarse();
        }
        demonio.getObserver().actualizar();
    }

    // public void descongelarse(){
    //     demonio.setNivelDeCongelamiento(demonio.getNivelDeCongelamiento()-1);
    //     if(demonio.getNivelDeCongelamiento() == 0){
    //         demonio.setEstadoInterrumpido(false);//todo
    //         demonio.setEstado(new EstadoDemonioEstatico(demonio));
    //     } else{
    //         demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
    //     }
    //     //observer.actualizar();
    // }

    public String getClaveState() {
        return "semi-frozen" + (demonio.getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX ? "1" : "2");
    }
}

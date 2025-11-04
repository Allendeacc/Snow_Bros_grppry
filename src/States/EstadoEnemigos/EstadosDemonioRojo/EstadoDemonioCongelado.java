package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;
import Juego.Nivel.ConstanteEntidades;

public class EstadoDemonioCongelado extends EstadosDemonio{ 
    
    private int contadorAcciones;
    private DemonioRojo demonio;
    private static double INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3;
    
    public EstadoDemonioCongelado(DemonioRojo demonio){
        this.demonio=demonio;
        demonio.setNivelDeCongelamiento(100);
    }

    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones >= INTERVALO_CAMBIO_ESTADO && demonio.getVelocidad().getFirst() == 0){//==0 aporq cuando se congela queda en 0
            demonio.descongelarse();
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        } 
        else if (demonio.getVelocidad().getFirst() == ConstanteEntidades.VELOCIDAD_BOLA_NIEVE_X){// El enemigo se esta moviendo
            moverse();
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

    public void moverse() {
        if(demonio.getTocandoPiso()){
            switch(demonio.getDireccion()) {
                case 'r':{
                    moverADere();
                    break;
                }
                case 'l':{
                    moverAIzq();
                    break;
                }
            }
        } 
        else if(!demonio.getTocandoPiso()){
            demonio.setEstado(new EstadoDemonioCayendo(demonio));
        }
    }

    public void moverAIzq(){
        demonio.getPosition().setFirst(demonio.getPosition().getFirst()-demonio.getVelocidad().getFirst());
    }

    public void moverADere(){
        demonio.getPosition().setFirst(demonio.getPosition().getFirst()+demonio.getVelocidad().getFirst());
    }

    public String getClaveState() {
        return "frozen";
    }
}

package States.EstadoEnemigos.EstadosDemonioRojo;
import java.util.random.RandomGenerator;

import Entidades.Enemigos.DemonioRojo;
import Grafica.ConstantesVista;

public class EstadoDemonioCaminando extends EstadosDemonio {
    private int contadorAcciones;
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*3; //Simula 2 segundos 
    private DemonioRojo demonio;

    public EstadoDemonioCaminando(DemonioRojo demonio){
        this.demonio= demonio;
        contadorAcciones=0;
    }

    public void accionar() {
        contadorAcciones++;
        System.out.println("caminando");
        //demonio.setTocandoPiso(false);
        //demonio.aplicarGravedad();
        if(contadorAcciones==1){
            elegirDireccion();// definir direccion
        }
        else{
            if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && demonio.getTocandoPiso() && !demonio.getEstadoInterrumpido()) {   
                moverse();
            }
            else{
                demonio.actualizarEstado();
            }
        }

        demonio.getObserver().actualizar();
    }

    public void elegirDireccion(){
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroRandom) {
            case 0: demonio.setDireccion('r'); break;
            case 1: demonio.setDireccion('l'); break;
        }
    }

    public void moverse() {
        if(demonio.getTocandoPiso() && demonio.getNivelDeCongelamiento()==0){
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
        demonio.getObserver().actualizar();
    }

    public void moverAIzq(){
        demonio.getPosition().setFirst(demonio.getPosition().getFirst()-demonio.getVelocidad().getFirst());
    }

    public void moverADere(){
        demonio.getPosition().setFirst(demonio.getPosition().getFirst()+demonio.getVelocidad().getFirst());
    }

    public String getClaveState() {
        //esto se va, pero es pa q funque
        return "walking";
    }
    
}


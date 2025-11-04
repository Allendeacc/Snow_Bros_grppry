package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;
import Grafica.ConstantesVista;

public class EstadoCalabazaCaminando extends EstadoCalabaza{
    private static final int INTERVALO_CAMBIO_ESTADO = ConstantesVista.FPS*2;

    public EstadoCalabazaCaminando(Calabaza calabaza){
        super(calabaza);
    }
    
    @Override
    public void accionar(){
        contadorAcciones++;
        if(contadorAcciones==1){
            calabaza.elegirDireccion();
        }
        if (contadorAcciones <= INTERVALO_CAMBIO_ESTADO && calabaza.getTocandoPiso() && !calabaza.getEstadoInterrumpido()){
            switch(calabaza.getDireccion()){
                case 'l' -> {calabaza.getPosition().setFirst(calabaza.getPosition().getFirst() - calabaza.getVelocidad().getFirst());}
                case 'r' -> {calabaza.getPosition().setFirst(calabaza.getPosition().getFirst() + calabaza.getVelocidad().getFirst());}
            }
        }
        else {
            actualizarEstado();
        }
    }
    
    @Override
    public String getClaveState() {
        return "walking";
    }
    
    @Override
    public void actualizarEstado(){
        if(!calabaza.getEstadoInterrumpido() && calabaza.getTocandoPiso()){
            calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        }
        else if(calabaza.getEstadoInterrumpido()){
            calabaza.setEstado(new EstadoCalabazaAturdido(calabaza));
        }
        else if(!calabaza.getTocandoPiso()){
            calabaza.setEstado(new EstadoCalabazaCayendo(calabaza));
        }
    }
}

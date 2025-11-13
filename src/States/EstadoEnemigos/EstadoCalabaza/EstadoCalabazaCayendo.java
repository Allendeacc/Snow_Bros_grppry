package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;

public class EstadoCalabazaCayendo extends EstadoCalabaza{
    public EstadoCalabazaCayendo(Calabaza calabaza){
        super(calabaza);
    }
    
    public void accionar() {
        calabaza.getSkin().setTexturas("falling_"+(calabaza.getDireccion() == 'r' ? "right" : "left")+".png");
        
        if (calabaza.isTocandoPiso()){
            actualizarEstado();
        }
    }
    
    public void actualizarEstado(){
        if(!calabaza.getEstadoInterrumpido()){
            calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        }
        else {
            calabaza.setEstado(new EstadoCalabazaAturdido(calabaza));
        }
    }
}

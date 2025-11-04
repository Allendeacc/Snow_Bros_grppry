package States.EstadoEnemigos.EstadoCalabaza;

import Entidades.Enemigos.Calabaza;

public class EstadoCalabazaCayendo extends EstadoCalabaza{
    public EstadoCalabazaCayendo(Calabaza calabaza){
        super(calabaza);
    }
    
    @Override
    public void accionar() {
        if (calabaza.getTocandoPiso()){
            actualizarEstado();
        }
    }
    
    @Override
    public void actualizarEstado(){
        if(!calabaza.getEstadoInterrumpido()){
            calabaza.setEstado(new EstadoCalabazaEstatico(calabaza));
        }
        else {
            calabaza.setEstado(new EstadoCalabazaAturdido(calabaza));
        }
    }
    
    @Override
    public String getClaveState() {
        return "falling";
    }
}

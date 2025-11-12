package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Entidades.Obstaculos.Escalera;

public class EstadoDemonioRojoEscalando extends EstadoDemonioRojo{

    public EstadoDemonioRojoEscalando(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar(){
        if(demonio.isTocandoEscalera() && !demonio.getEstadoInterrumpido()){
            subirEscalera();
        }
        else {
            actualizarEstado();
        }
    }

    private void subirEscalera(){
        demonio.getVelocidad().setSecond(2);
        demonio.getPosition().setSecond(demonio.getPosition().getSecond()+ demonio.getVelocidad().getSecond());

    }


    public void actualizarEstado(){
        if(demonio.isTocandoPiso()){
            demonio.setTocandoEscalera(false);
            demonio.setEstado(new EstadoDemonioRojoEstatico(demonio));
        }
    }

    @Override
    public void visitEscalera(Escalera escalera) {
        demonio.setTocandoEscalera(true);

    }

}

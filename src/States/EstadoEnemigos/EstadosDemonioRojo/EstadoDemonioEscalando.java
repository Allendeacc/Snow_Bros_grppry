package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Entidades.Obstaculos.Escalera;

public class EstadoDemonioEscalando extends EstadoDemonio{

    public EstadoDemonioEscalando(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar(){
        if(demonio.getTocandoEscalera() && !demonio.getEstadoInterrumpido()){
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
        if(demonio.getTocandoPiso()){
            demonio.setTocandoEscalera(false);
            demonio.setEstado(new EstadoDemonioEstatico(demonio));
        }
    }

    @Override
    public void visitEscalera(Escalera escalera) {
        demonio.setTocandoEscalera(true);

    }

}

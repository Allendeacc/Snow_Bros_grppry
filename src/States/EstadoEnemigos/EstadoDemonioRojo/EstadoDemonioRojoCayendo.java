package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Entidades.Obstaculos.Escalera;

public class EstadoDemonioRojoCayendo extends EstadoDemonioRojo {

    public EstadoDemonioRojoCayendo(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        demonio.getSkin().setTexturas("falling_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");

        if (demonio.isTocandoPiso()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        demonio.getSkin().setTexturas("static_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");
        
        if(!demonio.getEstadoInterrumpido()){
            demonio.setEstado(new EstadoDemonioRojoEstatico(demonio));
        }
        else {
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
    }

    @Override
    public void visitEscalera(Escalera escalera) {}
}
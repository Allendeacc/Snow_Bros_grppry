package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;
import Entidades.Obstaculos.Escalera;

public class EstadoDemonioCayendo extends EstadoDemonio {

    public EstadoDemonioCayendo(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        demonio.getSkin().setTexturas("falling_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");
        if (demonio.getTocandoPiso()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        demonio.getSkin().setTexturas("static_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");
        if(!demonio.getEstadoInterrumpido()){
            demonio.setEstado(new EstadoDemonioEstatico(demonio));
        }
        else {
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
    }

    @Override
    public void visitEscalera(Escalera escalera) {}
}
package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Enemigos.DemonioRojo;

public class EstadoDemonioCayendo extends EstadosDemonio {

    public EstadoDemonioCayendo(DemonioRojo demonio){
        super(demonio);
    }

    public void accionar() {
        if (demonio.getTocandoPiso()){
            actualizarEstado();
        }
    }

    public void actualizarEstado(){
        demonio.getSkin().setTexturas("falling_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");
        if(!demonio.getEstadoInterrumpido()){
            demonio.setEstado(new EstadoDemonioEstatico(demonio));
        }
        else {
            demonio.setEstado(new EstadoDemonioSemiCongelado(demonio));
        }
    }
}
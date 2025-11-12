package States.EstadoEnemigos.EstadosDemonioRojo;

import Entidades.Bro.Bro;
import Entidades.Enemigos.DemonioRojo;
import Entidades.Obstaculos.Escalera;

public class EstadoDemonioQuieto extends EstadoDemonio{
    public EstadoDemonioQuieto(DemonioRojo demonio){
        super(demonio);
        demonio.getSkin().setTexturas("static_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");
    }

    @Override
    public void accionar() {}

    @Override
    public void actualizarEstado() {
        demonio.setEstado(new EstadoDemonioEstatico(demonio));
    }

    @Override
    public void visitBro(Bro bro) {}

    @Override
    public void visitEscalera(Escalera escalera) {}
}

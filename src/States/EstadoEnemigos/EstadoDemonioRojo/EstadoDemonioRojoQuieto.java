package States.EstadoEnemigos.EstadoDemonioRojo;

import Entidades.Bro.Bro;
import Entidades.Enemigos.DemonioRojo;
import Entidades.Obstaculos.Escalera;

public class EstadoDemonioRojoQuieto extends EstadoDemonioRojo{
    public EstadoDemonioRojoQuieto(DemonioRojo demonio){
        super(demonio);
        demonio.getSkin().setTexturas("static_"+(demonio.getDireccion() == 'r'? "right" : "left")+".png");
    }

    @Override
    public void accionar() {}

    @Override
    public void actualizarEstado() {
        demonio.setEstado(new EstadoDemonioRojoEstatico(demonio));
    }

    @Override
    public void visitBro(Bro bro) {}

    @Override
    public void visitEscalera(Escalera escalera) {}
}

package States.EstadoProyectil.EstadoLlamarada;

import Entidades.Bro.Bro;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Entidades.Plataformas.PlataformaQuebradiza;
import Entidades.Proyectiles.Llamarada;
import Grafica.ConstantesVista;

public class EstadoLlamaradaMuriendo extends EstadoLlamarada{
    private int contadorAcciones;
    
    public EstadoLlamaradaMuriendo(Llamarada llamarada) {
        super(llamarada);
        contadorAcciones=0;
    }

    @Override
    public void accionar() {
        llamarada.getSkin().setTexturas("dying.png");

        contadorAcciones++;

        if (contadorAcciones>=ConstantesVista.FPS/4){
            llamarada.eliminarse();
        }
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}

    @Override
    public void visitBro(Bro bro) {}

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){}

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){}

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){}

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){}

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){}

    @Override
    public void visitPared(Pared pared){}

    @Override
    public void visitTrampa(Trampa trampa){}
    
}

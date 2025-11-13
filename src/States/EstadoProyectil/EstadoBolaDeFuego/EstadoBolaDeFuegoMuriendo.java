package States.EstadoProyectil.EstadoBolaDeFuego;

import Entidades.Bro.Bro;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Entidades.Plataformas.PlataformaQuebradiza;
import Entidades.Proyectiles.BolaDeFuego;
import Grafica.ConstantesVista;

public class EstadoBolaDeFuegoMuriendo extends EstadoBolaDeFuego{
    private int contadorAcciones;
    
    public EstadoBolaDeFuegoMuriendo(BolaDeFuego bolaDeFuego) {
        super(bolaDeFuego);
        contadorAcciones=0;
    }

    @Override
    public void accionar() {
        bolaDeFuego.getSkin().setTexturas("dying.png");

        contadorAcciones++;

        if (contadorAcciones>=ConstantesVista.FPS/4){
            bolaDeFuego.eliminarse();
        }
        
        bolaDeFuego.getObserver().actualizar();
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

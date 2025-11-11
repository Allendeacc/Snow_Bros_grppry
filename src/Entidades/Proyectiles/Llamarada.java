package Entidades.Proyectiles;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoProyectil.EstadoLlamarada.*;
import Visitor.MovibleColisionante;

public class Llamarada extends Proyectil {
    private EstadoLlamarada estadoActual;

    public Llamarada(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel, direccion);
        estadoActual = new EstadoLlamaradaDesplazandose(this);
    }

    public void accionar(){
        estadoActual.accionar();
        observer.actualizar();
    }

    public void aplicarGravedad() {}
    
    public void eliminarse(){
        nivel.eliminarEntidad(this);
        nivel.eliminarMovibleColisionante(this);
        observer.eliminarse();
    }

    @Override
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){
        estadoActual.visitBolaDeNieve(bolaDeNieve);
    }

    @Override
    public void visitBro(Bro bro){
        estadoActual.visitBro(bro);
    }

    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        estadoActual.visitEnemigoCongelable(enemigo);
    }

    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){
        estadoActual.visitEnemigoNoCongelable(enemigo);
    }
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica){
        estadoActual.visitPlataformaEstatica(plataformaEstatica);
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil){
        estadoActual.visitPlataformaMovil(plataformaMovil);
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza){
        estadoActual.visitPlataformaQuebradiza(plataformaQuebradiza);
    }

    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo){
        estadoActual.visitSueloResbaladizo(sueloResbaladizo);
    }

    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        estadoActual.visitParedDestructible(paredDestructible);
    }

    @Override
    public void visitPared(Pared pared){
        estadoActual.visitPared(pared);
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){
        estadoActual.visitPowerUp(powerUp);
    }

    @Override
    public void visitTrampa(Trampa trampa){
        estadoActual.visitTrampa(trampa);
    }

    @Override
    public void visitEscalera(Escalera escalera){
        estadoActual.visitEscalera(escalera);
    }

    @Override
    public void visitProyectil(Proyectil proyectil){
        estadoActual.visitProyectil(proyectil);
    }

    public void accept(MovibleColisionante colisionante){
        colisionante.visitProyectil(this);
    }

    public void setEstado(EstadoLlamarada estadoLlamarada){
        estadoActual = estadoLlamarada;
    }
}

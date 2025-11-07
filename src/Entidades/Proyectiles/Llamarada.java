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

    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}
    
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){
        if(!estadoInterrumpido){
            bro.restarVida();
            estadoActual = new EstadoLlamaradaMuriendo(this);
        }
    }

    public void visitTrampa(Trampa trampa) {
        estadoActual = new EstadoLlamaradaMuriendo(this);
    }

    public void visitParedDestructible(ParedDestructible plataforma){
        estadoActual = new EstadoLlamaradaMuriendo(this);
    }

    public void visitEscalera(Escalera escalera){}

    public void visitPared(Pared pared){
        estadoActual = new EstadoLlamaradaMuriendo(this);
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataforma) {
        estadoActual = new EstadoLlamaradaMuriendo(this);
        nivel.eliminarEntidad(plataforma);
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataforma) {
        estadoActual = new EstadoLlamaradaMuriendo(this);
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataforma) {
        estadoActual = new EstadoLlamaradaMuriendo(this);
    }

    public void visitProyectil(Proyectil proyectil) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        estadoActual = new EstadoLlamaradaMuriendo(this);
    }

    public void accept(MovibleColisionante colisionante){
        colisionante.visitProyectil(this);
    }

    public void setEstado(EstadoLlamarada estadoLlamarada){
        estadoActual = estadoLlamarada;
    }
}

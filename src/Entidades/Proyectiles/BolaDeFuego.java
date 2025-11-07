package Entidades.Proyectiles;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Skin;
import Juego.Nivel.Nivel;
import States.EstadoProyectil.EstadoBolaDeFuego.*;
import Visitor.MovibleColisionante;

public class BolaDeFuego extends Proyectil{
    private EstadoBolaDeFuego estadoActual;

    public BolaDeFuego(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x,y,skin,nivel,direccion);
        estadoActual = new EstadoBolaDeFuegoDesplazandose(this);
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
            estadoActual = new EstadoBolaDeFuegoMuriendo(this);
        }
    }

    public void visitTrampa(Trampa trampa) {
        estadoActual = new EstadoBolaDeFuegoMuriendo(this);
    }

    public void visitParedDestructible(ParedDestructible plataforma){
        estadoActual = new EstadoBolaDeFuegoMuriendo(this);
    }

    public void visitEscalera(Escalera escalera){}

    public void visitPared(Pared pared){
        estadoActual = new EstadoBolaDeFuegoMuriendo(this);
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataforma) {
        estadoActual = new EstadoBolaDeFuegoMuriendo(this);
        nivel.eliminarEntidad(plataforma);
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataforma) {
        estadoActual = new EstadoBolaDeFuegoMuriendo(this);
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataforma) {
        estadoActual = new EstadoBolaDeFuegoMuriendo(this);
    }

    public void visitProyectil(Proyectil proyectil) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        estadoActual = new EstadoBolaDeFuegoMuriendo(this);
    }

    public void accept(MovibleColisionante colisionante){
        colisionante.visitProyectil(this);
    }

    public void setEstado(EstadoBolaDeFuego estadoBolaDeFuego){
        estadoActual = estadoBolaDeFuego;
    }
}


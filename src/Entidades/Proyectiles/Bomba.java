package Entidades.Proyectiles;

import java.util.random.RandomGenerator;

import Entidades.Skin;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Enemigos.*;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import States.EstadoProyectil.EstadoBomba.*;
import Visitor.MovibleColisionante;

public class Bomba extends Proyectil{
    protected EstadoBomba estadoActual;
    protected int actualizacionesDelMovimiento;
    protected int alturaMaxima;
    protected boolean subiendo;

    public Bomba(int x, int y, Skin skin, Nivel nivel,char direccion){
        super(x,y,skin,nivel,direccion);
        setVelocidad(2, 3);

        alturaMaxima = y + ConstantesVista.TAMANIO_TILES*2;
        subiendo = true;
        estadoActual = new EstadoBombaDesplazandose(this);
    }

    public void accionar(){
        estadoActual.accionar();
        observer.actualizar();
    }

    public void moverse(){
        nivel.chequearColisiones(this);
        int nuevaX = 0;
        int nuevaY;
        if (xyposition.getSecond()>=alturaMaxima){
            subiendo = false;
            velocidadActual.setSecond(1);
            velocidadActual.setFirst(4);
        }
        if (subiendo){
            nuevaY = xyposition.getSecond() + velocidadActual.getSecond();
        } else {
            nuevaY = xyposition.getSecond() - velocidadActual.getSecond();
        }
        nuevaX = xyposition.getFirst() + (direccion=='r'?velocidadActual.getFirst():-velocidadActual.getFirst()); 
                
        xyposition.setFirst(nuevaX);
        xyposition.setSecond(nuevaY);

        observer.actualizar();

        aplicarGravedad();
    }

    public void aplicarGravedad() {
        nivel.chequearColisiones(this); 
        observer.actualizar();
    }

    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}
    
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){}

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){
        if(!estadoInterrumpido){
            bro.restarVida();
            estadoActual = new EstadoBombaMuriendo(this);
        }
    }

    public void visitTrampa(Trampa trampa) {
        estadoActual = new EstadoBombaMuriendo(this);
    }

    public void visitParedDestructible(ParedDestructible plataforma){
        estadoActual = new EstadoBombaMuriendo(this);
    }

    public void visitEscalera(Escalera escalera){}

    public void visitPared(Pared pared){
        estadoActual = new EstadoBombaMuriendo(this);
    }

    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataforma) {
        estadoActual = new EstadoBombaMuriendo(this);
        nivel.eliminarEntidad(plataforma);
    }

    @Override
    public void visitPlataformaMovil(PlataformaMovil plataforma) {
        estadoActual = new EstadoBombaMuriendo(this);
    }

    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataforma) {
        estadoActual = new EstadoBombaMuriendo(this);
    }

    public void visitProyectil(Proyectil proyectil) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        estadoActual = new EstadoBombaMuriendo(this);
    }

    public void accept(MovibleColisionante colisionante){
        colisionante.visitProyectil(this);
    }

    public void setEstado(EstadoBomba estadoBomba){
        estadoActual = estadoBomba;
    }
}

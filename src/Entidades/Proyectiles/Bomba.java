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

    public void setEstado(EstadoBomba estadoBomba){
        estadoActual = estadoBomba;
    }
}

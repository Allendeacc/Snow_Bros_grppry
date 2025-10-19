package Entidades.Bro;

import Entidades.Entidad;
import Entidades.Enemigos.Enemigo;
import Entidades.Skin;
import Entidades.PowerUps.PowerUp;
import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Obstaculo;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.Trampa;
import Grafica.ConstantesTeclado;

import Juego.Jugador;
import Juego.Nivel;

import Utilities.Pair;

public class Bro extends Entidad implements Visitor.MovibleColisionante {

    protected Jugador jugador;

    private static final int DANIO_BASE = 1;
    private static final float VELOCIDAD_BASE = 3;

    protected int danio;
    protected char direccion;
    protected float velocidadActual;
    protected Pair<Integer,Integer> checkpoint;

    public Bro (int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel,new int[]{6,8});//checkear hitbox
        danio = DANIO_BASE;
        direccion = ConstantesTeclado.DERECHA;
        velocidadActual = VELOCIDAD_BASE;
    }

    public void agregarVida(){
        jugador.sumarVida();
    }

    public void restarVida(){
        jugador.restarVida();
        xyposition = checkpoint;
    }

    public void moverse(){
        
    }

    private void moverAIzq(){
        direccion = ConstantesTeclado.IZQUIERDA;
        xyposition.setFirst(xyposition.getFirst()-(int)velocidadActual);
        Observer.actualizar();
    }

    private void moverADere(){
        direccion = ConstantesTeclado.DERECHA;
        xyposition.setFirst(xyposition.getFirst()+(int)velocidadActual);
        Observer.actualizar();
    }

    private void saltar(){
        xyposition.setSecond(xyposition.getSecond()+(int)VELOCIDAD_BASE);
        Observer.actualizar();
    }

    private void bajar(){
        //TODO
    }

    public void invocar(){
        switch (direccion){
            case 'r': {nivel.getCreadorDeEntidad().createEntity('s',xyposition.getFirst()+6,xyposition.getSecond()+6); break;}
            case 'l': {nivel.getCreadorDeEntidad().createEntity('s',xyposition.getFirst()-6,xyposition.getSecond()+6); break;}
        }
    }//lo apropiado seria trabajar la invocacion de la bola de nieve usando la hitbox de bro?

    public float getVelocidad(){
        return velocidadActual;
    }

    public void setVelocidad(float velocidad){
        velocidadActual = velocidad;
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public void setDireccion(char direccion) {
        switch (direccion){
            case 'r':this.direccion = ConstantesTeclado.DERECHA;
            case 'l':this.direccion = ConstantesTeclado.IZQUIERDA;
        }
    }

    public void visitPowerUp(PowerUp powerUp){
        powerUp.aplicarEfecto();
    }

    public void visitEnemigo(Enemigo enemigo){
        jugador.restarVida();
        xyposition.setFirst(checkpoint.getFirst());
        xyposition.setSecond(checkpoint.getSecond());
    }

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){}

    public void visitTrampa(Trampa trampa){}

    public void visitParedDestructible(ParedDestructible plataforma){}

    public void visitEscalera(Escalera escalera){}

    public void visitPared(Pared pared){}

    public void accionar(){
        //TODO
    }

    /*

+ visitPlataforma(plataforma: Plataforma): void
+ visitProyectil(proyectil: Proyectil): void
+ moverse(velocidad : float): void
+ alterarDaño(d int): void
+ alterarVelocidad(int velo): void
+ resetarVelocidad(): void
+ resetearDaño(): void
+ agregarPuntaje(puntaje: int): void
+ setCheckpoint(x,y : int): void */
}
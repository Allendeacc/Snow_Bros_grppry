package Entidades.Bro;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Enemigos.Enemigo;
import Entidades.Entidad;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Trampa;
import Entidades.Plataformas.PlataformaEstatica;
import Entidades.Plataformas.PlataformaMovil;
import Entidades.Plataformas.PlataformaQuebradiza;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.Skin;
import Juego.Jugador;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public class Bro extends Entidad implements MovibleColisionante {

    protected Jugador jugador;

    private static final int DANIO_BASE = 1;
    private static final int VELOCIDAD_BASE_X = 2;

    private static char ultDir = 'r';

    protected int danio;
    protected Pair<Integer,Integer> velocidadActual;
    protected Pair<Integer,Integer> checkpoint;

    public Bro (int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);
        danio = DANIO_BASE;
        velocidadActual = new Pair<>(VELOCIDAD_BASE_X, 1);
        hitbox = new int[]{44, 48};
    }

    public void setJugadorActual(Jugador jugadorActual){
        jugador = jugadorActual;
    }

    public void agregarVida(){
        jugador.sumarVida();
    }

    public void restarVida(){
        xyposition = checkpoint.clonePair();
        observer.actualizar();
        jugador.restarVida();
        if (jugador.getVidas() == 0) eliminarse();
    }


    
    public void moverse(){
        nivel.chequearColisiones(this);
        switch (direccion){
            case 'r':{moverADere(); ultDir = 'r'; break;}
            case 'l':{moverAIzq(); ultDir = 'l'; break;}
            case 'u':{saltar(); break;}
            case 'd':{bajar(); break;}
        }
        //resetarVelocidad();
        observer.actualizar();
    }

    private void moverAIzq(){
        xyposition.setFirst(xyposition.getFirst()-velocidadActual.getFirst());
        xyposition.setSecond(xyposition.getSecond()-velocidadActual.getSecond());
        setEstado("walking");
    }

    private void moverADere(){
        xyposition.setFirst(xyposition.getFirst()+velocidadActual.getFirst());
        xyposition.setSecond(xyposition.getSecond()-velocidadActual.getSecond());
        setEstado("walking");
    }

    private void saltar(){
        xyposition.setSecond(xyposition.getSecond()+velocidadActual.getSecond());
        if(ultDir == 'r')    
            setEstado("jumping-r");
        else 
            setEstado("jumping-l");
    }

    private void bajar(){
        xyposition.setSecond(xyposition.getSecond()-velocidadActual.getSecond());
        if(ultDir == 'r')    
            setEstado("falling-r");
        else 
            setEstado("falling-l");
    }

    public void invocar(){
        switch (direccion){
            case 'r': {nivel.getCreadorDeEntidad().createEntity('s',xyposition.getFirst()+1,xyposition.getSecond()-3,direccion); break;}
            case 'l': {nivel.getCreadorDeEntidad().createEntity('s',xyposition.getFirst()-1,xyposition.getSecond()-3,direccion); break;}
        }
        setEstado("attacking");
        observer.actualizar();
    }



    public Pair<Integer,Integer> getVelocidad(){
        return velocidadActual;
    }

    public void setVelocidad(int vx, int vy){
        velocidadActual.setFirst(vx);
        velocidadActual.setSecond(vy);
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public void setDireccion(char direccion) {
        this.direccion = direccion;
    }

    public void visitPowerUp(PowerUp powerUp){
        powerUp.aplicarEfecto();
    }

    public void visitEnemigo(Enemigo enemigo){
        restarVida();
        System.out.println(jugador.getVidas());
        //xyposition.setFirst(checkpoint.getFirst());
        //xyposition.setSecond(checkpoint.getSecond());
    }

    public void visitBolaDeNieve(BolaDeNieve boladenieve){}

    public void visitBro(Bro bro){}

    public void visitTrampa(Trampa trampa){
        jugador.restarVida();
        xyposition.setFirst(checkpoint.getFirst());
        xyposition.setSecond(checkpoint.getSecond());
    }

    public void visitParedDestructible(ParedDestructible plataforma){}

    public void visitEscalera(Escalera escalera){
        escalera.visitBro(this);
    }

    public void visitPared(Pared pared) {
        //velocidadActual.setFirst(0);
        if (pared.getPosition().getFirst()>xyposition.getFirst()) 
            xyposition.setFirst(xyposition.getFirst()-1);
        else 
            xyposition.setFirst(xyposition.getFirst()+1);
    }


    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        plataformaMovil.accept(this);
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        if (plataformaEstatica.getPosition().getSecond()<=xyposition.getSecond()-hitbox[1]+1) 
            xyposition.setSecond(xyposition.getSecond()+1);
    }

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        plataformaQuebradiza.accept(this);
    }

    public void visitProyectil(Proyectil proyectil) {
        jugador.restarVida();
        xyposition.setFirst(checkpoint.getFirst());
        xyposition.setSecond(checkpoint.getSecond());
    }

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        //TODO
    }

    public void alterarDanio(int danio){
        this.danio += danio;
    }

    public void alterarVelocidad(int vx, int vy){
        int velocidadNuevaX = velocidadActual.getFirst()+vx;
        int velocidadNuevaY = velocidadActual.getSecond()+vy;
        velocidadActual.setFirst(velocidadNuevaX);
        velocidadActual.setSecond(velocidadNuevaY);
    }

    public void resetarVelocidad(){
        velocidadActual.setFirst(VELOCIDAD_BASE_X);
        velocidadActual.setSecond(1);
    }

    public void resetearDanio(){
        danio = DANIO_BASE;
    }

    public void agregarPuntaje(int puntaje){
        jugador.sumarPuntaje(puntaje);
    }

    public void setCheckpoint(Pair<Integer,Integer> nuevoCheckpointXY){
        checkpoint = nuevoCheckpointXY;
    }

    public void accept(MovibleColisionante colisionante){
        colisionante.visitBro(this);
    }

    public void accionar(){
        //TODO
    }
}
package Entidades.Bro;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Enemigos.*;
import Entidades.Entidad;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Jugador;
import Juego.Nivel.Nivel;
import States.EstadoBro.*;
import Utilities.Pair;
import Visitor.MovibleColisionante;
import java.util.HashSet;
import java.util.Set;

public class Bro extends Entidad implements MovibleColisionante {

    protected Jugador jugador;

    private boolean tocandoEscalera;
    private boolean colisionandoEnemigo;
    private boolean listoParaPatear;
    private boolean porResbalarse;
    private int framesDeInvunerabilidadRestantes;
    protected int danio;
    protected Pair<Integer,Integer> velocidadActual;
    protected Pair<Integer,Integer> velocidadAntigua;
    protected Pair<Integer,Integer> checkpoint;

    private EstadoBro estadoActual;

    private final Set<Character> teclasPresionadas;
    private final Set<Character> teclasUnicas;

    public Bro (int x, int y, Skin skin, Nivel nivel){
        super(x,y,skin,nivel);

        danio = ConstantesJuego.DANIO_BASE_BRO;
        velocidadActual = new Pair<>(ConstantesJuego.VELOCIDAD_BASE_X_BRO, ConstantesJuego.VELOCIDAD_BASE_Y_BRO);
        velocidadAntigua = new Pair<>(ConstantesJuego.VELOCIDAD_BASE_X_BRO,0);

        hitbox = new int[]{ConstantesVista.TAMANIO_TILES*2/3, ConstantesVista.TAMANIO_TILES-2};

        teclasPresionadas = new HashSet<>();
        teclasUnicas = new HashSet<>();
        checkpoint = xyposition.clonePair();

        estadoActual = new EstadoBroApareciendo(this);
        setearBanderasBooleanasBroFalsas();
    }

    public void accionar(){ 
        setearBanderasBooleanasBroFalsas();
        nivel.chequearColisiones(this);
        aplicarGravedad();

        if (getInvulnerable()){
            disminuirFramesDeInvulnerabilidadRestantes();
        }
        
        estadoActual.accionar();
        observer.actualizar();
        teclasUnicas.clear();
    }

    public void agregarVida(){
        jugador.sumarVida();
    }

    public void restarVida(){
        if (framesDeInvunerabilidadRestantes==0){
            setEstado(new EstadoBroMuriendo(this));
            estadoActual.accionar();
            observer.actualizar();
            jugador.restarVida();
        }
    }

    public Pair<Integer,Integer> getVelocidad(){
        return velocidadActual;
    }

    @Override
    public void visitPowerUp(PowerUp powerUp){
        estadoActual.visitPowerUp(powerUp);
    }
    
    @Override
    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo){
        enemigo.visitBro(this);
    }
    
    @Override
    public void visitEnemigoCongelable(EnemigoCongelable enemigo){
        enemigo.visitBro(this);
    }
    
    @Override
    public void visitBolaDeNieve(BolaDeNieve boladenieve){
        estadoActual.visitBolaDeNieve(boladenieve);
    }
    
    @Override
    public void visitBro(Bro bro){
        estadoActual.visitBro(bro);
    }
    
    @Override
    public void visitTrampa(Trampa trampa){
        estadoActual.visitTrampa(trampa);
    }
    
    @Override
    public void visitParedDestructible(ParedDestructible paredDestructible){
        estadoActual.visitParedDestructible(paredDestructible);
    }
    
    @Override
    public void visitEscalera(Escalera escalera){
        estadoActual.visitEscalera(escalera);
    }
    
    @Override
    public void visitPared(Pared pared) {
        estadoActual.visitPared(pared);
    }
    
    @Override
    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        estadoActual.visitPlataformaMovil(plataformaMovil);
    }
    
    @Override
    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        estadoActual.visitPlataformaEstatica(plataformaEstatica);
    }
    
    @Override
    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        estadoActual.visitPlataformaQuebradiza(plataformaQuebradiza);
    }
    
    @Override
    public void visitProyectil(Proyectil proyectil) {
        estadoActual.visitProyectil(proyectil);
    }
    
    @Override
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        estadoActual.visitSueloResbaladizo(sueloResbaladizo);
    }

    public void alterarDanio(int danio){
        this.danio += danio;
    }

    public void alterarVelocidad(int velocidadX, int velocidadY){
        int velocidadNuevaX = velocidadActual.getFirst()+velocidadX;
        int velocidadNuevaY = velocidadActual.getSecond()+velocidadY;
        velocidadActual.setFirst(velocidadNuevaX);
        velocidadActual.setSecond(velocidadNuevaY);
    }

    public void resetarVelocidad(){
        velocidadActual.setFirst(ConstantesJuego.VELOCIDAD_BASE_X_BRO);
    }

    public void resetearDanio(){
        danio = ConstantesJuego.DANIO_BASE_BRO;
    }

    public void agregarPuntaje(int puntaje){
        jugador.sumarPuntaje(puntaje);
    }

    public void setCheckpoint(Pair<Integer,Integer> nuevoCheckpointXY){
        checkpoint = nuevoCheckpointXY.clonePair();
    }

    public void accept(MovibleColisionante colisionante){
        colisionante.visitBro(this);
    }

    public void volverAlCheckpoint(){
        tocandoPiso = true;
        xyposition = checkpoint.clonePair();
    }

    public void aplicarGravedad() {
        if(!tocandoPiso && !tocandoEscalera && velocidadActual.getSecond()>=ConstantesJuego.VELOCIDAD_MAXIMA_CAIDA){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
        } 

        tocandoEscalera = false;
        nivel.chequearColisiones(this);
        xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
    }

    public void addATeclas(Character c){
        if(!teclasPresionadas.contains(c)){
            teclasUnicas.add(c);
        }
        teclasPresionadas.add(c);
    }

    public void removeATeclas(Character c){
        teclasPresionadas.remove(c);
        teclasUnicas.remove(c);
    }

    public Set<Character> getTeclasPresionadas(){
        return teclasPresionadas;
    }

    public Set<Character> getTeclasUnicas(){
        return teclasUnicas;
    }

    public boolean getTocandoPiso(){
        return tocandoPiso;
    }

    public boolean getInvulnerable() {
        return framesDeInvunerabilidadRestantes != 0; 
    }

    public Pair<Integer,Integer> getCheckpoint(){
        return checkpoint;
    }

    public boolean getTocandoEscalera() {
        return tocandoEscalera;
    }

    public void setEstado(EstadoBro estadoActual){
        this.estadoActual = estadoActual;
    }

    public int getDanio(){
        return danio;
    }

    public int getFramesDeInvulnerabilidadRestantes(){
        return framesDeInvunerabilidadRestantes;
    }

    public void disminuirFramesDeInvulnerabilidadRestantes(){
        framesDeInvunerabilidadRestantes--;
    }

    public void resetearFramesDeInvulnerabilidad(){
        framesDeInvunerabilidadRestantes = ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO;
    }

    public void setTocandoEscalera(boolean tocandoEscalera){
        this.tocandoEscalera = tocandoEscalera;
    }

    public boolean seResbala(){
        return porResbalarse;
    }

    public void setSeResbala(boolean porResbalarse){
        this.porResbalarse = porResbalarse;
    }

    public int getVelocidadBaseX(){
        return ConstantesJuego.VELOCIDAD_BASE_X_BRO;
    }

    private void setearBanderasBooleanasBroFalsas() {
        tocandoPiso = false;
        colisionandoEnemigo = false;
        tocandoEscalera = false;
        listoParaPatear = false;
    }

    public void setVelocidadAntigua(Pair<Integer,Integer> velocidadActual){
        velocidadAntigua.setFirst(velocidadActual.getFirst());
        velocidadAntigua.setSecond(velocidadActual.getSecond());
    }

    public Pair<Integer,Integer> getVelocidadAntigua(){
        return velocidadAntigua;
    }

    public void setJugadorActual(Jugador jugadorActual){
        jugador = jugadorActual;
    }

    public void setListoParaPatear(boolean condicion){
        listoParaPatear = condicion;
    }

    public boolean isListoParaPatear(){
        return listoParaPatear;
    }

    public void setColisionandoEnemigo(boolean condicion){
        colisionandoEnemigo = condicion;
    }

    public boolean isColisionandoEnemigo(){
        return colisionandoEnemigo;
    }

    public void setVelocidad(int velocidadX, int velocidadY){
        velocidadActual.setFirst(velocidadX);
        velocidadActual.setSecond(velocidadY);
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public void setDireccion(char direccion) {
        this.direccion = direccion;
    }
}
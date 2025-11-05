package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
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
import Grafica.ConstantesVista;

import java.util.random.RandomGenerator;
import Entidades.Skin;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoEnemigos.EstadoMoghera.EstadoMoghera;
import States.EstadoEnemigos.EstadoMoghera.EstadoMogheraEstatico;
import States.EstadoEnemigos.EstadoMoghera.EstadoMogheraMuriendo;

public class Moghera extends Jefe{
    
    protected EstadoMoghera estadoActual;

    public Moghera(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES*2, ConstantesVista.TAMANIO_TILES*4};
        estadoActual = new EstadoMogheraEstatico(this);
        estadoInterrumpido = false;
    }
    
    public void accionar() {
        tocandoPiso = false;
        aplicarGravedad();
        estadoActual.accionar();
        observer.actualizar();
    }

    public void aplicarGravedad() {
        if(!tocandoPiso){
            velocidadActual.setSecond(velocidadActual.getSecond() - ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond() + velocidadActual.getSecond());
        } 
        nivel.chequearColisiones(this);
    }


    public void visitPowerUp(PowerUp powerUp) {}

    public void visitTrampa(Trampa trampa) {}

    public void visitProyectil(Proyectil proyectil) {}

    public void visitEscalera(Escalera escalera) {}

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {}

    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo) {
        int yPlataforma = sueloResbaladizo.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+sueloResbaladizo.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + sueloResbaladizo.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    public void visitPared(Pared pared) {
        if (pared.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
            setDireccion('l');
        }
        else { 
            xyposition.setFirst(xyposition.getFirst()+1);
            setDireccion('r');
        }
    }

    public void visitPlataformaEstatica(PlataformaEstatica plataformaEstatica) {
        int yPlataforma = plataformaEstatica.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaEstatica.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + plataformaEstatica.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        nivelDeCongelamiento++;
        if (nivelDeCongelamiento>30) estadoInterrumpido = true;
        bolaDeNieve.eliminarse();
    }

    public void visitBro(Bro bro) {
        bro.restarVida();
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        if (paredDestructible.getPosition().getFirst()>xyposition.getFirst()){
            xyposition.setFirst(xyposition.getFirst()-1);
            setDireccion('l');
            //moverse();
        }
        else {
            xyposition.setFirst(xyposition.getFirst()+1);
            setDireccion('r');
            //moverse();
        }
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        // TODO
        plataformaMovil.visitEnemigoCongelable(this);
        tocandoPiso = true;
    }

    public void elegirDireccion() {
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroRandom) {
            case 0: setDireccion('r'); break;
            case 1: setDireccion('l'); break;
        }
    }

    public void setEstado(EstadoMoghera estadoMoghera){
        estadoActual = estadoMoghera;
    }

    public String getClaveEstado(){
        return estadoActual.getClaveState();
    }

    public void descongelarse() {
        //TODO
    }

    public void eliminarse(){
        nivel.eliminarEnemigo(this);
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
    }

    public void visitEnemigoCongelable(EnemigoCongelable enemigo) {
        if(getNivelDeCongelamiento() < ConstantesJuego.NIVEL_CONGELAMIENTO_MAX){
            setNivelDeCongelamiento(this.getNivelDeCongelamiento() + 5);
            enemigo.eliminarse();
        }
        else{
            setEstado(new EstadoMogheraMuriendo(this));
        }
    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {}

}
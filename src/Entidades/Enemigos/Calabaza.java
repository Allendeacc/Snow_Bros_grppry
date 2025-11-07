package Entidades.Enemigos;

import Entidades.BolaDeNieve.BolaDeNieve;
import Entidades.Bro.Bro;
import Entidades.Obstaculos.*;
import Entidades.Plataformas.*;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;
import States.EstadoBolaDeNieve.EstadoBolaDeNieveMuriendo;
import States.EstadoEnemigos.EstadoCalabaza.*;
import java.util.random.RandomGenerator;
public class Calabaza extends EnemigoNoCongelable{
    private EstadoCalabaza estadoActual;
    
    public Calabaza(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
        estadoActual = new EstadoCalabazaApareciendo(this);
        hitbox = new int[]{6*ConstantesVista.TAMANIO_TILES/8,ConstantesVista.TAMANIO_TILES-2};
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

    public void visitTrampa(Trampa trampa) {
        int yTrampa = trampa.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yTrampa+trampa.getHitBox()[1]*2/3) {
            xyposition.setSecond(yTrampa + trampa.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    public void visitProyectil(Proyectil proyectil) {}

    public void visitEscalera(Escalera escalera) {}

    public void visitPlataformaQuebradiza(PlataformaQuebradiza plataformaQuebradiza) {
        int yPlataforma = plataformaQuebradiza.getPosition().getSecond();
        
        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaQuebradiza.getHitBox()[1]*2/3) {
            xyposition.setSecond(yPlataforma + plataformaQuebradiza.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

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
        int xPared = pared.getPosition().getFirst();
        int yPared = pared.getPosition().getSecond();

        if (xPared-pared.getHitBox()[0]/2>xyposition.getFirst()+hitbox[0]/3) {
            xyposition.setFirst(xPared - pared.getHitBox()[0]/2 - velocidadActual.getFirst() - hitbox[0]/2);
            direccion = 'l';
        } else if (xPared+pared.getHitBox()[0]/2<xyposition.getFirst()-hitbox[0]/3) {
            xyposition.setFirst(xPared + pared.getHitBox()[0]/2 + velocidadActual.getFirst() + hitbox[0]/2);
            direccion = 'r';
        } else if (yPared-pared.getHitBox()[1]/2>xyposition.getSecond()+hitbox[1]/3){
            xyposition.setSecond(yPared - pared.getHitBox()[1]/2 - hitbox[1]/2);
            velocidadActual.setSecond(0);

        } else {
            xyposition.setSecond(yPared + pared.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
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
        else if (velocidadActual.getSecond() < 0 && xyposition.getSecond() <= yPlataforma+plataformaEstatica.getHitBox()[1]*2/3 && xyposition.getSecond() >yPlataforma+plataformaEstatica.getHitBox()[1]*1/6){
            switch (direccion) {
                case 'l' -> {direccion = 'r';}
                case 'r' -> {direccion = 'l';}
            }
        }   
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve) {
        if(!bolaDeNieve.getEstadoInterrumpido()){
            estadoInterrumpido = true;
            bolaDeNieve.setEstado(new EstadoBolaDeNieveMuriendo(bolaDeNieve));
            setEstado(new EstadoCalabazaAturdido(this));  
        }       
    }

    public void visitBro(Bro bro) {
        if(puedeGolpear){
            bro.restarVida();
        }
    }

    public void visitParedDestructible(ParedDestructible paredDestructible) {
        int xPared = paredDestructible.getPosition().getFirst();
        int yPared = paredDestructible.getPosition().getSecond();

        if (xPared-paredDestructible.getHitBox()[0]/2>xyposition.getFirst()+hitbox[0]/3) {
            xyposition.setFirst(xPared - paredDestructible.getHitBox()[0]/2 - hitbox[0]/2 - velocidadActual.getFirst());
            direccion = 'l';
        } else if (xPared+paredDestructible.getHitBox()[0]/2<xyposition.getFirst()-hitbox[0]/3) {
            xyposition.setFirst(xPared + paredDestructible.getHitBox()[0]/2 + hitbox[0]/2 + velocidadActual.getFirst());
            direccion = 'r';
        } else if (yPared-paredDestructible.getHitBox()[1]/2>xyposition.getSecond()+hitbox[1]/3){
            xyposition.setSecond(yPared - paredDestructible.getHitBox()[1]/2 - hitbox[1]/2);
            velocidadActual.setSecond(0);

        } else {
            xyposition.setSecond(yPared + paredDestructible.getHitBox()[1]/2 + hitbox[1]/2);
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
    }

    public void visitPlataformaMovil(PlataformaMovil plataformaMovil) {
        int yPlataforma = plataformaMovil.getPosition().getSecond();

        // Si viene cayendo y su base cruza la plataforma
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() > yPlataforma+plataformaMovil.getHitBox()[1]/2) {
            xyposition.setSecond(yPlataforma + plataformaMovil.getHitBox()[1]/2 + hitbox[1]/2);
            xyposition.setSecond(xyposition.getSecond() + plataformaMovil.getVelocidad().getSecond());
            velocidadActual.setSecond(0);
            tocandoPiso = true;
        }
        xyposition.setFirst(xyposition.getFirst() + plataformaMovil.getVelocidad().getFirst());
        
        if (velocidadActual.getSecond() < 0 && xyposition.getSecond() <= yPlataforma+plataformaMovil.getHitBox()[1]*2/3 && xyposition.getSecond() >yPlataforma+plataformaMovil.getHitBox()[1]*1/6){
            switch (direccion) {
                case 'l' -> {direccion = 'r';}
                case 'r' -> {direccion = 'l';}
            }
        }
        if( velocidadActual.getSecond()==0 && xyposition.getSecond()> yPlataforma){
            xyposition.setFirst(plataformaMovil.getPosition().getFirst());
            xyposition.setSecond(plataformaMovil.getPosition().getSecond()+ plataformaMovil.getHitBox()[1]/2);
        }
    }

    public void elegirDireccion() {
        int numeroRandom = RandomGenerator.getDefault().nextInt(2); 
        switch(numeroRandom) {
            case 0: setDireccion('r'); break;
            case 1: setDireccion('l'); break;
        }
    }

    public void setEstado(EstadoCalabaza estadoCalabaza){
        estadoActual = estadoCalabaza;
    }

    public void descongelarse() {}

    public void visitEnemigoCongelable(EnemigoCongelable enemigo) {

    }

    public void visitEnemigoNoCongelable(EnemigoNoCongelable enemigo) {}

    public void setEstadoInterrumpido(boolean interrumpido){
        estadoInterrumpido = interrumpido;
    }
}

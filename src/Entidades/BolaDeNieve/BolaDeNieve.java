package Entidades.BolaDeNieve;

import Entidades.Entidad;
import Entidades.Skin;
import Entidades.Bro.Bro;
import Entidades.Enemigos.Enemigo;
import Entidades.Obstaculos.Obstaculo;
import Entidades.Plataformas.Plataforma;
import Entidades.PowerUps.PowerUp;
import Entidades.Proyectiles.Proyectil;
import Juego.Nivel;

public class BolaDeNieve extends Entidad {
    protected int danio;
    protected float velocidad;
    protected boolean direccion; //true=dere, false=izq

    public BolaDeNieve(int x, int y, Skin skin, Nivel nivel, boolean direccion){
        super(x, y, skin, nivel);
        velocidad = 1.5f;
        this.direccion = direccion;
        danio = 1;
    }

    public int getDanio(){
        return danio;
    }

    public void setDanio(int danio){
        this.danio=danio;
    }

    public float getVelocidad(){
        return velocidad;
    }

    public void setVelocidad(float velocidad){
        this.velocidad= velocidad;
    }

    public void visitPowerUp(PowerUp powerUp){}

    public void visitEnemigo(Enemigo enemigo){
        enemigo.golpear(danio);
        eliminarse();
    }

    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve){}

    public void visitBro(Bro bro){}

    public void visitObstaculo(Obstaculo obstaculo){
        obstaculo.golpear();
        eliminarse();
    }

    public void visitPlataforma(Plataforma plataforma){
        eliminarse();
    }
    
    public void visitProyectil(Proyectil proyectil){
    }

    public void moverse(float velocidad){
        
    }
}
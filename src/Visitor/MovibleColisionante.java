package Visitor;

import Entidades.Obstaculos.SueloResbaladizo;
import Entidades.Obstaculos.Pared;
import Entidades.Obstaculos.ParedDestructible;
import Entidades.Obstaculos.Escalera;
import Entidades.Obstaculos.Trampa;

import Entidades.Plataformas.Plataforma;

import Entidades.Enemigos.Enemigo;

import Entidades.BolaDeNieve.BolaDeNieve;

import Entidades.PowerUps.PowerUp;

import Entidades.Bro.Bro;

import Entidades.Proyectiles.Proyectil;

public interface MovibleColisionante {
    public void visitPowerUp(PowerUp powerUp);
    public void visitEnemigo(Enemigo enemigo);
    public void visitBolaDeNieve(BolaDeNieve bolaDeNieve);
    public void visitBro(Bro bro);
    public void visitSueloResbaladizo(SueloResbaladizo sueloResbaladizo);
    public void visitParedDestructible(ParedDestructible paredDestructible);
    public void visitTrampa(Trampa trampa);
    public void visitEscalera(Escalera escalera);
    public void visitPared(Pared pared);
    public void visitPlataforma(Plataforma plataforma);
    public void visitProyectil(Proyectil proyectil);
    public void moverse(float velocidad);
}
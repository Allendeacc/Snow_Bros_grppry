package Juego;

import Entidades.Entidad;
import Utilities.Pair;
import Visitor.*;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;

public class SistemaDeColisiones {
    
    public SistemaDeColisiones(){}

    public Collection<Pair<Colisionable, MovibleColisionante>> detectCollisions(Map<Integer,Entidad> entidades, Entidad colisionante){
        Collection<Entidad> entidadesClonada;
        synchronized (entidades) {
            entidadesClonada = new LinkedList<>(entidades.values());
        }
        Collection<Pair<Colisionable, MovibleColisionante>> colisiones = new LinkedList<>();
        for (Entidad entidad : entidadesClonada) {
            if (entidad!=colisionante && seSuperponenAnticipado(entidad, (MovibleColisionante)colisionante)) colisiones.add(new Pair<>((Colisionable) entidad, (MovibleColisionante)colisionante));
        }
        solveCollisions(colisiones);
        return colisiones;
    }
    
    private boolean seSuperponenAnticipado(Entidad colisionable, MovibleColisionante colisionante){
        if (colisionable == colisionante || colisionable == null || colisionante == null) return false;
    
        Entidad entidadColisionante = (Entidad) colisionante;
    
        int[] hitboxColisionable = colisionable.getHitBox();
        int[] hitboxColisionante = entidadColisionante.getHitBox();
    
        // Posición actual
        int x = entidadColisionante.getPosition().getFirst();
        int y = entidadColisionante.getPosition().getSecond();
    
        int vx = (int) Math.round(colisionante.getVelocidad().getFirst());
        int vy = (int) Math.round(colisionante.getVelocidad().getSecond());
    
        // Proyección simple (suma de vx, vy)
        int xFuturo = x + vx;
        int yFuturo = y + vy;
    
        // Posición del otro
        int xCol = colisionable.getPosition().getFirst();
        int yCol = colisionable.getPosition().getSecond();
    
        boolean superposicion = 
            xFuturo - hitboxColisionante[0]/2 < xCol + hitboxColisionable[0]/2 &&
            xFuturo + hitboxColisionante[0]/2 > xCol - hitboxColisionable[0]/2 &&
            yFuturo - hitboxColisionante[1]/2 < yCol + hitboxColisionable[1]/2 &&
            yFuturo + hitboxColisionante[1]/2 > yCol - hitboxColisionable[1]/2;
        
        return superposicion;
    }


    protected void solveCollisions(Collection<Pair<Colisionable, MovibleColisionante>> colisiones){
        for (Pair<Colisionable,MovibleColisionante> colision : colisiones) {
            colision.getFirst().accept(colision.getSecond());
        }
    }
}

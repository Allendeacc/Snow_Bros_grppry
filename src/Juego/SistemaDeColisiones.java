package Juego;

import Entidades.Entidad;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.*;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;

public class SistemaDeColisiones {
    
    protected Nivel nivel;

    public SistemaDeColisiones(Nivel nivel){this.nivel = nivel;}

    public Collection<Pair<Colisionable, MovibleColisionante>> detectCollisions(Map<Integer,Entidad> entidades, Entidad entidadColisionante){
        MovibleColisionante colisionante = nivel.getMovibleColisionantes().get(entidadColisionante.getID());
        Collection<Entidad> entidadesClonada;
        synchronized (entidades) {
            entidadesClonada = new LinkedList<>();
            for (Entidad entidad : entidades.values()) {
                entidadesClonada.add(entidad);
            }
        }
        Collection<Pair<Colisionable, MovibleColisionante>> colisiones = new LinkedList<>();
        for (Entidad entidad : entidadesClonada) {
            if (entidad!=entidadColisionante && seSuperponenAnticipado(entidad, entidadColisionante)) {
                colisiones.add(new Pair<>(entidad, colisionante));
            }
        }
        solveCollisions(colisiones);
        return colisiones;
    }
    
    private boolean seSuperponenAnticipado(Entidad colisionable, Entidad entidadColisionante){
        if (colisionable == entidadColisionante || colisionable == null || entidadColisionante == null) {
            return false;
        }
    
        MovibleColisionante colisionante;
        synchronized (nivel.getMovibleColisionantes()) {
            colisionante = nivel.getMovibleColisionantes().get(entidadColisionante.getID());
        }
        
        if (colisionante == null) return false;
    
        int[] hitboxColisionable = colisionable.getHitBox();
        int[] hitboxColisionante = entidadColisionante.getHitBox();
        
        // Posición actual
        int x = entidadColisionante.getPosition().getFirst();
        int y = entidadColisionante.getPosition().getSecond();

        int vx = colisionante.getVelocidad().getFirst();
        int vy = colisionante.getVelocidad().getSecond();
    
        // Proyección simple (suma de vx, vy)
        int xFuturo = x + (entidadColisionante.getDireccion() == 'r' ? vx : -vx);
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

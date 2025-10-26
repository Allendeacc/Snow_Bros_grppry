package Juego;

import Entidades.Entidad;
import Utilities.Pair;
import Visitor.*;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class SistemaDeColisiones {
    private Collection<MovibleColisionante> colisionantes;

    public SistemaDeColisiones(Collection<MovibleColisionante> colisionantes){
        this.colisionantes = colisionantes;
    }

    /*public Collection<Pair<Colisionable, MovibleColisionante>> detectCollisions(List<Entidad> entidades){
        Collection<Pair<Colisionable, MovibleColisionante>> colisiones = new LinkedList<>();
        List<Entidad> chequeados = new LinkedList<>();
        for (MovibleColisionante colisionante : colisionantes) {
            if (!chequeados.contains(colisionante)){
                Entidad entidadColisionante = entidades.get(entidades.indexOf(colisionante));
                chequeados.add(entidadColisionante);
                for (Entidad entidad : entidades) {
                    if (!chequeados.contains(entidad) && seSuperponen(entidad, entidadColisionante)) colisiones.add(new Pair<>((Colisionable) entidad, colisionante));
                }
            }
        }
        solveCollisions(colisiones);
        return colisiones;
    }

    private boolean seSuperponen(Entidad colisionable, Entidad colisionante){
        boolean superposicion = false;
        if (colisionable!=colisionante){
            superposicion = true;
            int[] hitboxColisionable = colisionable.getHitBox();
            int[] hitboxColisionante = colisionante.getHitBox();
            int[] posicionColisionable = {colisionable.getPosition().getFirst(), colisionable.getPosition().getSecond()};
            int[] posicionColisionante = {colisionante.getPosition().getFirst(), colisionante.getPosition().getSecond()};

            if (posicionColisionable[0]+hitboxColisionable[0]<=posicionColisionante[0] ) superposicion = false;
            else if ( posicionColisionable[0]>=posicionColisionante[0]+hitboxColisionante[0]) superposicion = false;
            else if ( posicionColisionable[1]<=posicionColisionante[1]-hitboxColisionante[1] ) superposicion = false;
            else if ( posicionColisionable[1]-hitboxColisionable[1]>=posicionColisionante[1]) superposicion = false; 
        }
        return superposicion;
    }*/

    // toca experimentar mas con esto

    public Collection<Pair<Colisionable, MovibleColisionante>> detectCollisions(List<Entidad> entidades, Entidad colisionante){
        Collection<Entidad> entidadesClonada = new java.util.LinkedList<>(entidades);
        Collection<Pair<Colisionable, MovibleColisionante>> colisiones = new LinkedList<>();
        for (Entidad entidad : entidadesClonada) {
            if (entidad!=colisionante && seSuperponenAnticipado(entidad, (MovibleColisionante)colisionante)) colisiones.add(new Pair<>((Colisionable) entidad, (MovibleColisionante)colisionante));
        }
        solveCollisions(colisiones);
        return colisiones;
    }
    
    private boolean seSuperponenAnticipado(Entidad colisionable, MovibleColisionante colisionante){
        if (colisionable == colisionante) return false;
    
        Entidad entidadColisionante = (Entidad) colisionante;
    
        int[] hitboxColisionable = colisionable.getHitBox();
        int[] hitboxColisionante = entidadColisionante.getHitBox();
    
        // Posición actual
        int x = entidadColisionante.getPosition().getFirst();
        int y = entidadColisionante.getPosition().getSecond();
    
        // Velocidades (redondeadas a int para proyección)
        int vx = (int) Math.round(colisionante.getVelocidad().getFirst());
        int vy = (int) Math.round(colisionante.getVelocidad().getSecond());
    
        // Proyección simple (suma de vx, vy)
        int xFuturo = x + vx;
        int yFuturo = y + vy;
    
        // Posición del otro
        int xCol = colisionable.getPosition().getFirst();
        int yCol = colisionable.getPosition().getSecond();
    
        boolean superposicion = 
            xFuturo < xCol + hitboxColisionable[0] &&
            xFuturo + hitboxColisionante[0] > xCol &&
            yFuturo < yCol + hitboxColisionable[1] &&
            yFuturo + hitboxColisionante[1] > yCol;
        
        return superposicion;
    }


    protected void solveCollisions(Collection<Pair<Colisionable, MovibleColisionante>> colisiones){
        for (Pair<Colisionable,MovibleColisionante> colision : colisiones) {
            colision.getFirst().accept(colision.getSecond());
        }
    }
}

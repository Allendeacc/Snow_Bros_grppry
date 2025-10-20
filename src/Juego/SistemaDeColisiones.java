package Juego;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

import Entidades.Entidad;
import Utilities.Pair;
import Visitor.*;

public class SistemaDeColisiones {
    private Collection<MovibleColisionante> colisionantes;

    public SistemaDeColisiones(Collection<MovibleColisionante> colisionantes){
        this.colisionantes = colisionantes;
    }

    public Collection<Pair<Colisionable, MovibleColisionante>> detectCollisions(List<Entidad> entidades){
        Collection<Pair<Colisionable, MovibleColisionante>> colisiones = new LinkedList<Pair<Colisionable, MovibleColisionante>>();
        List<Entidad> chequeados = new LinkedList<>();
        for (MovibleColisionante colisionante : colisionantes) {
            if (!chequeados.contains(colisionante)){
                Entidad entidadColisionante = entidades.get(entidades.indexOf(colisionante));
                chequeados.add(entidadColisionante);
                for (Entidad entidad : entidades) {
                    if (!chequeados.contains(entidad) && seSuperponen(entidad, entidadColisionante)) colisiones.add(new Pair<Colisionable,MovibleColisionante>((Colisionable) entidad, colisionante));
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
            int[] posicionColisionable = {colisionable.getPosition().getFirst(), colisionable.getPosition().getFirst()};
            int[] posicionColisionante = {colisionante.getPosition().getFirst(), colisionante.getPosition().getFirst()};

            if ( posicionColisionable[0]<posicionColisionante[0] && posicionColisionable[0]+hitboxColisionable[0]<posicionColisionante[0] ) superposicion = false;
            else if ( posicionColisionable[0]>posicionColisionante[0]+hitboxColisionante[0]) superposicion = false;
            else if ( posicionColisionable[1]<posicionColisionante[1] && posicionColisionable[1]+hitboxColisionable[1]<posicionColisionante[1] ) superposicion = false;
            else if ( posicionColisionable[1]>posicionColisionante[1]+hitboxColisionante[1]) superposicion = false; 
        }
        return superposicion;
    }

    protected void solveCollisions(Collection<Pair<Colisionable, MovibleColisionante>> colisiones){
        for (Pair<Colisionable,MovibleColisionante> colision : colisiones) {
            colision.getFirst().accept(colision.getSecond());
        }
    }
}

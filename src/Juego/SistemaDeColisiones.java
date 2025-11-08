package Juego;

import Entidades.Entidad;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.*;

import java.util.Collection;
import java.util.Iterator;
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

    public boolean puedeSaltar(Entidad entidad){
        boolean hayPlataformaArriba = false;
        
        int xEntidad = entidad.getPosition().getFirst();
        int yEntidad = entidad.getPosition().getSecond();

        int anchoEntidad = entidad.getHitBox()[0];
        int altoEntidad = entidad.getHitBox()[1];


        Iterator<Entidad> entidadesPisables = nivel.getEntidadesPisables().values().iterator();

        while (!hayPlataformaArriba && entidadesPisables.hasNext()){
            Entidad entidadPisable = entidadesPisables.next();

            int xEntidadPisable = entidadPisable.getPosition().getFirst();
            int yEntidadPisable = entidadPisable.getPosition().getSecond();

            int anchoEntidadPisable = entidadPisable.getHitBox()[0];
            int altoEntidadPisable = entidadPisable.getHitBox()[1];

            boolean compartenX = 
                (xEntidad + anchoEntidad / 2 >= xEntidadPisable - anchoEntidadPisable / 2) &&
                (xEntidad - anchoEntidad / 2 <= xEntidadPisable + anchoEntidadPisable / 2);

            boolean estanADistanciaSaltable =
                (yEntidad < yEntidadPisable) && (yEntidadPisable + altoEntidadPisable/2 <= yEntidad - altoEntidad/2 + ConstantesVista.TAMANIO_TILES*2);

            if  (compartenX && estanADistanciaSaltable){
                hayPlataformaArriba = true;
            } 
        }

        return hayPlataformaArriba;
    }

    public boolean puedeBajar(Entidad entidad){
        boolean hayPlataformaAbajo = false;
        
        int xEntidad = entidad.getPosition().getFirst();
        int yEntidad = entidad.getPosition().getSecond();

        int anchoEntidad = entidad.getHitBox()[0];
        int altoEntidad = entidad.getHitBox()[1];

        Iterator<Entidad> entidadesPisables = nivel.getEntidadesPisables().values().iterator();

        while (!hayPlataformaAbajo && entidadesPisables.hasNext()){
            Entidad entidadPisable = entidadesPisables.next();

            int xEntidadPisable = entidadPisable.getPosition().getFirst();
            int yEntidadPisable = entidadPisable.getPosition().getSecond();

            int anchoEntidadPisable = entidadPisable.getHitBox()[0];
            int altoEntidadPisable = entidadPisable.getHitBox()[1];

            boolean compartenX = 
                (xEntidad + anchoEntidad / 2 >= xEntidadPisable - anchoEntidadPisable / 2) &&
                (xEntidad - anchoEntidad / 2 <= xEntidadPisable + anchoEntidadPisable / 2);

            boolean estaPorDebajo =
                (yEntidadPisable < yEntidad - altoEntidad/2 -  altoEntidadPisable/2);

            if  (compartenX && estaPorDebajo){
                hayPlataformaAbajo = true;
            } 
        }

        return hayPlataformaAbajo;
    }


    protected void solveCollisions(Collection<Pair<Colisionable, MovibleColisionante>> colisiones){
        for (Pair<Colisionable,MovibleColisionante> colision : colisiones) {
            colision.getFirst().accept(colision.getSecond());
        }
    }
}

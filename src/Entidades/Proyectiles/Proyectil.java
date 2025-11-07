package Entidades.Proyectiles;

import Entidades.Entidad;
import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.Nivel.Nivel;
import Utilities.Pair;
import Visitor.MovibleColisionante;

public abstract class Proyectil extends Entidad implements MovibleColisionante{ 
    protected Pair<Integer,Integer> velocidadActual;
    protected boolean estadoInterrumpido;

    public Proyectil(int x, int y, Skin skin, Nivel nivel, char direccion){
        super(x,y,skin,nivel);
        velocidadActual = new Pair<>(8, 0);
        hitbox = new int[]{ConstantesVista.TAMANIO_TILES/ConstantesVista.ESCALADO_TILES/2,ConstantesVista.TAMANIO_TILES/ConstantesVista.ESCALADO_TILES/2};
        this.direccion = direccion;
        estadoInterrumpido=false;
    }

    public void setVelocidad(int vx, int vy) {
        velocidadActual.setFirst(vx);
        velocidadActual.setSecond(vy);
    }

    public Pair<Integer, Integer> getVelocidad() {
        return velocidadActual;
    }

    public void moverse(){
        nivel.chequearColisiones(this);
        int nuevaX;
        if (direccion == 'r'){
            nuevaX = xyposition.getFirst() + velocidadActual.getFirst();
        } else {
            nuevaX = xyposition.getFirst() - velocidadActual.getFirst();
        }
        
        xyposition.setFirst(nuevaX);
        observer.actualizar();
    }
    
    public abstract void accionar();

    public boolean getEstadoInterrumpido(){
        return estadoInterrumpido;
    }

    public void setEstadoInterrumpido(boolean estadoInterrumpido){
        this.estadoInterrumpido = estadoInterrumpido;
    }
}

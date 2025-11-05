package Entidades.Proyectiles;

import Entidades.Skin;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;

public class Bomba extends Proyectil{
    
    protected int actualizacionesDelMovimiento;
    public Bomba(int x, int y, Skin skin, Nivel nivel,char direccion){
        super(x,y,skin,nivel,direccion);
        setVelocidad(8, 1);
        skin.setTexturas("static.png");
    }

    public void accionar(){
        moverse();
        aplicarGravedad();
    }

    public void moverse(){
        nivel.chequearColisiones(this);
        int nuevaX;
        int nuevaY;
        if (direccion == 'r'){
            nuevaX = (int) (xyposition.getFirst() + velocidadActual.getFirst());
            nuevaY= (int) (xyposition.getSecond()+ velocidadActual.getSecond());
        } else {
            nuevaX = (int) (xyposition.getFirst() - velocidadActual.getFirst());
            nuevaY= (int) (xyposition.getSecond()+ velocidadActual.getSecond());
        }
        
        xyposition.setFirst(nuevaX);
        xyposition.setSecond(nuevaY);
        observer.actualizar();
    }

    public void aplicarGravedad() {
        actualizacionesDelMovimiento++;
        if(actualizacionesDelMovimiento>2*ConstantesVista.FPS && actualizacionesDelMovimiento % 2 == 0){
            velocidadActual.setSecond(velocidadActual.getSecond()-ConstantesJuego.GRAVEDAD);
            xyposition.setSecond(xyposition.getSecond()+velocidadActual.getSecond());
        }
        if (actualizacionesDelMovimiento % 20 == 0 && velocidadActual.getFirst() > 0){
            velocidadActual.setFirst(velocidadActual.getFirst() - 1);
        }
        nivel.chequearColisiones(this); 
        observer.actualizar();
    }
}

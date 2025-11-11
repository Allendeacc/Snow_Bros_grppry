package Entidades.Enemigos;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Jefe extends EnemigoCongelable{

    public Jefe(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }

    @Override
    public void eliminarse(){
        nivel.eliminarEnemigo(this);
        nivel.eliminarEnemigoMatable(this);
        nivel.eliminarMovibleColisionante(this);
        nivel.eliminarEntidad(this);
        observer.eliminarse();
        nivel.agregarPuntaje(5000);
    }
}

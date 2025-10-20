package Juego.Nivel;

import Entidades.Entidad;

public class Nivel {

    private CreadorEntidades creadorEntidades;

    public final static float GRAVEDAD = 1.5f;

    public void eliminarEntidad(Entidad entidad) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarEntidad'");
    }

    public CreadorEntidades getCreadorDeEntidad(){
        return creadorEntidades;
    }

    public void actualizarEntidades(){}    
}

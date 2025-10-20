package Entidades.Plataformas;

import Entidades.Skin;
import Juego.Nivel.Nivel;

public class PlataformaQuebradiza extends Plataforma{
    
    protected static int puntaje = 300;

    public PlataformaQuebradiza(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    }
    
}

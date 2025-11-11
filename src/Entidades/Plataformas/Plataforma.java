package Entidades.Plataformas;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Plataforma extends Entidad{

    public Plataforma(int x, int y, Skin skin, Nivel nivel) {
        super(x, y, skin, nivel);
    } 
   
    protected String getGrupoPisos(){
        String grupoDePisosTemp = "";

        switch (nivel.getNroPisoActual()) {
            case 3,4 -> {grupoDePisosTemp = "2";}
            case 5,6 -> {grupoDePisosTemp = "3";}
            case 7,8 -> {grupoDePisosTemp = "4";}
            case 9 -> {grupoDePisosTemp = "5";}
            case 10 -> {grupoDePisosTemp = "6";}
            default -> {grupoDePisosTemp = "1";}
        }

        return grupoDePisosTemp;
    }
}
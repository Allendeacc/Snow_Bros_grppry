package Entidades.Obstaculos;

import Entidades.Entidad;
import Entidades.Skin;
import Juego.Nivel.Nivel;

public abstract class Obstaculo extends Entidad{

    public Obstaculo(int x, int y, Skin skin, Nivel nivel, char direccion) {
        super(x, y, skin, nivel);
        this.direccion = direccion;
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
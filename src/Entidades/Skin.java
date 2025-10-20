package Entidades;

import java.util.HashMap;

public class Skin {
    private HashMap<String,String[]> texturas;

    public Skin(){
        texturas = new HashMap<>();
    }

    public void setTexturas(String accion, String[] spritesDeAccion){
        texturas.put(accion, spritesDeAccion);
    }

    public String[] getTexturas(String accion){
        return texturas.get(accion);
    }
    
}

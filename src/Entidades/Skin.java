package Entidades;

import java.util.HashMap;

public class Skin {
    private HashMap<String,String> texturas;

    public Skin(){
        texturas = new HashMap<>();
    }

    public void setTexturas(String accion, String spriteDeAccion){
        texturas.put(accion, spriteDeAccion);
    }

    public String getTexturas(String accion){
        return texturas.get(accion);
    }
}

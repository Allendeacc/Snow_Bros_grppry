package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;
import States.EstadoEntidad;

public abstract class EstadoBro implements EstadoEntidad {
    protected Bro bro;
    
    public EstadoBro(Bro bro){
        this.bro = bro;
    }

    public abstract void accionar();

    // llamado cuando se entra a este estado (opcional) 
    public abstract void onEnter();

    // llamado cuando se sale de este estado (opcional) 
    public abstract void onExit();
 
    public abstract void manejarTeclas(Set<Character> teclasPresionadas, Set<Character> teclasUnicas);
}

package States.EstadoBro;

import Entidades.Bro.Bro;
import Sonido.ReproductorDeSonido;
import States.EstadoEntidad;

public abstract class EstadoBro implements EstadoEntidad {
    protected Bro bro;
    protected ReproductorDeSonido reproductorDeSonidoBro;
    
    public EstadoBro(Bro bro){
        this.bro = bro;
        reproductorDeSonidoBro= new ReproductorDeSonido();
    }

    public abstract void accionar();

    // llamado cuando se entra a este estado (opcional) 
    public abstract void onEnter();

    // llamado cuando se sale de este estado (opcional) 
    public abstract void onExit();
}

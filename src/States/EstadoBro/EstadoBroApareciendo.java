package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;

public class EstadoBroApareciendo extends EstadoBro{

    public EstadoBroApareciendo(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "spawning";
    }

    public void accionar() {
        // TODO:
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }

    public void manejarTeclas(Set<Character> teclasPresionadas, Set<Character> teclasUnicas) {
        
    }


}

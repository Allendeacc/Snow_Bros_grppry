package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;

public class EstadoBroMuriendo extends EstadoBro{

    public EstadoBroMuriendo(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "dying";
    }

    public void accionar() {
        //TODO: a implementar bien 
    }

    public void onEnter() {

    }


    public void onExit() {
        
    }

    public void manejarTeclas(Set<Character> teclasPresionadas, Set<Character> teclasUnicas) {
        
    }


}

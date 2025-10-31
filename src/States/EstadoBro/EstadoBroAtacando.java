package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Utilities.Pair;

public class EstadoBroAtacando extends EstadoBro {

    public EstadoBroAtacando(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "attacking";
    }

    public void accionar() {
        bro.aplicarGravedad();

        if (bro.getTeclasPresionadas().isEmpty()&&bro.getTocandoPiso()) bro.setEstado(new EstadoBroEstatico(bro));
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA) || 
            bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.setEstado(new EstadoBroCaminando(bro));

        Pair<Integer,Integer> nuevaPosicion = bro.getPosition();
        nuevaPosicion.setSecond(nuevaPosicion.getSecond()+bro.getVelocidad().getSecond());
        bro.setPosition(nuevaPosicion);
        bro.getObserver().actualizar();
        
        if(bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        bro.setTocandoPiso(false);
        bro.getTeclasUnicas().clear();
        if (bro.getInvulnerable()){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    public void onEnter() {
        // TODO: temas animacion y sonido
    }

    public void onExit() {
        // TODO: temas animacion y sonido
    }

    public void manejarTeclas(Set<Character> teclasPresionadas, Set<Character> teclasUnicas) {

    }
    

}

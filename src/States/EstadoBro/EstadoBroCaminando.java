package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Utilities.Pair;

public class EstadoBroCaminando extends EstadoBro{

    public EstadoBroCaminando(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "walking";
    }

    public void accionar() {
        bro.aplicarGravedad();

        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.moverAIzquierda();
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) bro.moverADerecha();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) bro.invocar();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ARRIBA)) bro.saltar();
        if (bro.getTeclasPresionadas().isEmpty()&&bro.getTocandoPiso()) {
            bro.setEstado(new EstadoBroEstatico(bro));
        }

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
        
    }

    public void onExit() {
        
    }

    public void manejarTeclas(Set<Character> teclasPresionadas, Set<Character> teclasUnicas) {

    }

}

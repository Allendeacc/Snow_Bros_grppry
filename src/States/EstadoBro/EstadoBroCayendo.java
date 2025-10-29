package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;

public class EstadoBroCayendo extends EstadoBro{

    public EstadoBroCayendo(Bro bro) {
        super(bro);
    }

    public String getClaveState() {
        return "falling";
    }

    public void accionar() {
        bro.aplicarGravedad();

        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) bro.moverAIzquierda();
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) bro.moverADerecha();
        if (bro.getTocandoPiso()) bro.setEstado(new EstadoBroEstatico(bro));

        bro.getObserver().actualizar();
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }

    public void manejarTeclas(Set<Character> teclasPresionadas, Set<Character> teclasUnicas) {
        
    }

}

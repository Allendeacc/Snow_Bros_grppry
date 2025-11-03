package States.EstadoBro;

import java.util.Set;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;

public class EstadoBroEstatico extends EstadoBro{

    public EstadoBroEstatico(Bro bro){
        super(bro);
    }

    public void accionar(){
        bro.aplicarGravedad();

        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)) {
            bro.moverAIzquierda();
        }
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) {
            bro.moverADerecha();
        }
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)) bro.invocar();
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ARRIBA)) bro.saltar();

        if (bro.getInvulnerable()){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
        if (bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }
    }

    public String getClaveState() {
        return "static";
    }

    public void onEnter() {

    }

    public void onExit() {

    }

    public void manejarTeclas(Set<Character> teclasPresionadas, Set<Character> teclasUnicas) {

    }

}

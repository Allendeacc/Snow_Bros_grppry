package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;

public class EstadoBroEscalando extends EstadoBro{

    public EstadoBroEscalando(Bro bro) {
        super(bro);
        onEnter();
    }

    public void accionar() {
        //bro.setVelocidad(bro.getVelocidad().getFirst(), 0);

        moverseALosLados();
        //movimiento en y
        bro.getPosition().setSecond(bro.getPosition().getSecond()+bro.getVelocidad().getSecond());

        if(bro.getTeclasPresionadas().contains(ConstantesTeclado.ARRIBA)){ 
            subirEscalera();
        } else if(bro.getTeclasPresionadas().contains(ConstantesTeclado.ABAJO)){ 
            bajarEscalera();
        }

        actualizarEstado();
    }

    private void subirEscalera(){
        bro.getVelocidad().setSecond(2);
    }

    private void bajarEscalera(){
        if(!bro.getTocandoPiso()){
            bro.getVelocidad().setSecond(-2);
        }
    }

    public void actualizarEstado(){
        if(bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)){ 
            bro.setEstado(new EstadoBroAtacando(bro));
        }

        if (bro.getTocandoPiso()){ 
            bro.setEstado(new EstadoBroEstatico(bro)); 
        }

        if(!bro.getTocandoEscalera()){
            bro.getVelocidad().setSecond(0);
            bro.setEstado(new EstadoBroCayendo(bro));
        }//todo esto esta bien?

        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    public void onEnter() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("falling_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        }
        else {
            bro.getSkin().setTexturas("falling_"+(bro.getDireccion()=='r'? "right" : "left")+".png");
        }
    }

    public void onExit() {}

    public void moverseALosLados(){
        if(bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)) {
            moverADerecha();
        }
        else if(bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)){
            moverAIzquierda();
        }
    }

    public void moverAIzquierda(){
        bro.getPosition().setFirst(bro.getPosition().getFirst() - bro.getVelocidad().getFirst());
        bro.setDireccion(ConstantesTeclado.IZQUIERDA);
    }

    public void moverADerecha(){
        bro.getPosition().setFirst(bro.getPosition().getFirst() + bro.getVelocidad().getFirst());
        bro.setDireccion(ConstantesTeclado.DERECHA);
    }
}

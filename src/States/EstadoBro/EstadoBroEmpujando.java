package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;

public class EstadoBroEmpujando extends EstadoBro{

    public EstadoBroEmpujando(Bro bro){
        super(bro);
    }

    @Override
    public void accionar() {
        onEnter();

        empujar();

        //situaciones que llevana a cambio de estado 
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)){
            bro.setEstado(new EstadoBroPateando(bro));
        }

        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ARRIBA)){
            bro.setEstado(new EstadoBroSaltando(bro));
        }

        if (bro.getTocandoPiso() && !bro.getColisionandoEnemigo()) {
            bro.setEstado(new EstadoBroEstatico(bro));
        }
        
        if(bro.getVelocidad().getSecond() < 0 && !bro.getColisionandoEnemigo()){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO && !bro.getColisionandoEnemigo()){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }

    }

    @Override
    public void onEnter() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("pushing_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");//FALTA
        } 
        else{
            bro.getSkin().setTexturas("pushing_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        }

    }

    public void empujar(){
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

    @Override
    public void onExit() {

    }
}

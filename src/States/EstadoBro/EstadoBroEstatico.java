package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Juego.ConstantesJuego;

public class EstadoBroEstatico extends EstadoBro{

    public EstadoBroEstatico(Bro bro){
        super(bro);
    }

    public void accionar(){
        onEnter();
        
        //situaciones que llevan a cambio de estado
        if (bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA)|| bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA)){
            bro.setEstado(new EstadoBroCaminando(bro));
        }
        
        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ATAQUE)){
            bro.setEstado(new EstadoBroAtacando(bro));
        }

        if (bro.getTeclasUnicas().contains(ConstantesTeclado.ARRIBA)){
            bro.setEstado(new EstadoBroSaltando(bro));
        }

        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
        
        if (bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }
    }
    
    public void onEnter() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("static_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");
        }
        else {
            bro.getSkin().setTexturas("static_"+(bro.getDireccion()=='r'? "right" : "left")+".png");
        }

      

    }

    public void onExit() {

    }
}

package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesTeclado;
import Grafica.ConstantesVista;
import Juego.ConstantesJuego;

public class EstadoBroPateando extends EstadoBro{

    private int contadorAcciones;
    private static final int DURACION_ANIMACION_EN_SEGUNDOS = 1*ConstantesVista.FPS/20;

    public EstadoBroPateando(Bro bro){
        super(bro);
        contadorAcciones = 0;
        bro.setListoParaPatear(true);
    }

    @Override
    public void accionar() {
        contadorAcciones++;

        onEnter();

        onExit();
        
        //situaciones que llevan a cambio de estado
        if(bro.getVelocidad().getSecond() < 0){
            bro.setEstado(new EstadoBroCayendo(bro));
        }

        if (bro.getFramesDeInvulnerabilidadRestantes()==ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    public void onEnter() {
        if (bro.getInvulnerable()){
            bro.getSkin().setTexturas("kicking_"+(bro.getDireccion()=='r'? "right" : "left")+"_invulnerable.gif");//FALTA
        }
        else {
            bro.getSkin().setTexturas("kicking_"+(bro.getDireccion()=='r'? "right" : "left")+".png");
        }

    }

    public void onExit() {
        if (contadorAcciones>=DURACION_ANIMACION_EN_SEGUNDOS){
            if (bro.getTeclasPresionadas().isEmpty()&&bro.getTocandoPiso() && !bro.estaListoParaPatear()){ 
                bro.setEstado(new EstadoBroEstatico(bro));
            }
            if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA) || bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA) && !bro.estaListoParaPatear()){ 
                bro.setEstado(new EstadoBroCaminando(bro));
            }
        }
    }
    
}

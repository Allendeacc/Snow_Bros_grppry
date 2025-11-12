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
        onEnter();
    }

    public void accionar() {
        contadorAcciones++;
        actualizarEstado();        
    }

    public void onEnter() {
        if (bro.getInvulnerable()){ 
            bro.getSkin().setTexturas("kicking_" + (bro.getDireccion()=='r'? "right" : "left") + "_invulnerable.gif");
        }
        else {
            bro.getSkin().setTexturas("kicking_" + (bro.getDireccion()=='r'? "right" : "left") + ".png");
        }
        bro.getNivel().cargarSonido("broPateando", "src/Assets/audio/audioEstadosBro/broPateando.wav");
        bro.getNivel().reproducirSonido("broPateando", false);
    }

    public void actualizarEstado() {
        if (contadorAcciones >= DURACION_ANIMACION_EN_SEGUNDOS){
            if (bro.getTeclasPresionadas().isEmpty() && bro.isTocandoPiso() && !bro.isListoParaPatear()){ 
                bro.setEstado(new EstadoBroEstatico(bro));
            }
            if (bro.getTeclasPresionadas().contains(ConstantesTeclado.DERECHA) || bro.getTeclasPresionadas().contains(ConstantesTeclado.IZQUIERDA) && !bro.isListoParaPatear()){ 
                bro.setEstado(new EstadoBroCaminando(bro));
            }
        }
        
        if (bro.getFramesDeInvulnerabilidadRestantes() == ConstantesJuego.SEGUNDOS_DE_INVULNERABILIDAD_BRO){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }
    
}

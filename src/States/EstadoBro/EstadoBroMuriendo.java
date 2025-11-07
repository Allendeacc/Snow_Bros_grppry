package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class EstadoBroMuriendo extends EstadoBro{

    private static final int duracionEnFramesDeLaAnimacion = ConstantesVista.FPS*1; // ver bien que multiplicador poner para la correcta duracion de la animacion
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroMuriendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
        bro.resetearFramesDeInvulnerabilidad();
        bro.getJugadorActual().restarVida();
        bro.getNivel().purgarNoMatables();
        bro.getNivel().purgarEfectos();
        if (bro.getJugadorActual().getVidas() == 0) {
            bro.eliminarse();
        }
    }

    public void accionar() {
        bro.getSkin().setTexturas("dying_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");
        //TODO: chequear si funciona 
        contadorDeFramesTranscurridos++;
        if(contadorDeFramesTranscurridos==1){
            bro.getNivel().reproducirSonido("src/Assets/audio/audioEstadosBro/broMuriendo.wav");
        }
        if (contadorDeFramesTranscurridos==duracionEnFramesDeLaAnimacion){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
        bro.getObserver().actualizar();
    }

    public void onEnter() {

    }


    public void onExit() {
        
    }
}

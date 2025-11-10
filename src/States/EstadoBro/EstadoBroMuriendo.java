package States.EstadoBro;

import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class EstadoBroMuriendo extends EstadoBro{

    private static final int duracionEnFramesDeLaAnimacion = ConstantesVista.FPS/2; // ver bien que multiplicador poner para la correcta duracion de la animacion
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroMuriendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
        bro.getNivel().purgarNoMatables();
        bro.getNivel().purgarEfectos();
        bro.resetearFramesDeInvulnerabilidad();
        bro.getJugadorActual().restarVida();
    }

    public void accionar() {
        contadorDeFramesTranscurridos++;
        onEnter();

        //TODO: chequear si funciona 
        if(contadorDeFramesTranscurridos==1){
            bro.getNivel().cargarSonido("muriendo", "src/Assets/audio/audioEstadosBro/broMuriendo.wav");
            bro.getNivel().reproducirSonido("muriendo", false);
        }

        if (contadorDeFramesTranscurridos==duracionEnFramesDeLaAnimacion){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }
    }

    public void onEnter() {
         bro.getSkin().setTexturas("dying.gif");
    }


    public void onExit() {
        
    }
}

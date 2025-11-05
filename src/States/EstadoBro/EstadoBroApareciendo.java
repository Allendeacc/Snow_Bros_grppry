package States.EstadoBro;

<<<<<<< HEAD
=======

>>>>>>> 30cdc5065c1db7d2e6aa42fbdaae1650a4903e3c
import Entidades.Bro.Bro;
import Grafica.ConstantesVista;

public class EstadoBroApareciendo extends EstadoBro{

    private static final int duracionEnFramesDeLaAnimacion = ConstantesVista.FPS*1; // ver bien que multiplicador poner para la correcta duracion de la animacion
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroApareciendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
    }

    public void accionar() {
        bro.getSkin().setTexturas("spawning_"+(bro.getDireccion()=='r'? "right" : "left")+".gif");

        // TODO: chequear que funcione
        contadorDeFramesTranscurridos++;
        //probando
        if(contadorDeFramesTranscurridos==1){
            bro.getNivel().reproducirSonido("src/Assets/audio/audioEstadosBro/broApareciendo.wav");

        }
        bro.volverAlCheckpoint();
        if (contadorDeFramesTranscurridos==duracionEnFramesDeLaAnimacion){
            bro.setEstado(new EstadoBroEstatico(bro));
            bro.setInvulnerable(false);
        }
        bro.getObserver().actualizar();
    }

    public void onEnter() {
        
    }

    public void onExit() {
        
    }
}

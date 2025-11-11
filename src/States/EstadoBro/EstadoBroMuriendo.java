package States.EstadoBro;

import Entidades.Bro.Bro;
import Entidades.Enemigos.EnemigoCongelable;
import Entidades.Obstaculos.Escalera;
import Grafica.ConstantesVista;

public class EstadoBroMuriendo extends EstadoBro{

    private static final int duracionEnFramesDeLaAnimacion = ConstantesVista.FPS/2; // ver bien que multiplicador poner para la correcta duracion de la animacion
    
    private int contadorDeFramesTranscurridos;

    public EstadoBroMuriendo(Bro bro) {
        super(bro);
        contadorDeFramesTranscurridos = 0;
        onEnter();
    }

    public void accionar() {
        contadorDeFramesTranscurridos++;
        actualizarEstado();
    }

    public void onEnter() {
        // Imagen
        bro.getSkin().setTexturas("dying.gif");
        // Sonido
        bro.getNivel().cargarSonido("muriendo", "src/Assets/audio/audioEstadosBro/broMuriendo.wav");
        bro.getNivel().reproducirSonido("muriendo", false);
        // Acciones del estado
        bro.getNivel().purgarNoMatables();
        bro.getNivel().purgarEfectos();
        bro.resetearFramesDeInvulnerabilidad();
        bro.getJugadorActual().restarVida();
    }


    public void actualizarEstado() {
        if (contadorDeFramesTranscurridos==duracionEnFramesDeLaAnimacion){
            bro.setEstado(new EstadoBroApareciendo(bro));
        }  
    }

    public void visitEscalera(Escalera escalera){}

    public void visitEnemigoCongelable(EnemigoCongelable enemigo){}
}

package Sonido;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

import java.io.File;
//import javax.sound.sampled.FloatControl;


public class ReproductorDeSonido {
    private Clip clip; 

    public ReproductorDeSonido(){
        clip=null;

    }

    public void cargarSonido(String ruta){
        try{
            File archivoSonido= new File(ruta);

            AudioInputStream audioInputStream= AudioSystem.getAudioInputStream(archivoSonido);
            clip= AudioSystem.getClip();
            clip.open(audioInputStream);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void reproducir(){
        if(clip!= null){
            clip.setFramePosition(0);
            clip.start();
            clip.stop();
        }
    }

    public void detener(){
        if(clip != null&& clip.isRunning()){
            clip.stop();
            clip=null;
        }
    }

    public void reproducirEnBucle() {
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.stop();
        }
    }

    // public void setVolumen(float volumen) { // valor entre 0.0 y 1.0
    //     if (clip != null) {
    //         FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
    //         float dB = (float) (Math.log(volumen == 0 ? 0.0001 : volumen) / Math.log(10) * 20);
    //         control.setValue(dB);
    //     }
    // }
}


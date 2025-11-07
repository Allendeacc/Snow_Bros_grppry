package Sonido;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import java.io.File;
//import javax.sound.sampled.FloatControl;
import java.util.HashMap;
import java.util.Map;


public class ReproductorDeSonido {

    private Map<String, Clip> sonidos = new HashMap<>();

    public ReproductorDeSonido(){}

    public void cargarSonido(String nombre, String ruta) {
        // try {
        //     File archivoSonido = new File(ruta);
        //     AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(archivoSonido);
        //     Clip clip = AudioSystem.getClip();
        //     clip.open(audioInputStream);
        //     sonidos.put(nombre, clip);
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }
    }

    public void reproducir(String nombre, boolean enBucle) {
        // Clip clip = sonidos.get(nombre);
        // if (clip != null) {
        //     clip.setFramePosition(0);
        //     if (enBucle)
        //         clip.loop(Clip.LOOP_CONTINUOUSLY);
        //     else{
        //         clip.start();
        //     }
                
        // }
    }

    public void eliminarClip(String nombre) {
        Clip clip = sonidos.remove(nombre);
        if (clip != null) {
            if (clip.isRunning())
                clip.stop();
            clip.flush();
            clip.close();
        }
    }

    public void eliminarTodos() {
        for (Clip clip : sonidos.values()) {
            if (clip.isRunning())
                clip.stop();
            clip.flush();
            clip.close();
        }
        sonidos.clear();
    }

    //private Clip clip; 

    // public void cargarSonido(String ruta){
    //     try{
    //         File archivoSonido= new File(ruta);

    //         AudioInputStream audioInputStream= AudioSystem.getAudioInputStream(archivoSonido);
    //         clip= AudioSystem.getClip();
    //         clip.open(audioInputStream);
    //     }
    //     catch(Exception e){
    //         e.printStackTrace();
    //     }
    // }

    // public void reproducir(){
    //     if(clip!= null){
    //         clip.setFramePosition(0);
    //         clip.start();
    //     }
    // }

    // public void detenerYEliminarClip(){
    //      if (clip != null && clip.isRunning()) { 
    //         clip.stop();  
    //         clip.flush();  
    //         clip.close();  
    //         clip = null;
    //     }
    // }

    // public void eliminarClip(){
    //      if (clip != null && clip.isRunning()) { 
    //         clip.flush();  
    //         clip.close();  
    //         clip = null;
    //     }
    // }

    // public void reproducirEnBucle() {
    //     if (clip != null) {
    //         clip.loop(Clip.LOOP_CONTINUOUSLY);
    //         //clip.stop();
    //     }
    // }

    // public void setVolumen(float volumen) { // valor entre 0.0 y 1.0
    //     if (clip != null) {
    //         FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
    //         float dB = (float) (Math.log(volumen == 0 ? 0.0001 : volumen) / Math.log(10) * 20);
    //         control.setValue(dB);
    //     }
    // }
}


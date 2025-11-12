package Sonido;

import javax.sound.sampled.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class ReproductorDeSonido {

    private static final float VOLUMEN_BASE = 0.4f;
    private static final float PASO_VOLUMEN = 0.05f;
    
    private final Map<String, Clip> sonidos = new HashMap<>();
    private float volumenActual;
    private float volumenPrevio;

    public ReproductorDeSonido() {
        this.volumenActual = VOLUMEN_BASE;
        this.volumenPrevio = volumenActual;
    }

    public void cargarSonido(String nombre, String ruta) {
        try {
            File archivoSonido = new File(ruta);
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(archivoSonido);

            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);

            ajustarVolumen(clip, volumenActual);
            sonidos.put(nombre, clip);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void reproducir(String nombre, boolean enBucle) {
        Clip clip = sonidos.get(nombre);
        if (clip == null) return;

        clip.setFramePosition(0);
        if (enBucle)
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        else
            clip.start();
    }

    public void eliminarClip(String nombre) {
        Clip clip = sonidos.remove(nombre);
        if (clip == null) return;

        detenerYCerrar(clip);
    }

    public void eliminarTodos() {
        for (Clip clip : sonidos.values()) {
            detenerYCerrar(clip);
        }
        sonidos.clear();
    }

    public void mutearSonidos() {
        volumenPrevio = volumenActual;
        volumenActual = 0f;
        aplicarNuevoVolumen();
    }

    public void desmutearSonidos() {
        volumenActual = volumenPrevio;
        aplicarNuevoVolumen();
    }

    public void aumentarVolumen() {
        if (volumenActual + PASO_VOLUMEN <= 1f) {
            volumenActual += PASO_VOLUMEN;
            aplicarNuevoVolumen();
        }
    }

    public void bajarVolumen() {
        if (volumenActual - PASO_VOLUMEN >= 0f) {
            volumenActual -= PASO_VOLUMEN;
            aplicarNuevoVolumen();
        }
    }

    public float getVolumenActual() {
        return volumenActual;
    }

    private void aplicarNuevoVolumen() {
        for (Clip clip : sonidos.values()) {
            ajustarVolumen(clip, volumenActual);
        }
    }

    private void ajustarVolumen(Clip clip, float volumen) {
        FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
        control.setValue(20f * (float) Math.log10(volumen));
    }

    private void detenerYCerrar(Clip clip) {
        if (clip.isRunning())
            clip.stop();
        clip.flush();
        clip.close();
    }
}

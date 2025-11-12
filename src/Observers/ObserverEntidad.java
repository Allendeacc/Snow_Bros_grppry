package Observers;

import Entidades.Entidad;
import Grafica.AdaptadorPosicionPixel;
import Grafica.ConstantesVista;
import Utilities.Pair;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JPanel;


public class ObserverEntidad extends ObserverGrafico{

    protected String texturaPrevia;
    protected JPanel panelNivel;
    protected Pair<Integer,Integer> escalado;

    protected Entidad entidadObservada;

    public ObserverEntidad(Entidad entidadObservada, JPanel panelNivel){
        super();
        this.entidadObservada = entidadObservada;
        escalado = new Pair<>(ConstantesVista.TAMANIO_TILES, ConstantesVista.TAMANIO_TILES);
        actualizar();
        texturaPrevia = "";
        this.panelNivel = panelNivel;
    }

    private String obtenerTexturaActual(){
        return entidadObservada.getSkin().getTexturaActual();
    }
    
    private void acomodarPosicionYTamanio(){
        int posicionEnX = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosition().getFirst(), escalado.getFirst()/2);
		int posicionEnY = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosition().getSecond(), escalado.getSecond()/2);
		int ancho = getIcon().getIconWidth();
		int alto = getIcon().getIconHeight();
		setBounds(posicionEnX, posicionEnY, ancho, alto);
    }

    public void actualizar() {
        if (eliminado) return;

        if (!obtenerTexturaActual().equals(texturaPrevia)){
            ImageIcon icono = new ImageIcon(obtenerTexturaActual());
            Image imagenEscalada = icono.getImage().getScaledInstance(escalado.getFirst(), escalado.getSecond(), Image.SCALE_DEFAULT);
            Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
            setIcon(iconoImagenEscalada);
            texturaPrevia = obtenerTexturaActual();
        }
        acomodarPosicionYTamanio();
	}

    public void eliminarse(){
        setIcon(new ImageIcon());
        panelNivel.remove(this);
        eliminado = true;
    }

    public void setEscalado(Pair<Integer,Integer> escalado){
        this.escalado = escalado;
    }
}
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

    public void actualizar() {
        if (eliminado) return;
        // Actualiza la imagen
        String clave = entidadObservada.getClaveEstado() + "-" + entidadObservada.getDireccion();
		String texturaActual = entidadObservada.getSkin().getTexturas(clave);

        if (texturaActual != texturaPrevia){
            ImageIcon icono = new ImageIcon(texturaActual);
            Image imagenEscalada = icono.getImage().getScaledInstance(escalado.getFirst(), escalado.getSecond(), Image.SCALE_DEFAULT);
            Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
            setIcon(iconoImagenEscalada);
            texturaPrevia = texturaActual;
        }

        // Actualiza la posicion y el tamaño
        int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosition().getFirst(), ConstantesVista.TAMANIO_TILES/2);
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosition().getSecond(), ConstantesVista.TAMANIO_TILES/2);
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto); // acomodar posiciones
	}

    public void eliminarse(){
        setIcon(new ImageIcon());
        panelNivel.remove(this);
        eliminado= true;
    }

    public void setEscalado(Pair<Integer,Integer> escalado){
        this.escalado = escalado;
    }
}
package Observers;

import Entidades.Entidad;
import Grafica.AdaptadorPosicionPixel;
import Grafica.ConstantesVista;
import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class ObserverJefe extends ObserverEntidad{
    
    public ObserverJefe(Entidad entidadObservada, JPanel panelNivel) {
        super(entidadObservada, panelNivel);
    }

    public void actualizar(){
        // Actualiza la imagen
        String clave = entidadObservada.getClaveEstado() + "-" + entidadObservada.getDireccion();
		String texturaActual = entidadObservada.getSkin().getTexturas(clave);

        if (texturaActual != texturaPrevia){
            ImageIcon icono = new ImageIcon(texturaActual);
            Image imagenEscalada = icono.getImage().getScaledInstance(ConstantesVista.TAMANIO_TILES, ConstantesVista.TAMANIO_TILES, Image.SCALE_DEFAULT);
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
}

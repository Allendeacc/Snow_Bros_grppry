package Observers;

import Entidades.Entidad;
import Grafica.AdaptadorPosicionPixel;
import Grafica.ConstantesVista;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class ObserverEntidad extends ObserverGrafico{

    private String texturaPrevia;

    protected Entidad entidadObservada;

    public ObserverEntidad(Entidad entidadObservada){
        super();
        this.entidadObservada = entidadObservada;
        actualizar();
        texturaPrevia = "";
    }

    public void actualizar() {
        // Actualiza la imagen
        String clave = entidadObservada.getEstado() + "-" + entidadObservada.getDireccion();
		String texturaActual = entidadObservada.getSkin().getTexturas(clave); // TODO PONE EL GIFT

        if (texturaActual != texturaPrevia){
            ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource(texturaActual)); //puede ser un metodo privado
            Image imagenEscalada = icono.getImage().getScaledInstance(ConstantesVista.TAMANIO_TILES, ConstantesVista.TAMANIO_TILES, Image.SCALE_DEFAULT); //la relacion esta gaga, no sabemos cual es pero funciona
            Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
            setIcon(iconoImagenEscalada);
            texturaPrevia = texturaActual;
        }


        // Actualiza la posicion y el tamaño
        int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosition().getFirst());
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosition().getSecond());
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto); // acomodar posiciones
	}

    public void eliminarse(){
        getParent().remove(this);
    }
}
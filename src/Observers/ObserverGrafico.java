package Observers;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import Entidades.Entidad;
import Grafica.AdaptadorPosicionPixel;

public class ObserverGrafico extends JLabel implements Observer{

    protected Entidad entidadObservada;

    public ObserverGrafico(Entidad entidadObservada){
        super();
        this.entidadObservada = entidadObservada;
        actualizar();
    }

    public void actualizar() {
        // Actualiza la imagen
		String texturaActual = entidadObservada.getSkin().getTexturaActual(); // TO DO
		ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource(texturaActual)); // del profe
		setIcon(icono);

        // Actualiza la posicion y el tamaño
        int x = AdaptadorPosicionPixel.transformar_x(entidadObservada.getPosition()[0]);
		int y = AdaptadorPosicionPixel.transformar_y(entidadObservada.getPosition()[1]);
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto); // acomodar posiciones
	}
}
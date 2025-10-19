package Observers;

import Entidades.Entidad;
import Grafica.AdaptadorPosicionPixel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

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
        int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosition().getFirst());
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosition().getSecond());
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto); // acomodar posiciones
	}
}
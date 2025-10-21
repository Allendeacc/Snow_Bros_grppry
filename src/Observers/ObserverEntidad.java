package Observers;

import Entidades.Entidad;
import Grafica.AdaptadorPosicionPixel;
import javax.swing.ImageIcon;

public class ObserverEntidad extends ObserverGrafico{

    protected Entidad entidadObservada;

    public ObserverEntidad(Entidad entidadObservada){
        super();
        this.entidadObservada = entidadObservada;
        actualizar();
    }

    public void actualizar() {
        // Actualiza la imagen
        System.out.println(entidadObservada.getClass());
		String texturaActual = entidadObservada.getSkin().getTexturas("static-l")[0]; // TODO
        ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource(texturaActual));
        //ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource("Assets/img/dominioclasico/bro/static_right.png")); // del profe
		setIcon(icono);

        // Actualiza la posicion y el tamaño
        int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosition().getFirst());
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosition().getSecond());
		int ancho = this.getIcon().getIconWidth()*2;
		int alto = this.getIcon().getIconHeight()*2;
		setBounds(x, y, ancho, alto); // acomodar posiciones
	}
}
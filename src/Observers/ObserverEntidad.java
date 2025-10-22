package Observers;

import Entidades.Entidad;
import Grafica.AdaptadorPosicionPixel;
import Grafica.ConstantesVista;
import java.awt.Image;
import javax.swing.Icon;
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
        String accion = "static-l";
		String texturaActual = entidadObservada.getSkin().getTexturas(accion)[0]; // TODO
        ImageIcon icono = new ImageIcon(getClass().getClassLoader().getResource(texturaActual)); //puede ser un metodo privado
<<<<<<< HEAD
        Image imagenEscalada = icono.getImage().getScaledInstance(ConstantesVista.TAMANIO_TILES, ConstantesVista.TAMANIO_TILES, Image.SCALE_SMOOTH); //la relacion esta gaga, no sabemos cual es pero funciona
=======
        Image imagenEscalada = icono.getImage().getScaledInstance(entidadObservada.getHitBox()[0], entidadObservada.getHitBox()[1], Image.SCALE_SMOOTH); //la relacion esta gaga, no sabemos cual es pero funciona
>>>>>>> caabe1296e5c515cf0486e3790a4525702140799
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
		setIcon(iconoImagenEscalada);

        // Actualiza la posicion y el tamaño
        int x = AdaptadorPosicionPixel.transformarX(entidadObservada.getPosition().getFirst());
		int y = AdaptadorPosicionPixel.transformarY(entidadObservada.getPosition().getSecond());
		int ancho = this.getIcon().getIconWidth()*2;
		int alto = this.getIcon().getIconHeight()*2;
		setBounds(x, y, ancho, alto); // acomodar posiciones
	}
}
package Observers;

import java.awt.Font;

import javax.swing.ImageIcon;

import Grafica.PanelPantallaNivel;
import Juego.Jugador;

public class ObserverJugador extends ObserverGrafico{

	protected PanelPantallaNivel panelPantallaNivel;
	protected Jugador jugadorObservado;
	
	public ObserverJugador(PanelPantallaNivel panelPantallaNivel, Jugador jugadorObservado) {
		super();
		this.panelPantallaNivel = panelPantallaNivel;
		this.jugadorObservado = jugadorObservado;
		actualizar();
	}
	
	public void actualizar() {
		setText("Vidas: "+jugadorObservado.getVidas()+"\n Puntaje: "+jugadorObservado.getPuntaje());
	}

	public void eliminarse(){
        setIcon(new ImageIcon());
        panelPantallaNivel.remove(this);
    }
}
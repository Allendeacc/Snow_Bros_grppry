package Observers;

import Juego.Jugador;
import Grafica.PanelPantallaNivel;

public class ObserverJugador implements Observer{

	protected PanelPantallaNivel panelPantallaNivel;
	protected Jugador jugadorObservado;
	
	public ObserverJugador(PanelPantallaNivel panelPantallaNivel, Jugador jugadorObservado) {
		this.panelPantallaNivel = panelPantallaNivel;
		this.jugadorObservado = jugadorObservado;
		actualizar();
	}
	
	public void actualizar() {
		setText("Vidas: "+jugadorObservado.getVidas()+"\nPuntaje: "+jugadorObservado.getPuntaje());
	}
}
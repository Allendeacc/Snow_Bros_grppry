package Observers;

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
		String vidas = String.format("%02d", jugadorObservado.getVidas());
		String puntaje = String.format("%05d", jugadorObservado.getPuntaje());
		setText("Vidas: "+vidas+"\n Puntaje: "+puntaje);
	}

	public void eliminarse(){
        setIcon(new ImageIcon());
        panelPantallaNivel.remove(this);
    }
}
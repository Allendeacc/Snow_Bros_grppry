package Observers;

import javax.swing.ImageIcon;

import Grafica.PanelPantallaNivel;

public class ObserverTiempo extends ObserverGrafico{

	protected PanelPantallaNivel panelPantallaNivel;
	protected Jugador jugadorObservado;
	
	public ObserverTiempo(PanelPantallaNivel panelPantallaNivel, Jugador jugadorObservado) {
		super();
		this.panelPantallaNivel = panelPantallaNivel;
		this.jugadorObservado = jugadorObservado;
		actualizar();
	}
	
	public void actualizar() {
		setText(tiempoRestante);
	}

	public void eliminarse(){
        setIcon(new ImageIcon());
        panelPantallaNivel.remove(this);
    }
}
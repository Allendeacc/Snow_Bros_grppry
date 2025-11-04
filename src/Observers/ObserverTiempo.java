package Observers;

import javax.swing.ImageIcon;

import Grafica.PanelPantallaNivel;

public class ObserverTiempo extends ObserverGrafico{

	protected PanelPantallaNivel panelPantallaNivel;
	
	public ObserverTiempo(PanelPantallaNivel panelPantallaNivel) {
		super();
		this.panelPantallaNivel = panelPantallaNivel;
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
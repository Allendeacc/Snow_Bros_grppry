package Observers;

import javax.swing.ImageIcon;

import Grafica.PanelPantallaNivel;
import Juego.Nivel.Nivel;

public class ObserverTiempo extends ObserverGrafico{

	protected PanelPantallaNivel panelPantallaNivel;
    protected Nivel nivelObservado;
	
	public ObserverTiempo(PanelPantallaNivel panelPantallaNivel) {
		super();
		this.panelPantallaNivel = panelPantallaNivel;
	}
	
    @Override
	public void actualizar() {
        nivelObservado.getModoDeJuego().actualizarModoDeJuegoPorTiempo();
        String resultado = String.format("%03d", nivelObservado.getTiempoTranscurrido());
		setText(resultado);
	}

	public void eliminarse(){
        setIcon(new ImageIcon());
        panelPantallaNivel.remove(this);
    }

    public void setNivel(Nivel nivel){
        this.nivelObservado = nivel;
    }
}
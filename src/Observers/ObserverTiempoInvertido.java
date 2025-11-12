package Observers;

import Grafica.PanelPantallaNivel;
import Juego.ConstantesJuego;

public class ObserverTiempoInvertido extends ObserverTiempo{
    public ObserverTiempoInvertido(PanelPantallaNivel panelPantallaNivel){
        super(panelPantallaNivel);
    }

    @Override
	public void actualizar() {
        nivelObservado.getModoDeJuego().actualizarModoDeJuegoPorTiempo();
        String resultado = String.format("%03d", ConstantesJuego.TIEMPO_CONTRARRELOJ - nivelObservado.getTiempoTranscurrido());
		setText(resultado);
	}

}

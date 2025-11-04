package Observers;

import Grafica.PanelPantallaNivel;
import Juego.ConstantesJuego;
import Juego.Nivel.Nivel;

public class ObserverTiempoInvertido extends ObserverTiempo{
    public ObserverTiempoInvertido(PanelPantallaNivel panelPantallaNivel){
        super(panelPantallaNivel);
    }

    @Override
	public void actualizar() {
		setText(ConstantesJuego.TIEMPO_CONTRARRELOJ - nivelObservado.getTiempoTranscurrido());
	}

}

package Grafica;

public class AdaptadorPosicionPixel {
	
	public static int transformarX(int x, int offsetx) {
		return x-offsetx;
	}
	
	// Las coordenadas gráficas se miden de arriba hacia abajo
	public static int transformarY(int y, int offsety) {
		return ConstantesVista.PANEL_ALTO - (y + offsety);
	}
}

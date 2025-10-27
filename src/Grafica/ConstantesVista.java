package Grafica;

public class ConstantesVista {
    public static final int FPS = 30;

    public static final int TAMANIO_ESTANDAR_TILES = 16;
    public static final int ESCALADO_TILES = 3;
    public static final int MAX_FILAS_PANTALLA = 15;
    public static final int MAX_COL_PANTALLA = 16;

    public static final int TAMANIO_TILES = TAMANIO_ESTANDAR_TILES * ESCALADO_TILES;
    public static final int VENTANA_ALTO = TAMANIO_TILES * MAX_FILAS_PANTALLA + 36;
    public static final int VENTANA_ANCHO = TAMANIO_TILES * MAX_COL_PANTALLA + 10;
    public static final int PANEL_ALTO = TAMANIO_TILES * MAX_FILAS_PANTALLA; //TODO cambiar despues para reflejar la torre entera, o sea * cantpisosNivel
    public static final int PANEL_ANCHO = TAMANIO_TILES * MAX_COL_PANTALLA;

    // Constantes Fuentes
    public static final String NOMBRE_FUENTE_LABELS = "Edit Undo BRK";

}

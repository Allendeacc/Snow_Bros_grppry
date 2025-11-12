package Juego;

import Grafica.ConstantesVista;

public class ConstantesJuego {
    // Constantes del Bro
    public static final int VIDAS_INICIALES = 3;
    public static final int DANIO_BASE_BRO = 1;
    public static final int VELOCIDAD_BASE_X_BRO = 5;
    public static final int VELOCIDAD_BASE_Y_BRO = 0;

    // Constantes para los modos de juego
    public static final int TIEMPO_CONTRARRELOJ = 350;
    public static final int PUNTAJE_A_CONSEGUIR_SUPERVIVENCIA = 100000;
    public static final int TIEMPO_HASTA_JEFE_MODO_SUPERVIVENCIA = 15;
    public static final int TIEMPO_HASTA_CALABAZA = 30;

    // Constantes para mecanicas del juego
    public static final int NIVEL_CONGELAMIENTO_MAX = 8;
    public static final int GRAVEDAD = 1;
    public static final int VELOCIDAD_MAXIMA_CAIDA = (-6)*GRAVEDAD;
    public static final int ALTURA_SALTO = 10*GRAVEDAD;
    public static final int TIEMPO_EN_EL_QUE_LOS_ENEMIGOS_NO_PEGAN = 1;
    public static final int PISO_JEFE = 10;
    public static final int VELOCIDAD_BOLA_NIEVE_X = 10; //enemigo convertido en bola de nieve
    public static final int REBOTES_MAXIMOS_BOLA_ENEMIGO = 10;
    public static final int TIEMPO_ESTANDAR_POCION = 5;
    public static final double PROBABILIDAD_SPAWN_POWERUP = 0.15;
    public static final int SEGUNDOS_DE_INVULNERABILIDAD_BRO = 5*ConstantesVista.FPS/2;
}

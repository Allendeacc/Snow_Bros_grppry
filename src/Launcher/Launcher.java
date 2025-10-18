package Launcher;

import java.awt.EventQueue;

import Grafica.ControladorGrafica;
import Juego.Juego;

public class Launcher{

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                ControladorGrafica controlador_grafica = new Grafica();
                Juego juego = new Juego(controlador_grafica);
                controlador_grafica.registrar_controlador_juego(juego);
                juego.configurar();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
package Launcher;

import java.awt.EventQueue;

import Grafica.Grafica;
import Grafica.ControladorGrafica;
import Juego.Juego;

public class Launcher{

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                ControladorGrafica controladorGrafica = new Grafica();
                Juego juego = new Juego(controladorGrafica);
                controladorGrafica.registrarControladorJuego(juego);
                juego.configurar();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
package Grafica;

import javax.swing.JFrame;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import Grafica.ConstantesVista;

import Juego.ControladorJuego;
import Juego.Jugador;
import Juego.Entidad

public class Grafica implements ControladorVistas, ControladorGrafica{
    
    private JFrame ventana;
    private PanelPuntaje panelPuntaje;
    private PanelPrincipal panelPrincipal;
    private PanelNivel panelNivel;
    private PanelPantallaGameOver panelPantallaGameOver;

    private ControladorJuego juego;

    public Grafica(){
        panelPuntaje = new PanelPuntaje(this);
        panelPrincipal = new PanelPrincipal(this);
        panelNivel = new PanelNivel(this);
        configurarVentana();
        registrarOyenteVentana();
    }
    
    protected void configurarVentana(){
        ventana = new JFrame("Snow Bros?");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(false);
        ventana.setSize(ConstantesVista.VENTANA_ANCHO, ConstantesVista.VENTANA_ALTO);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        ventana.setFocusable(true);
    }

    protected void registrarOyenteVentana(){
        ventana.addKeyListener(new KeyAdapter(){
            public void keyPressed(KeyEvent e){
                if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) juego.cambiarDireccionJugador(ConstantesTeclado.IZQUIERDA);
                if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) juego.cambiarDireccionJugador(ConstantesTeclado.ABAJO);
                if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) juego.cambiarDireccionJugador(ConstantesTeclado.DERECHA);
                if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) juego.cambiarDireccionJugador(ConstantesTeclado.ARRIBA);
                if (e.getKeyCode() == KeyEvent.VK_SPACE) juego.atacar();
            }
        });
    }
    
    protected void refrescar(){
        ventana.revalidate();
        ventana.repaint();
    }

    public void accionarInicioJuego(){
        juego.iniciar();
    }

    public void accionarPantallaPuntaje(){
        //TODO
    }

    public void accionarPantallaModoJuego(){
        //TODO
    }

    public void cambiarModoJuego(int modo){
        juego.cambiarModoJuego(modo);
    }

    public void registrarControladorJuego(ControladorJuego controladorJuego){
        juego = controladorJuego;
    }

    public void mostrarPantallaInicial(){
        ventana.setContetPane(panelPrincipal);
        refrescar();
    }

    public void mostrarPantallaPuntaje(){
        ventana.setContetPane(panelPuntaje);
        refrescar();
    }

    public void mostrarPantallaNivel(){
        ventana.setContetPane(panelNivel);
        refrescar();
    }

    public void mostrarPantallaGameOver(){
        ventana.setContetPane(panelPantallaGameOver);
        refrescar();
    }

    public Observer registrarEntidad(Entidad entidad){
        Observer observerEntidad = panelNivel.incorporarEntidad(entidad);
        refrescar();
        return observerEntidad;
    }

    public Observer registrarJugador(Jugador jugador){
        Observer observerJugador = panelNivel.incorporarJugador(jugador);
        refrescar();
        return observerJugador;
    }

}

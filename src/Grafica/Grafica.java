package Grafica;

import javax.swing.JFrame;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import Grafica.ConstantesVista;

import Entidades.Entidad;
import Observers.Observer;
import Juego.Jugador;
import Juego.ControladorJuego;

public class Grafica implements ControladorVistas, ControladorGrafica{
    
    private JFrame ventana;
    private PanelPantallaPuntaje panelPuntaje;
    private PanelPantallaPrincipal panelPrincipal;
    private PanelPantallaNivel panelNivel;
    private PanelPantallaGameOver panelPantallaGameOver;
    private PanelPantallaElegirNivelYModoJuego panelElegirNivelYModoJuego;

    private ControladorJuego juego;

    public Grafica(){
        panelPuntaje = new PanelPantallaPuntaje(this);
        panelPrincipal = new PanelPantallaPrincipal(this);
        panelNivel = new PanelPantallalNivel(this);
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

    public void accionarPantallaPrincipal(){
        juego.iniciar();
    }

    public void accionarPantallaPuntaje(){
        //TODO
    }

    public void accionarPantallaElegirNivel(){
        //TODO
    }

    public void cambiarModoJuego(int modo){
        juego.cambiarModoJuego(modo);
    }

    public void cambiarDominio(String dominio){
        juego.cambiarDominio(dominio);
    }

    public void registrarControladorJuego(ControladorJuego controladorJuego){
        juego = controladorJuego;
    }

    public void mostrarPantallaInicial(){
        ventana.setContentPane(panelPrincipal);
        refrescar();
    }

    public void mostrarPantallaPuntaje(){
        ventana.setContetPane(panelPuntaje);
        refrescar();
    }

    public void mostrarPantallaNivel(){
        ventana.setContentPane(panelNivel);
        refrescar();
    }

    public void mostrarPantallaGameOver(){
        ventana.setContentPane(panelPantallaGameOver);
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

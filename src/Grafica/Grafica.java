package Grafica;

import Entidades.Entidad;
import Juego.ControladorJuego;
import Juego.Jugador;
import Juego.Nivel.Nivel;
import Observers.*;
import Sonido.ReproductorDeSonido;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import javax.swing.JFrame;

public final class Grafica implements ControladorVistas, ControladorGrafica{
    
    private JFrame ventana;
    private PanelPantallaPuntaje panelPuntaje;
    private PanelPantallaPrincipal panelPrincipal;
    private PanelPantallaNivel panelNivel;
    private PanelPantallaGameOver panelPantallaGameOver;
    private PanelPantallaElegirNivelYModoJuego panelElegirNivelYModoJuego;
    private PanelVista panelActual;
    private int nivelActual;
    private ReproductorDeSonido reproductorDeSonido;

    private ControladorJuego juego;

    public Grafica(){
        setearPaneles();
        reproductorDeSonido = new ReproductorDeSonido();
        
        configurarVentana();
        registrarOyenteVentana();
        accionarPantallaPrincipal();

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        try {
            ge.registerFont(Font.createFont(Font.TRUETYPE_FONT, new File("src/Assets/fonts/edit-undo/editundo.ttf")));
        } catch (FontFormatException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void setearPaneles(){
        panelPuntaje = new PanelPantallaPuntaje(this);
        panelPrincipal = new PanelPantallaPrincipal(this);
        panelNivel = new PanelPantallaNivel(this);
        panelPantallaGameOver = new PanelPantallaGameOver(this);
        panelElegirNivelYModoJuego = new PanelPantallaElegirNivelYModoJuego(this);
        panelActual = panelPrincipal;
    }
    
    protected void configurarVentana(){
        ventana = new JFrame("Snow Bros");
        //TODO: setear icono de la ventana
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(true);
        ventana.setSize(ConstantesVista.VENTANA_ANCHO, ConstantesVista.VENTANA_ALTO);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        ventana.setFocusable(true);
        ventana.setBackground(Color.BLACK);
    }

    protected void registrarOyenteVentana(){
        ventana.addKeyListener(new KeyAdapter(){
            public void keyPressed(KeyEvent e){

                if (panelActual == panelNivel){
                    if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT){
                        juego.addTecla(ConstantesTeclado.IZQUIERDA);
                    }
                    if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN){
                        juego.addTecla(ConstantesTeclado.ABAJO);
                    }   
                    if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT){
                        juego.addTecla(ConstantesTeclado.DERECHA);
                    }
                    if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP){
                        juego.addTecla(ConstantesTeclado.ARRIBA);
                    }
                    if (e.getKeyCode() == KeyEvent.VK_SPACE){
                        juego.addTecla(ConstantesTeclado.ATAQUE);
                    }
                    if (e.getKeyCode() == KeyEvent.VK_R){ //debug
                        limpiarPantallaNivel();
                        juego.reiniciarDebug();
                        reintentarNivel();
                        accionarInicioJuego();
                    }
                    if (e.getKeyCode() == KeyEvent.VK_P){ //debug
                        juego.siguientePisoDebug();
                    }
                    if (e.getKeyCode() == KeyEvent.VK_ESCAPE){ //debug
                        reproductorDeSonido.eliminarTodos();
                        limpiarPantallaNivel();
                        juego.reiniciarDebug();
                        mostrarPantallaPrincipal();
                    }
                }

                // teclas de debugeo independientes del panel
                if (e.getKeyCode() == KeyEvent.VK_M){
                    if (reproductorDeSonido.getVolumenActual() == 0){
                        reproductorDeSonido.desmutearSonidos();
                    } else{
                        reproductorDeSonido.mutearSonidos();
                    }
                }
                if (e.getKeyCode() == KeyEvent.VK_PLUS){
                    reproductorDeSonido.aumentarVolumen();
                }
                if (e.getKeyCode() == KeyEvent.VK_MINUS){
                    reproductorDeSonido.bajarVolumen();
                }
            }

            public void keyReleased(KeyEvent e){
                if(panelActual == panelNivel){
                    if(e.getKeyCode()==KeyEvent.VK_A|| e.getKeyCode() == KeyEvent.VK_LEFT){
                        juego.removeTecla(ConstantesTeclado.IZQUIERDA);
                    }
                    if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN){
                        juego.removeTecla(ConstantesTeclado.ABAJO);
                    }   
                    if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT){
                        juego.removeTecla(ConstantesTeclado.DERECHA);
                    }
                    if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP){
                        juego.removeTecla(ConstantesTeclado.ARRIBA);
                    }
                    if (e.getKeyCode() == KeyEvent.VK_SPACE){
                        juego.removeTecla(ConstantesTeclado.ATAQUE);
                    }                    
                }
            }
        });
    }
    
    protected void refrescar(){
        ventana.revalidate();
        ventana.repaint();
    }

    public void accionarInicioJuego(){
        mostrarPantallaNivel();
        juego.iniciar();
    }

    public void accionarPantallaPrincipal(){
        mostrarPantallaPrincipal();
    }

    public void accionarPantallaPuntaje(){
        mostrarPantallaPuntaje();
    }

    public void accionarPantallaElegirNivel(){
        mostrarPantallaElegirNivelYModoJuego();
    }

    public void seleccionarNivel(int nivel){
        nivelActual = nivel;
        panelNivel.setNivelActual(nivel);
        juego.seleccionarNivel(nivel);
    }

    public void cambiarModoJuego(int modo){
        juego.cambiarModoDeJuego(modo);
    }

    public void cambiarDominio(String dominio){
        juego.cambiarDominio(dominio);
    }

    public void registrarControladorJuego(ControladorJuego controladorJuego){
        juego = controladorJuego;
    }

    public void mostrarPantallaElegirNivelYModoJuego(){
        panelActual = panelElegirNivelYModoJuego;
        ventana.setContentPane(panelElegirNivelYModoJuego);
        
        refrescar();
    }
    
    public void mostrarPantallaPrincipal(){
        reproductorDeSonido.cargarSonido("principal","src/Assets/audio/trackInicio.wav");
        reproductorDeSonido.reproducir("principal", true);

        panelActual = panelPrincipal;
        ventana.setContentPane(panelPrincipal);
        refrescar();
    }

    public void mostrarPantallaPuntaje(){
        reproductorDeSonido.eliminarTodos();
        panelActual = panelPuntaje;
        ventana.setContentPane(panelPuntaje);
        refrescar();
    }

    public void mostrarPantallaNivel(){
        reproductorDeSonido.eliminarTodos();
        reproductorDeSonido.cargarSonido("nivel","src/Assets/audio/trackJuego.wav");
        reproductorDeSonido.reproducir("nivel", true);

        panelNivel.reiniciarPiso();
        panelActual = panelNivel;
        ventana.setContentPane(panelNivel);
        refrescar();
    }

    public void mostrarPantallaGameOver(boolean gano){
        reproductorDeSonido.eliminarTodos();

        if(!gano){
            reproductorDeSonido.cargarSonido("gameOver","src/Assets/audio/trackGameOver.wav");
            reproductorDeSonido.reproducir("gameOver", false);
        }
        else{
            reproductorDeSonido.cargarSonido("win","src/Assets/audio/trackGano.wav");
            reproductorDeSonido.reproducir("win", false);
        }
        
        panelActual = panelPantallaGameOver;
        panelPantallaGameOver.displayCondition(gano);
        ventana.setContentPane(panelPantallaGameOver);
        
        refrescar();
    }

    public ObserverEntidad registrarEntidad(Entidad entidad){
        ObserverEntidad observerEntidad = panelNivel.incorporarEntidad(entidad);
        refrescar();

        return observerEntidad;
    }

    public Observer registrarJugador(Jugador jugador){
        Observer observerJugador = panelNivel.incorporarJugador(jugador);
        refrescar();

        return observerJugador;
    }

    public ObserverTiempo registrarReloj(Nivel nivel){
        ObserverTiempo observerTiempo = panelNivel.incorporarReloj();
        observerTiempo.setNivel(nivel);
        refrescar();

        return observerTiempo;
    }

    public ObserverTiempo registrarRelojInvertido(Nivel nivel){
        ObserverTiempo observerTiempo = panelNivel.incorporarRelojInvertido();
        observerTiempo.setNivel(nivel);
        refrescar();

        return observerTiempo;
    }

    public void reintentarNivel(){
        juego.reiniciar();
        panelNivel.setNivelActual(nivelActual);
    }

    public void limpiarPantallaNivel(){
        panelNivel.removeAll();
        panelNivel = new PanelPantallaNivel(this);
    }

    public void actualizarRanking(){
        panelPuntaje.actualizarRanking(juego.getNroModoDeJuegoActual(), juego.getJugadorActual());
        juego.getJugadorActual().reiniciar();
    }

    public void setNombreJugador(String nombre){
        juego.setNombreJugador(nombre);
    }

    public void reproducirSonido(String nombreSonido, boolean enBucle){
        reproductorDeSonido.reproducir(nombreSonido, enBucle);
    }

    public void eliminarSonido(String nombreSonido){
        reproductorDeSonido.eliminarClip(nombreSonido);
    }

    public void cargarSonido(String nombreSonido, String ruta){
        reproductorDeSonido.cargarSonido(nombreSonido,ruta);
    }

    public void siguientePiso(){
        panelNivel.siguientePiso();
    }

    public ObserverEfectos getObserverEfectoAzul(){
        return panelNivel.getObserverEfectoAzul();
    }

    public ObserverEfectos getObserverEfectoVerde(){
        return panelNivel.getObserverEfectoVerde();
    }

    public ObserverEfectos getObserverEfectoRojo(){
        return panelNivel.getObserverEfectoRojo();
    }

    public void reiniciarJugador(){
        juego.reiniciarJugador();
    }
}

package Grafica;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

import Hilos.Hilo;

public class PanelPantallaGameOver extends PanelVista {

    private static final int DELAY_BOTONES_Y_CAMPO_NOMBRE = ConstantesVista.FPS*2; // delay con el que aparecen los botones y el campo de nombre para concordar con la animacion del fondo

    private JLabel fondo;
    private JButton botonReintentar;
    private JButton botonInicio;
    private JTextField campoNombre;
    private boolean condicionDeLlamado;

    protected PanelPantallaGameOver(ControladorVistas controladorVista) {
        super(controladorVista);
        setSize(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        setLayout(null);

        

        agregarBotonInicio();
        agregarBotonReintentar();
        agregarCampoNombre();
    }
    
    protected void agregarImagenFondo(boolean gano){
        if (fondo != null) remove(fondo);
        
        String motivo = gano ? "gano" : "perdio";
        ImageIcon iconoImagen = new ImageIcon("src/Assets/img/fondos/fondo_pantalla_game_over_"+motivo+".gif");
        
        fondo = new JLabel(iconoImagen);
        fondo.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(fondo);
    }

    protected void agregarCampoNombre(){
        campoNombre = new JTextField();
        decorarCampoNombre();
        add(campoNombre);
    }

    protected void agregarBotonReintentar(){
        botonReintentar = new JButton();
        decorarBotonReintentar();
        registrarOyenteBotonReintentar();
        add(botonReintentar);
    }

    protected void agregarBotonInicio(){
        botonInicio = new JButton();
        decorarBotonInicio();
        registrarOyenteBotonInicio();
        add(botonInicio);
    }

    protected void decorarCampoNombre(){
        campoNombre.setBounds((ConstantesVista.PANEL_ANCHO / 2) - 100 ,ConstantesVista.PANEL_ALTO - 160,200,40); 
        campoNombre.setForeground(new Color(186, 229, 249));
        Font fuenteTexto = new Font(ConstantesVista.NOMBRE_FUENTE_LABELS, 0, 24);
        campoNombre.setFont(fuenteTexto);
        campoNombre.setText("Enter a nickname");
        configurarCampoNombre();
        registrarOyentesCampoNombre();
    }    

    protected void configurarCampoNombre(){
        campoNombre.setEditable(true);
        campoNombre.setHorizontalAlignment(JTextField.CENTER);
        campoNombre.setOpaque(false);
        campoNombre.setBorder(null);
        campoNombre.setSelectedTextColor(campoNombre.getForeground());
        campoNombre.setSelectionColor(Color.BLACK);
        campoNombre.setVisible(false);
    }

    protected void decorarBotonReintentar(){
        transparentarBoton(botonReintentar);
		botonReintentar.setBounds((ConstantesVista.PANEL_ANCHO / 2) + 15 ,ConstantesVista.PANEL_ALTO - 90, 200 , 50);
        botonReintentar.setFocusable(false);
        botonReintentar.setVisible(false);

        ImageIcon iconoImagenReintentarNoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_reintentar_nivel_sin_seleccionar.png");
        Image imagenEscaladaReintentarNoSeleccionado = 
            iconoImagenReintentarNoSeleccionado.getImage().getScaledInstance(200, 50, 0);
        Icon iconoImagenEscaladaReintentarNoSeleccionado = 
            new ImageIcon(imagenEscaladaReintentarNoSeleccionado);
        botonReintentar.setIcon(iconoImagenEscaladaReintentarNoSeleccionado);

        ImageIcon iconoImagenReintentarSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_reintentar_nivel_seleccionado.png");
        Image imagenEscaladaReintentarSeleccionado = 
            iconoImagenReintentarSeleccionado.getImage().getScaledInstance(200, 50, 0);
        Icon iconoImagenEscaladaReintentarSeleccionado = 
            new ImageIcon(imagenEscaladaReintentarSeleccionado);
        botonReintentar.setRolloverIcon(iconoImagenEscaladaReintentarSeleccionado);
    }

    protected void decorarBotonInicio(){
        transparentarBoton(botonInicio);
		botonInicio.setBounds((ConstantesVista.PANEL_ANCHO / 2) - 200 ,ConstantesVista.PANEL_ALTO - 90, 200 , 50);
        botonInicio.setFocusable(false);
        botonInicio.setVisible(false);

        ImageIcon iconoImagenInicioNoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_volver_al_menu_sin_seleccionar.png");
        Image imagenEscaladaInicioNoSeleccionado = 
            iconoImagenInicioNoSeleccionado.getImage().getScaledInstance(200, 50, 0);
        Icon iconoImagenEscaladaInicioNoSeleccionado = 
            new ImageIcon(imagenEscaladaInicioNoSeleccionado);
        botonInicio.setIcon(iconoImagenEscaladaInicioNoSeleccionado);

        ImageIcon iconoImagenInicioSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_volver_al_menu_seleccionado.png");
        Image imagenEscaladaInicioSeleccionado = 
            iconoImagenInicioSeleccionado.getImage().getScaledInstance(200, 50, 0);
        Icon iconoImagenEscaladaInicioSeleccionado = 
            new ImageIcon(imagenEscaladaInicioSeleccionado);
        botonInicio.setRolloverIcon(iconoImagenEscaladaInicioSeleccionado);
    }

    protected void registrarOyentesCampoNombre(){
        campoNombre.addMouseListener(new MouseAdapter() {
            private boolean primeraVez = true;
            public void mouseClicked(MouseEvent e) {
                if (primeraVez){
                    campoNombre.setText("");
                    primeraVez = false;
                }
            }
        });
    }

    protected void registrarOyenteBotonReintentar(){
        botonReintentar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                String nombreIngresado = campoNombre.getText();
                if(!nombreIngresado.equals("Enter a nickname")){
                    controladorVista.setNombreJugador(nombreIngresado);
                    controladorVista.actualizarRanking();
                }

				controladorVista.reintentarNivel();
                controladorVista.accionarInicioJuego();
			}
		});
    }

    protected void registrarOyenteBotonInicio(){
        botonInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                String nombreIngresado = campoNombre.getText();
                if(!nombreIngresado.equals("Enter a nickname")){
                    controladorVista.setNombreJugador(nombreIngresado);
                    controladorVista.actualizarRanking();
                }
                if (condicionDeLlamado==false) controladorVista.reiniciarJugador();

				controladorVista.accionarPantallaPrincipal();
			}
		});
    }

    protected void transparentarBoton(JButton boton){
        boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
    }

    public void displayCondition(boolean gano) {

        
        condicionDeLlamado = gano;

        // Resetear visibilidad
        botonInicio.setVisible(false);
        botonReintentar.setVisible(false);
        campoNombre.setVisible(false);


        new Hilo() {
            private int framesTranscurridos = 0;
            public void run(){
                double intervaloAccion = 1000000000/ConstantesVista.FPS;
                double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
                while(framesTranscurridos!=DELAY_BOTONES_Y_CAMPO_NOMBRE){ 
                    framesTranscurridos++;     
                    try {
                        long tiempoRestante = obtenerTiempoRestante(proximoIntervaloAccion);
                        if(tiempoRestante>0){
                            sleep(tiempoRestante);
                        }
                        proximoIntervaloAccion += intervaloAccion;
                    } catch (InterruptedException ex) {
                    }
                }
                if (gano) {
                    botonInicio.setBounds((ConstantesVista.PANEL_ANCHO / 2) - 100 ,ConstantesVista.PANEL_ALTO - 90, 200 , 50);
                    botonReintentar.setVisible(false);
                } else {
                    botonReintentar.setVisible(true);
                    botonInicio.setBounds((ConstantesVista.PANEL_ANCHO / 2) - 200 ,ConstantesVista.PANEL_ALTO - 90, 200 , 50);
                }
                if (fondo != null) {
                    remove(fondo);
                }
                botonInicio.setVisible(true);
                campoNombre.setVisible(true);  
            }
        }.start();
        
        // TODO: Solucionar el problema de que el fondo no se actualiza correctamente al volver a cargar una pantalla de game over
        agregarImagenFondo(gano);

    }
}

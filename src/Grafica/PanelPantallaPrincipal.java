package Grafica;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import Hilos.Hilo;

public class PanelPantallaPrincipal extends PanelVista {
    
    private static final long DELAY_BOTONES = ConstantesVista.FPS*2; // delay con el que aparecen los botones para concordar con la animacion del fondo
    
    private JLabel fondo;
    private JButton botonElegirNivel;
    private JButton botonPuntajes;
    private JButton botonDominioClasico;
    private JButton botonDominioAlternativo;
    private boolean dominioClasico;
    private List<JButton> listaBotones;
    
    public PanelPantallaPrincipal(ControladorVistas controladorVistas){
        super(controladorVistas);
        dominioClasico = true;
        setSize(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        setLayout(null);
        listaBotones = new ArrayList<>();
        
        agregarBotonElegirNivel();
        agregarBotonPuntajes();
        agregarBotonCambiarDominio();

        agregarImagenFondo();
        
        // retrasa la aparicion de los botones para permitir la correcta visualizacion de la animacion inicial
        new Hilo() {
            private int framesTranscurridos = 0;
            public void run(){
                double intervaloAccion = 1000000000/ConstantesVista.FPS;
                double proximoIntervaloAccion = System.nanoTime() + intervaloAccion;
                while(framesTranscurridos!=DELAY_BOTONES){ 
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
                for (JButton boton : listaBotones) {
                    boton.setVisible(true);
                }
            }
        }.start();
 
    }

    protected void agregarImagenFondo(){
        fondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon("src/Assets/img/fondos/fondo_pantalla_principal.gif");
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, Image.SCALE_DEFAULT);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondo.setIcon(iconoImagenEscalada);
        fondo.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(fondo);
    }

    protected void agregarBotonElegirNivel(){
        botonElegirNivel = new JButton();
        decorarBotonElegirNivel();
        registrarOyenteBotonElegirNivel();
        add(botonElegirNivel,0);
        botonElegirNivel.setVisible(false);
        listaBotones.add(botonElegirNivel);
    }

    protected void agregarBotonPuntajes(){
        botonPuntajes = new JButton();
        decorarBotonPuntajes();
        registrarOyenteBotonPuntajes();
        add(botonPuntajes,0);
        botonPuntajes.setVisible(false);
        listaBotones.add(botonPuntajes);
    }

    protected void agregarBotonCambiarDominio(){
        botonDominioClasico = new JButton();
        botonDominioAlternativo = new JButton();

        transparentarBoton(botonDominioClasico);
        transparentarBoton(botonDominioAlternativo);

        // posiciones separadas
        botonDominioClasico.setBounds(20, ConstantesVista.PANEL_ALTO - 140, 100, 100);
        botonDominioAlternativo.setBounds(80, ConstantesVista.PANEL_ALTO - 140, 100, 100);

        decorarBotonDominioClasico(true);   // empieza activo
        decorarBotonDominioAlternativo(false);

        registrarOyenteDominioClasico();
        registrarOyenteDominioAlternativo();

        add(botonDominioClasico,0);
        add(botonDominioAlternativo,0);
        botonDominioClasico.setVisible(false);
        botonDominioAlternativo.setVisible(false);
        listaBotones.add(botonDominioClasico);
        listaBotones.add(botonDominioAlternativo);
    }

    
    protected void decorarBotonElegirNivel(){
        transparentarBoton(botonElegirNivel); 
        botonElegirNivel.setBounds((ConstantesVista.PANEL_ANCHO / 3)-15,(5*ConstantesVista.PANEL_ALTO/6)-20 , 305 , 50); // estos parametros me funcionaron a mi, no se si les sirvan a todos
        botonElegirNivel.setFocusable(false);

        ImageIcon iconoImagenElegirNivelNoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_elegir_nivel_sin_seleccionar.png");
        Image imagenEscaladaElegirNivelNoSeleccionado = 
            iconoImagenElegirNivelNoSeleccionado.getImage().getScaledInstance(295, 45, 0);
        Icon iconoImagenEscaladaElegirNivelNoSeleccionado = 
            new ImageIcon(imagenEscaladaElegirNivelNoSeleccionado);
        botonElegirNivel.setIcon(iconoImagenEscaladaElegirNivelNoSeleccionado);

        ImageIcon iconoImagenElegirNivelSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_elegir_nivel_seleccionado.png");
        Image imagenEscaladaElegirNivelSeleccionado = 
            iconoImagenElegirNivelSeleccionado.getImage().getScaledInstance(295, 45, 0);
        Icon iconoImagenEscaladaElegirNivelSeleccionado = 
            new ImageIcon(imagenEscaladaElegirNivelSeleccionado);
        botonElegirNivel.setRolloverIcon(iconoImagenEscaladaElegirNivelSeleccionado);
    }

    protected void decorarBotonPuntajes(){
        transparentarBoton(botonPuntajes);
        botonPuntajes.setBounds((ConstantesVista.PANEL_ANCHO / 3),(7*ConstantesVista.PANEL_ALTO/8)-5, 275 , 45); // estos parametros me funcionaron a mi, no se si les sirvan a todos
        botonPuntajes.setFocusable(false);

        ImageIcon iconoImagenPuntajesNoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_puntajes_sin_seleccionar.png");
        Image imagenEscaladaPuntajesNoSeleccionado = 
            iconoImagenPuntajesNoSeleccionado.getImage().getScaledInstance(275, 40, 0);
        Icon iconoImagenEscaladaPuntajesNoSeleccionado = 
            new ImageIcon(imagenEscaladaPuntajesNoSeleccionado);
        botonPuntajes.setIcon(iconoImagenEscaladaPuntajesNoSeleccionado);

        ImageIcon iconoImagenPuntajesSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_puntajes_seleccionado.png");
        Image imagenEscaladaPuntajesSeleccionado = 
            iconoImagenPuntajesSeleccionado.getImage().getScaledInstance(275, 40, 0);
        Icon iconoImagenEscaladaPuntajesSeleccionado = 
            new ImageIcon(imagenEscaladaPuntajesSeleccionado);
        botonPuntajes.setRolloverIcon(iconoImagenEscaladaPuntajesSeleccionado);
    }

    protected void registrarOyenteDominioClasico(){
        botonDominioClasico.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if(!dominioClasico){
                    dominioClasico = true;

                    controladorVista.cambiarDominio("Clasico");

                    decorarBotonDominioClasico(true);
                    decorarBotonDominioAlternativo(false);
                }
            }
        });
    }

    protected void registrarOyenteDominioAlternativo(){
        botonDominioAlternativo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if(dominioClasico){
                    dominioClasico = false;

                    controladorVista.cambiarDominio("Alternativo");

                    decorarBotonDominioClasico(false);
                    decorarBotonDominioAlternativo(true);
                }
            }
        });
    }

    protected void registrarOyenteBotonPuntajes(){
        botonPuntajes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVista.accionarPantallaPuntaje();
			}
		});
    }

    protected void registrarOyenteBotonElegirNivel(){
        botonElegirNivel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVista.accionarPantallaElegirNivel();
			}
		});
    }

    protected void transparentarBoton(JButton boton){
        boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
    }

    protected void decorarBotonDominioClasico(boolean activo){
        String ruta = activo ?
            "src/Assets/img/dominioclasico/icono_dominio_clasico.png" :
            "src/Assets/img/dominioclasico/icono_dominio_clasico.png";

        ImageIcon img = new ImageIcon(ruta);
        Image esc = img.getImage().getScaledInstance(ConstantesVista.TAMANIO_TILES, ConstantesVista.TAMANIO_TILES, 0);
        botonDominioClasico.setIcon(new ImageIcon(esc));
    }

    protected void decorarBotonDominioAlternativo(boolean activo){
        String ruta = activo ?
            "src/Assets/img/dominioAlternativo/icono_dominio_alternativo.png" :
            "src/Assets/img/dominioAlternativo/icono_dominio_alternativo.png";

        ImageIcon img = new ImageIcon(ruta);
        Image esc = img.getImage().getScaledInstance(ConstantesVista.TAMANIO_TILES, ConstantesVista.TAMANIO_TILES, 0);
        botonDominioAlternativo.setIcon(new ImageIcon(esc));
    }
}

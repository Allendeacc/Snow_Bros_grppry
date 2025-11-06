package Grafica;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.Timer;

public class PanelPantallaPrincipal extends PanelVista {
    
    private static final int DELAY_BOTONES = 1500; // delay con el que aparecen los botones para concordar con la animacion del fondo
    
    private JLabel fondo;
    private JButton botonElegirNivel;
    private JButton botonPuntajes;
    private JButton botonCambiarDominio;
    private boolean dominioClasico;
    
    public PanelPantallaPrincipal(ControladorVistas controladorVistas){
        super(controladorVistas);
        dominioClasico = true;
        setSize(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        setLayout(null);
        
       

        // retrasa la aparicion de los botones para permitir la correcta visualizacion de la animacion inicial
        new Timer(DELAY_BOTONES, new ActionListener() {
            public void actionPerformed(ActionEvent e){
                agregarBotonElegirNivel();
                agregarBotonPuntajes();
                agregarBotonCambiarDominio();
            }
        }).start();

        agregarImagenFondo();
    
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
    }

    protected void agregarBotonPuntajes(){
        botonPuntajes = new JButton();
        decorarBotonPuntajes();
        registrarOyenteBotonPuntajes();
        add(botonPuntajes,0);
    }

    protected void agregarBotonCambiarDominio(){
        // TODO: implementar como el resto (añadir imagenes y cersiorar el correcto funcionamiento)
        botonCambiarDominio = new JButton();
        decorarBotonCambiarDominio();
        registrarOyenteBotonCambiarDominio();
        add(botonCambiarDominio,0);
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

    protected void decorarBotonCambiarDominio(){
        transparentarBoton(botonCambiarDominio);
        botonCambiarDominio.setBounds(0, ConstantesVista.PANEL_ALTO - 90, 50, 50);
        botonCambiarDominio.setFocusable(false);

        aparienciaBotonCambiarDominioDominioClasico();
    }

    protected void registrarOyenteBotonCambiarDominio(){
        botonCambiarDominio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { 
                if (dominioClasico==true){
                    dominioClasico=false;
                   	controladorVista.cambiarDominio("Alternativo"); 
                    aparienciaBotonCambiarDominioDominioAlternativo();
                }else{
                    dominioClasico=true;
                    controladorVista.cambiarDominio("Clasico");
                    aparienciaBotonCambiarDominioDominioClasico();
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

    protected void aparienciaBotonCambiarDominioDominioClasico(){
        ImageIcon iconoImagenCambiarDominioDominioClasico = 
            new ImageIcon("src/Assets/img/dominioclasico/icono_dominio_clasico.png");
        Image imagenCambiarDominioDominioClasico = 
            iconoImagenCambiarDominioDominioClasico.getImage().getScaledInstance(ConstantesVista.TAMANIO_TILES/2, ConstantesVista.TAMANIO_TILES/2, 0);
        Icon iconoImagenEscaladaCambiarDominioDominioClasico = 
            new ImageIcon(imagenCambiarDominioDominioClasico);
        botonCambiarDominio.setIcon(iconoImagenEscaladaCambiarDominioDominioClasico);
        
        botonCambiarDominio.revalidate();
        botonCambiarDominio.repaint();
    }

    protected void aparienciaBotonCambiarDominioDominioAlternativo(){
        ImageIcon iconoImagenCambiarDominioDominioAlternativo = 
            new ImageIcon("src/Assets/img/dominioAlternativo/icono_dominio_alternativo.png");
        Image imagenEscaladaCambiarDominioDominioAlternativo = 
            iconoImagenCambiarDominioDominioAlternativo.getImage().getScaledInstance(ConstantesVista.TAMANIO_TILES/2, ConstantesVista.TAMANIO_TILES/2, 0);
        Icon iconoImagenEscaladaCambiarDominioDominioAlternativo = 
            new ImageIcon(imagenEscaladaCambiarDominioDominioAlternativo);
        botonCambiarDominio.setIcon(iconoImagenEscaladaCambiarDominioDominioAlternativo);

        botonCambiarDominio.revalidate();
        botonCambiarDominio.repaint();
    }
}

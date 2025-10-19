package Grafica;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class PanelPantallaPrincipal extends PanelVista {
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
        agregarImagenFondo();
        agregarBotonElegirNivel();
        agregarBotonPuntajes();
        agregarBotonCambiarDominio();
    }

    protected void agregarImagenFondo(){
        fondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(getClass().getResource("/Assets/img/fondo_pantalla_principal.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, Image.SCALE_SMOOTH);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondo.setIcon(iconoImagenEscalada);
        fondo.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(fondo);
    }

    protected void agregarBotonElegirNivel(){
        botonElegirNivel = new JButton();
        decorarBotonElegirNivel();
        registrarOyenteBotonElegirNivel();
        add(botonElegirNivel);
    }

    protected void agregarBotonPuntajes(){
        botonPuntajes = new JButton();
        decorarBotonPuntajes();
        registrarOyenteBotonPuntajes();
        add(botonPuntajes);
    }

    protected void agregarBotonCambiarDominio(){
        botonCambiarDominio = new JButton();
        decorarBotonPuntajes();
        registrarOyenteBotonCambiarDominio();
        add(botonCambiarDominio);
    }
    
    protected void decorarBotonElegirNivel(){
        //transparentarBoton(botonElegirNivel); SACAR LOS COMENTARIOS ESTOS ES UNA PRUEBA
        botonElegirNivel.setBounds((ConstantesVista.PANEL_ANCHO / 4) - 130 ,ConstantesVista.PANEL_ALTO - 90, 260 , 50);
    }

    protected void decorarBotonPuntajes(){
        //transparentarBoton(botonPuntajes);
        botonPuntajes.setBounds(2*(ConstantesVista.PANEL_ANCHO / 4) - 130 ,ConstantesVista.PANEL_ALTO - 90, 260 , 50);
    }

    protected void decorarBotonCambiarDominio(){
        //transparentarBoton(botonCambiarDominio);
        botonCambiarDominio.setBounds(3*(ConstantesVista.PANEL_ANCHO / 4) - 130 ,ConstantesVista.PANEL_ALTO - 90, 260 , 50);
    }

    protected void registrarOyenteBotonCambiarDominio(){
        botonCambiarDominio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { 
                if (dominioClasico==true){
                    dominioClasico=false;
                   	controladorVista.cambiarDominio("Alternativo"); 
                }else{
                    dominioClasico=true;
                    controladorVista.cambiarDominio("Clasico");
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
}

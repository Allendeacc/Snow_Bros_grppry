package Grafica;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class PanelPantallaGameOver extends PanelVista {

    private JLabel fondo;
    private JButton botonReintentar;
    private JButton botonInicio;

    protected PanelPantallaGameOver(ControladorVistas controladorVista) {
        super(controladorVista);
        setSize(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        setLayout(null);
        agregarBotonReintentar();
        agregarBotonInicio();
        agregarImagenFondo();
    }
    
    protected void agregarImagenFondo(){
        fondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(getClass().getResource("/Assets/img/fondos/fondo_pantalla_game_over.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, Image.SCALE_SMOOTH);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondo.setIcon(iconoImagenEscalada);
        fondo.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(fondo);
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

    protected void decorarBotonReintentar(){
        transparentarBoton(botonReintentar);
		botonReintentar.setBounds((ConstantesVista.PANEL_ANCHO / 2) - 100 ,ConstantesVista.PANEL_ALTO - 150, 200 , 50);
    }

    protected void decorarBotonInicio(){
        transparentarBoton(botonInicio);
		botonInicio.setBounds((ConstantesVista.PANEL_ANCHO / 2) - 130 ,ConstantesVista.PANEL_ALTO - 90, 260 , 50);
    }

    protected void registrarOyenteBotonReintentar(){
        botonReintentar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVista.reintentarNivel();
			}
		});
    }

    protected void registrarOyenteBotonInicio(){
        botonInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVista.accionarPantallaPrincipal();
			}
		});
    }

    protected void transparentarBoton(JButton boton){
        boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
    }
}

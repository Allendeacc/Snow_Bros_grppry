package Grafica;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class PanelPantallaElegirNivelYModoJuego extends PanelVista{
    private JLabel fondo;
    private JButton[] botonesNiveles;
    private JButton botonVolverAlInicio;
    private JButton[] botonesModoJuego;

    public PanelPantallaElegirNivelYModoJuego(ControladorVistas controladorVista){
        super(controladorVista);
        setSize(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        setLayout(null);
        agregarBotonVolverAlInicio();
        agregarBotonesModoJuego();
        agregarBotonesNiveles();
        agregarImagenFondo();
    }

    protected void agregarImagenFondo(){
        fondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(getClass().getResource("/Assets/img/fondo_pantalla_elegir_nivel_y_modo_juego.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, Image.SCALE_SMOOTH);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondo.setIcon(iconoImagenEscalada);
        fondo.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(fondo);
    }

    protected void agregarBotonesModoJuego(){
        botonesModoJuego = new JButton[] {new JButton(), new JButton(), new JButton()};
        decorarBotonesModoJuego();
        registrarOyentesBotonesModoJuego();
        for (JButton boton : botonesModoJuego) add(boton);
    }

    protected void agregarBotonVolverAlInicio(){
        botonVolverAlInicio = new JButton();
        decorarBotonVolverAlInicio();
        registrarOyenteBotonVolverAlInicio();
        add(botonVolverAlInicio);
    }

    protected void agregarBotonesNiveles(){
        botonesNiveles = new JButton[] {new JButton(), new JButton()};
        decorarBotonesNiveles();
        registrarOyentesBotonesNiveles();
        for (JButton boton : botonesNiveles) add(boton);
    }

    protected void decorarBotonesModoJuego(){
        transparentarBoton(botonesModoJuego[0]);
        botonesModoJuego[0].setBounds(2*(ConstantesVista.PANEL_ANCHO / 5),ConstantesVista.PANEL_ALTO - 500, 260 , 50);
        transparentarBoton(botonesModoJuego[1]);
        botonesModoJuego[1].setBounds(3*(ConstantesVista.PANEL_ANCHO / 5),ConstantesVista.PANEL_ALTO - 500, 260 , 50);
        transparentarBoton(botonesModoJuego[2]);
        botonesModoJuego[2].setBounds(4*(ConstantesVista.PANEL_ANCHO / 5),ConstantesVista.PANEL_ALTO - 500, 260 , 50);
    }

    protected void decorarBotonVolverAlInicio(){
        transparentarBoton(botonVolverAlInicio);
        botonVolverAlInicio.setBounds((ConstantesVista.PANEL_ANCHO / 2) - 130 ,ConstantesVista.PANEL_ALTO - 90, 260 , 50);
    }

    protected void decorarBotonesNiveles(){
        transparentarBoton(botonesNiveles[0]);
        botonesNiveles[0].setBounds((ConstantesVista.PANEL_ANCHO / 4) - 130 ,ConstantesVista.PANEL_ALTO - 300, 260 , 50);
        transparentarBoton(botonesNiveles[1]);
        botonesNiveles[1].setBounds(3*(ConstantesVista.PANEL_ANCHO / 4) - 130 ,ConstantesVista.PANEL_ALTO - 300, 260 , 50);
    }

    protected void registrarOyentesBotonesModoJuego(){
        // El modo se define como 0 => Clasico, 1 => Contrarreloj, 2 => Supervivencia
        int modo = 0;
        for (JButton boton : botonesModoJuego) {
            int indiceModo = modo;
            boton.addActionListener(new ActionListener() {
			    public void actionPerformed(ActionEvent e) {
                    controladorVista.cambiarModoJuego(indiceModo);
			    }  
		    });
            modo++;
        }
    }

    protected void registrarOyenteBotonVolverAlInicio(){
        botonVolverAlInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			controladorVista.accionarPantallaPrincipal();
			}
		});
    }

    protected void registrarOyentesBotonesNiveles(){
        for (int nivel = 0; nivel<botonesNiveles.length; nivel++){
                int indiceNivel = nivel+1;
                botonesNiveles[nivel].addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    controladorVista.seleccionarNivel(indiceNivel);
                    controladorVista.accionarInicioJuego();
                }
            });
        }
    }

    protected void transparentarBoton(JButton boton){
        //boton.setOpaque(false);
		//boton.setContentAreaFilled(false);
		//boton.setBorderPainted(false);
    }

}

package Grafica;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JToggleButton;

public class PanelPantallaElegirNivelYModoJuego extends PanelVista{
    private JLabel fondo;
    private JButton[] botonesNiveles;
    private JButton botonVolverAlInicio;
    private JToggleButton[] botonesModoJuego;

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
        ImageIcon iconoImagen = new ImageIcon(getClass().getResource("/Assets/img/fondos/fondo_pantalla_elegir_nivel_y_modo_juego.gif"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, 0);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondo.setIcon(iconoImagenEscalada);
        fondo.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(fondo);
    }

    protected void agregarBotonesModoJuego(){
        botonesModoJuego = new JToggleButton[] {new JToggleButton(), new JToggleButton(), new JToggleButton()};
        ButtonGroup grupoBotonesModoJuego = new ButtonGroup();
        configurarYDecorarBotonesModoJuego();
        registrarOyentesBotonesModoJuego();
        for (JToggleButton boton : botonesModoJuego){
            add(boton);
            grupoBotonesModoJuego.add(boton);
        }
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

    protected void configurarYDecorarBotonesModoJuego(){
        // Configuracion boton Modo Clasico

        transparentarBoton(botonesModoJuego[0]);
        botonesModoJuego[0].setBounds(ConstantesVista.PANEL_ANCHO-300, 120, 270, 50);
        ImageIcon iconoImagenClasicoNoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_modo_clasico_sin_seleccionar.png");
        Image imagenEscaladaClasicoNoSeleccionado = 
            iconoImagenClasicoNoSeleccionado.getImage().getScaledInstance(250, 40, 1);
        Icon iconoImagenEscaladaClasicoNoSeleccionado = 
            new ImageIcon(imagenEscaladaClasicoNoSeleccionado);
        botonesModoJuego[0].setIcon(iconoImagenEscaladaClasicoNoSeleccionado);
        ImageIcon iconoImagenClasicoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_modo_clasico_seleccionado.png");
        Image imagenEscaladaClasicoSeleccionado = 
            iconoImagenClasicoSeleccionado.getImage().getScaledInstance(250, 40, 1);
        Icon iconoImagenEscaladaClasicoSeleccionado = 
            new ImageIcon(imagenEscaladaClasicoSeleccionado);
        botonesModoJuego[0].setPressedIcon(iconoImagenEscaladaClasicoSeleccionado);
        botonesModoJuego[0].setSelectedIcon(iconoImagenEscaladaClasicoSeleccionado);
        botonesModoJuego[0].setRolloverIcon(iconoImagenEscaladaClasicoSeleccionado);
        botonesModoJuego[0].setSelected(true);

        // Configuracion boton Modo Supervivencia

        transparentarBoton(botonesModoJuego[1]);
        botonesModoJuego[1].setBounds(20,70, 370 , 50);
        ImageIcon iconoImagenSupervivenciaNoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_modo_supervivencia_sin_seleccionar.png");
        Image imagenEscaladaSupervivenciaNoSeleccionado = 
            iconoImagenSupervivenciaNoSeleccionado.getImage().getScaledInstance(350, 40, 1);
        Icon iconoImagenEscaladaSupervivenciaNoSeleccionado = 
            new ImageIcon(imagenEscaladaSupervivenciaNoSeleccionado);
        botonesModoJuego[1].setIcon(iconoImagenEscaladaSupervivenciaNoSeleccionado);
        ImageIcon iconoImagenSupervivenciaSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_modo_supervivencia_seleccionado.png");
        Image imagenEscaladaSupervivenciaSeleccionado = 
            iconoImagenSupervivenciaSeleccionado.getImage().getScaledInstance(350, 40, 1);
        Icon iconoImagenEscaladaSupervivenciaSeleccionado = 
            new ImageIcon(imagenEscaladaSupervivenciaSeleccionado);
        botonesModoJuego[1].setPressedIcon(iconoImagenEscaladaSupervivenciaSeleccionado);
        botonesModoJuego[1].setSelectedIcon(iconoImagenEscaladaSupervivenciaSeleccionado);
        botonesModoJuego[1].setRolloverIcon(iconoImagenEscaladaSupervivenciaSeleccionado);

        // Configuracion boton Modo Contrarreloj

        transparentarBoton(botonesModoJuego[2]);
        botonesModoJuego[2].setBounds(20,170, 370 , 50);
        ImageIcon iconoImagenContrarrelojNoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_modo_contrarreloj_sin_seleccionar.png");
        Image imagenEscaladaContrarrelojNoSeleccionado = 
            iconoImagenContrarrelojNoSeleccionado.getImage().getScaledInstance(350, 40, 1);
        Icon iconoImagenEscaladaContrarrelojNoSeleccionado = 
            new ImageIcon(imagenEscaladaContrarrelojNoSeleccionado);
        botonesModoJuego[2].setIcon(iconoImagenEscaladaContrarrelojNoSeleccionado);
        ImageIcon iconoImagenContrarrelojSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_modo_contrarreloj_seleccionado.png");
        Image imagenEscaladaContrarrelojSeleccionado = 
            iconoImagenContrarrelojSeleccionado.getImage().getScaledInstance(350, 40, 1);
        Icon iconoImagenEscaladaContrarrelojSeleccionado = 
            new ImageIcon(imagenEscaladaContrarrelojSeleccionado);
        botonesModoJuego[2].setPressedIcon(iconoImagenEscaladaContrarrelojSeleccionado);
        botonesModoJuego[2].setSelectedIcon(iconoImagenEscaladaContrarrelojSeleccionado);
        botonesModoJuego[2].setRolloverIcon(iconoImagenEscaladaContrarrelojSeleccionado);
    }

    protected void decorarBotonVolverAlInicio(){
        transparentarBoton(botonVolverAlInicio);
        botonVolverAlInicio.setBounds((ConstantesVista.PANEL_ANCHO - 60), 5, 40 , 40);
        ImageIcon iconoImagenVolverAlInicioNoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_volver_al_inicio_sin_seleccionar.png");
        Image imagenEscaladaVolverAlInicioNoSeleccionado = 
            iconoImagenVolverAlInicioNoSeleccionado.getImage().getScaledInstance(30, 30, 1);
        Icon iconoImagenEscaladaVolverAlInicioNoSeleccionado = 
            new ImageIcon(imagenEscaladaVolverAlInicioNoSeleccionado);
        botonVolverAlInicio.setIcon(iconoImagenEscaladaVolverAlInicioNoSeleccionado);
        ImageIcon iconoImagenVolverAlInicioSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_volver_al_inicio_seleccionado.png");
        Image imagenEscaladaVolverAlInicioSeleccionado = 
            iconoImagenVolverAlInicioSeleccionado.getImage().getScaledInstance(30, 30, 1);
        Icon iconoImagenEscaladaVolverAlInicioSeleccionado = 
            new ImageIcon(imagenEscaladaVolverAlInicioSeleccionado);
        botonVolverAlInicio.setRolloverIcon(iconoImagenEscaladaVolverAlInicioSeleccionado);
    }

    protected void decorarBotonesNiveles(){
        // Boton Nivel 1

        transparentarBoton(botonesNiveles[0]);
        botonesNiveles[0].setBounds((ConstantesVista.PANEL_ANCHO / 4) - 130 ,ConstantesVista.PANEL_ALTO - 300, 260 , 50);
        ImageIcon iconoImagenNivel1NoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_nivel_1_sin_seleccionar.png");
        Image imagenEscaladaNivel1NoSeleccionado = 
            iconoImagenNivel1NoSeleccionado.getImage().getScaledInstance(240, 40, 1);
        Icon iconoImagenEscaladaNivel1NoSeleccionado = 
            new ImageIcon(imagenEscaladaNivel1NoSeleccionado);
        botonesNiveles[0].setIcon(iconoImagenEscaladaNivel1NoSeleccionado);
        ImageIcon iconoImagenNivel1Seleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_nivel_1_seleccionado.png");
        Image imagenEscaladaNivel1Seleccionado = 
            iconoImagenNivel1Seleccionado.getImage().getScaledInstance(240, 40, 1);
        Icon iconoImagenEscaladaNivel1Seleccionado = 
            new ImageIcon(imagenEscaladaNivel1Seleccionado);
        botonesNiveles[0].setRolloverIcon(iconoImagenEscaladaNivel1Seleccionado);
        
        // Boton Nivel 2

        transparentarBoton(botonesNiveles[1]);
        botonesNiveles[1].setBounds(3*(ConstantesVista.PANEL_ANCHO / 4) - 130 ,ConstantesVista.PANEL_ALTO - 300, 260 , 50);
        ImageIcon iconoImagenNivel2NoSeleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_nivel_2_sin_seleccionar.png");
        Image imagenEscaladaNivel2NoSeleccionado = 
            iconoImagenNivel2NoSeleccionado.getImage().getScaledInstance(240, 40, 1);
        Icon iconoImagenEscaladaNivel2NoSeleccionado = 
            new ImageIcon(imagenEscaladaNivel2NoSeleccionado);
        botonesNiveles[1].setIcon(iconoImagenEscaladaNivel2NoSeleccionado);
        ImageIcon iconoImagenNivel2Seleccionado = 
            new ImageIcon("src/Assets/img/botones/boton_nivel_2_seleccionado.png");
        Image imagenEscaladaNivel2Seleccionado = 
            iconoImagenNivel2Seleccionado.getImage().getScaledInstance(240, 40, 1);
        Icon iconoImagenEscaladaNivel2Seleccionado = 
            new ImageIcon(imagenEscaladaNivel2Seleccionado);
        botonesNiveles[1].setRolloverIcon(iconoImagenEscaladaNivel2Seleccionado);
    }

    protected void registrarOyentesBotonesModoJuego(){
        // El modo se define como 0 => Clasico, 1 => Contrarreloj, 2 => Supervivencia
        int modo = 0;
        for (JToggleButton boton : botonesModoJuego) {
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

    protected void transparentarBoton(JToggleButton boton){
        boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
        boton.setFocusPainted(false);
    }
    protected void transparentarBoton(JButton boton){
        boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
        boton.setFocusPainted(false);
    }
}

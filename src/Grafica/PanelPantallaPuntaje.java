package Grafica;

import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;

import Juego.Jugador;
import Parser.Ranking;
import Utilities.Pair;

public class PanelPantallaPuntaje extends PanelVista{

    private static final String nombreFuente = "Serif";
    private static final int tamanioFuente = 20;
    private static final Color colorFuente =  Color.GRAY;

    private JLabel fondo;
    private Ranking[] ranking;
    private JButton botonVolverAlInicio;
    private JTextArea labelClasico;
    private JTextArea labelSupervivencia;
    private JTextArea labelContrarreloj;

    public PanelPantallaPuntaje(ControladorVistas controladorVista) {
        super(controladorVista);
        setSize(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        setLayout(null);
        ranking = new Ranking[3];
        ranking[0] = new Ranking("src/Assets/rankings/clasico.txt");
        ranking[1] = new Ranking("src/Assets/rankings/supervivencia.txt");
        ranking[2] = new Ranking("src/Assets/rankings/contrarreloj.txt");
        labelClasico = new JTextArea(); 
        labelSupervivencia = new JTextArea();
        labelContrarreloj = new JTextArea();
        cargarRankingActual();
        configurarLabels();
        agregarBotonVolverAlInicio();
        agregarImagenFondo();
 
    }

    private void configurarLabels(){
        labelClasico.setVisible(true);
        labelSupervivencia.setVisible(true);
        labelContrarreloj.setVisible(true);
        
        labelClasico.setBounds(20, 100, ConstantesVista.PANEL_ANCHO, 200);
        labelSupervivencia.setBounds(20, 300, ConstantesVista.PANEL_ANCHO, 200);
        labelContrarreloj.setBounds(20, 520, ConstantesVista.PANEL_ANCHO, 200);

        Font fuenteLabels = new Font(nombreFuente, Font.BOLD, tamanioFuente);

        labelClasico.setFont(fuenteLabels);
        labelSupervivencia.setFont(fuenteLabels);
        labelContrarreloj.setFont(fuenteLabels);

        labelClasico.setOpaque(false);
        labelSupervivencia.setOpaque(false);
        labelContrarreloj.setOpaque(false);

        labelClasico.setForeground(colorFuente);
        labelSupervivencia.setForeground(colorFuente);
        labelContrarreloj.setForeground(colorFuente);

        labelClasico.setEditable(false);
        labelSupervivencia.setEditable(false);
        labelContrarreloj.setEditable(false);

        labelClasico.setLineWrap(true);
        labelSupervivencia.setLineWrap(true);
        labelContrarreloj.setLineWrap(true);

        labelClasico.setFocusable(false);
        labelSupervivencia.setFocusable(false);
        labelContrarreloj.setFocusable(false);

        add(labelClasico);
        add(labelSupervivencia);
        add(labelContrarreloj);
    }

    private void cargarRankingActual(){
        Pair<String, Integer>[] rankingClasico = ranking[0].getTopHighScore();
        Pair<String, Integer>[] rankingSupervivencia = ranking[0].getTopHighScore();
        Pair<String, Integer>[] rankingContrarreloj = ranking[0].getTopHighScore();
        labelClasico.setText(
                            "1. "+rankingClasico[0].getFirst()+" - "+rankingClasico[0].getSecond()+"\n"+
                            "2. "+rankingClasico[1].getFirst()+" - "+rankingClasico[1].getSecond()+"\n"+
                            "3. "+rankingClasico[2].getFirst()+" - "+rankingClasico[2].getSecond()+"\n"+
                            "4. "+rankingClasico[3].getFirst()+" - "+rankingClasico[3].getSecond()+"\n"+
                            "5. "+rankingClasico[4].getFirst()+" - "+rankingClasico[4].getSecond()+"\n"
        );
        labelSupervivencia.setText(
                            "1. "+rankingSupervivencia[0].getFirst()+" - "+rankingSupervivencia[0].getSecond()+"\n"+
                            "2. "+rankingSupervivencia[1].getFirst()+" - "+rankingSupervivencia[1].getSecond()+"\n"+
                            "3. "+rankingSupervivencia[2].getFirst()+" - "+rankingSupervivencia[2].getSecond()+"\n"+
                            "4. "+rankingSupervivencia[3].getFirst()+" - "+rankingSupervivencia[3].getSecond()+"\n"+
                            "5. "+rankingSupervivencia[4].getFirst()+" - "+rankingSupervivencia[4].getSecond()+"\n"
        );
        labelContrarreloj.setText(
                            "1. "+rankingContrarreloj[0].getFirst()+" - "+rankingContrarreloj[0].getSecond()+"\n"+
                            "2. "+rankingContrarreloj[1].getFirst()+" - "+rankingContrarreloj[1].getSecond()+"\n"+
                            "3. "+rankingContrarreloj[2].getFirst()+" - "+rankingContrarreloj[2].getSecond()+"\n"+
                            "4. "+rankingContrarreloj[3].getFirst()+" - "+rankingContrarreloj[3].getSecond()+"\n"+
                            "5. "+rankingContrarreloj[4].getFirst()+" - "+rankingContrarreloj[4].getSecond()+"\n"
        );
    }

    public void actualizarRanking(int modo, Jugador jugador){
        ranking[modo].cargarHighScore(jugador.getNombre(), jugador.getPuntaje());
        cargarRankingActual();
    }

    private void agregarImagenFondo(){
        fondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(getClass().getResource("/Assets/img/fondos/fondo_pantalla_puntaje.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, Image.SCALE_SMOOTH);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondo.setIcon(iconoImagenEscalada);
        fondo.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(fondo);
    }

    private void agregarBotonVolverAlInicio(){
        botonVolverAlInicio = new JButton();
        decorarBotonVolverAlInicio();
        registrarOyenteBotonVolverAlInicio();
        add(botonVolverAlInicio);
    }

    private void decorarBotonVolverAlInicio(){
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

    private void registrarOyenteBotonVolverAlInicio(){
        botonVolverAlInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVista.accionarPantallaPrincipal();
			}
		});
    }

    private void transparentarBoton(JButton boton){
        boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
        boton.setFocusPainted(false);
    }

}

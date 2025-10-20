package Grafica;

import java.awt.event.ActionListener;
import java.awt.Image;
import java.awt.event.ActionEvent;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import Juego.Jugador;
import Parser.Ranking;
import Utilities.Pair;

public class PanelPantallaPuntaje extends PanelVista{

    private JLabel fondo;
    private Ranking[] ranking;
    private JButton botonVolverAlInicio;
    private JLabel informacion;

    // TODO: revisar como arreglar las posiciones del ranking
    public PanelPantallaPuntaje(ControladorVistas controladorVista) {
        super(controladorVista);
        setSize(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        setLayout(null);
        ranking = new Ranking[3];
        ranking[0] = new Ranking("src/Assets/rankings/clasico.txt");
        ranking[1] = new Ranking("src/Assets/rankings/supervivencia.txt");
        ranking[2] = new Ranking("src/Assets/rankings/contrarreloj.txt");
        informacion = new JLabel(); 
        cargarRankingActual();
        informacion.setVisible(true);
        informacion.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(informacion);
        agregarBotonVolverAlInicio();
        agregarImagenFondo();
 
    }

    protected void cargarRankingActual(){
        Pair<String, Integer>[] rankingClasico = ranking[0].getTopHighScore();
        Pair<String, Integer>[] rankingSupervivencia = ranking[0].getTopHighScore();
        Pair<String, Integer>[] rankingContrarreloj = ranking[0].getTopHighScore();
        informacion.setText("Ranking Clasico: \n"+
                            rankingClasico[0].getFirst()+" - "+rankingClasico[0].getSecond()+"\n"+
                            rankingClasico[1].getFirst()+" - "+rankingClasico[1].getSecond()+"\n"+
                            rankingClasico[2].getFirst()+" - "+rankingClasico[2].getSecond()+"\n"+
                            rankingClasico[3].getFirst()+" - "+rankingClasico[3].getSecond()+"\n"+
                            rankingClasico[4].getFirst()+" - "+rankingClasico[4].getSecond()+"\n"+
                            "Ranking Supervivencia: \n"+
                            rankingSupervivencia[0].getFirst()+" - "+rankingSupervivencia[0].getSecond()+"\n"+
                            rankingSupervivencia[1].getFirst()+" - "+rankingSupervivencia[1].getSecond()+"\n"+
                            rankingSupervivencia[2].getFirst()+" - "+rankingSupervivencia[2].getSecond()+"\n"+
                            rankingSupervivencia[3].getFirst()+" - "+rankingSupervivencia[3].getSecond()+"\n"+
                            rankingSupervivencia[4].getFirst()+" - "+rankingSupervivencia[4].getSecond()+"\n"+
                            "Ranking Contrarreloj: \n"+
                            rankingContrarreloj[0].getFirst()+" - "+rankingContrarreloj[0].getSecond()+"\n"+
                            rankingContrarreloj[1].getFirst()+" - "+rankingContrarreloj[1].getSecond()+"\n"+
                            rankingContrarreloj[2].getFirst()+" - "+rankingContrarreloj[2].getSecond()+"\n"+
                            rankingContrarreloj[3].getFirst()+" - "+rankingContrarreloj[3].getSecond()+"\n"+
                            rankingContrarreloj[4].getFirst()+" - "+rankingContrarreloj[4].getSecond()+"\n");
    }

    public void actualizarRanking(int modo, Jugador jugador){
        ranking[modo].cargarHighScore(jugador.getNombre(), jugador.getPuntaje());
        cargarRankingActual();
    }

    protected void agregarImagenFondo(){
        fondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(getClass().getResource("/Assets/img/fondo_pantalla_puntaje.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO, Image.SCALE_SMOOTH);
        Icon iconoImagenEscalada = new ImageIcon(imagenEscalada);
        fondo.setIcon(iconoImagenEscalada);
        fondo.setBounds(0, 0, ConstantesVista.PANEL_ANCHO, ConstantesVista.PANEL_ALTO);
        add(fondo);
    }

    protected void agregarBotonVolverAlInicio(){
        botonVolverAlInicio = new JButton();
        decorarBotonVolverAlInicio();
        registrarOyenteBotonVolverAlInicio();
        add(botonVolverAlInicio);
    }

    protected void decorarBotonVolverAlInicio(){
        transparentarBoton(botonVolverAlInicio);
        botonVolverAlInicio.setBounds((ConstantesVista.PANEL_ANCHO / 2) - 130 ,ConstantesVista.PANEL_ALTO - 90, 260 , 50);
    }

    protected void registrarOyenteBotonVolverAlInicio(){
        botonVolverAlInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVista.accionarPantallaPrincipal();
			}
		});
    }

    protected void transparentarBoton(JButton boton){
        //boton.setOpaque(false);
		//boton.setContentAreaFilled(false);
		//boton.setBorderPainted(false);
    }

}

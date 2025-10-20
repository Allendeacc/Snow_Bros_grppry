package Parser;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

import Juego.Nivel.CreadorEntidades;

import Factories.SkinFactory;
import Juego.Nivel.Nivel;
import Juego.Nivel.Piso;
import java.io.IOException;

public class CargadorDeNivel {

    private SkinFactory skinFactory;

    public CargadorDeNivel(){

    }

    public Nivel cargarNivel(int nroDeNivel){
        CreadorEntidades creadorEntidades = new CreadorEntidades(skinFactory);
        LinkedList<Piso> pisos = new LinkedList<>();
        LinkedList<char[]> mapaConLista;
        List<String> lineas;
        Nivel nivelCargado = null;

        try {
            lineas = Files.readAllLines(Paths.get("src/Assets/niveles/nivel"+nroDeNivel+".txt")); // rescata todas las lineas del archivo de nivel correspondiente
            for (String linea : lineas) {

                if (linea.contains("Piso")) {
                    pisos.addLast(new Piso()); // si contiene Piso, crea un nuevo piso
                    mapaConLista = new LinkedList<>();
    
                }else if (!linea.startsWith("-")){   // si no contiene piso ni empieza en -
                    mapaConLista = new LinkedList<>();
                    String lineaSinIndentado = linea.stripIndent(); // desindenta la linea
                    String[] charsEntreComillas = lineaSinIndentado.substring(1, lineaSinIndentado.length()-2).split(","); // rescata todos los caracteres entre comillas por separado
                    char[] charsEnLaLinea = new char[charsEntreComillas.length]; // inicializo el arreglo en la cantidad correcta
                    int index = 0;
                    for (String charEntreComillas : charsEntreComillas) {
                        charsEnLaLinea[index] = charEntreComillas.charAt(1); //por cada charEntreComillas rescato el char y lo almaceno
                        index++;
                    }
                    mapaConLista.add(charsEnLaLinea); // una vez rescatada toda la linea, la almaceno en mapConLista
    
                }else{ // si empieza -
                    mapaConLista = new LinkedList<>();
                    char[][] mapa = new char[mapaConLista.size()][]; // inicializa un mapa con el tamaño correcto
    
                    for (char[] lineaProcesada : mapaConLista) // por cada linea que haya sido procesada y guardada anteriormente
                        mapa[mapaConLista.indexOf(lineaProcesada)] = lineaProcesada; // la guardo en el mapa
                
                    pisos.getLast().setMapa(mapa); //cargo el mapa al piso actual;
    
                }
            }

            Piso[] pisosParametro = pasarLinkedListAArray(pisos);
            nivelCargado = new Nivel(pisosParametro, creadorEntidades);
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        return nivelCargado;
    }

    public void setSkinFactory(SkinFactory sf){
        skinFactory = sf;
    }



    private Piso[] pasarLinkedListAArray(LinkedList<Piso> pisos){
        Piso[] pisosRes = new Piso[pisos.size()]; int i=0;
        for (Piso piso : pisos) {
            pisosRes[i] = piso;
            i++;
        }

        return pisosRes;
    }
}

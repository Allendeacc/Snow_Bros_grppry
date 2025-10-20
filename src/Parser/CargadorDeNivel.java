package Parser;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

import Juego.Nivel.CreadorEntidades;

import Factories.SkinFactory;
import Juego.Nivel.Nivel;

public class CargadorDeNivel {

    private SkinFactory skinFactory;

    public CargadorDeNivel(SkinFactory skinFactory){
        this.skinFactory = skinFactory;
    }

    public Nivel cargarNivel(int nroDeNivel){
        CreadorEntidades creadorEntidades = new CreadorEntidades(skinFactory);
        LinkedList<Piso> pisos = new LinkedList<>();
        LinkedList<char[]> mapaConLista;
        List<String> lineas = Files.readAllLines(Paths.get("src/Assets/niveles/nivel"+nroDeNivel+".txt")); // rescata todas las lineas del archivo de nivel correspondiente
        for (String linea : lineas) {
            if (linea.contains("Piso")) {
                pisos.addLast(new Piso()); // si contiene Piso, crea un nuevo piso
                mapaConLista = new LinkedList<>();
            }else if (!linea.startsWith("-")){   // si no contiene piso ni empieza en -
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
                char[][] mapa = new char[mapaConLista.size()][]; // inicializa un mapa con el tamaño correcto
                for (char[] lineaProcesada : mapaConLista) // por cada linea que haya sido procesada y guardada anteriormente
                mapa[mapaConLista.indexOf(lineaProcesada)] = lineaProcesada; // la guardo en el mapa
                pisos.getLast().setPiso(mapa); //cargo el mapa al piso actual;

            }
        }
        Nivel nivelCargado = new Nivel(pisos, creadorEntidades);
        return nivelCargado;
    }
}

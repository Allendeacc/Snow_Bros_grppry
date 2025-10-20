package Parser;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

import Factories.SkinFactory;
import Juego.Nivel.Nivel;

public class CargadorDeNivel {

    private SkinFactory skinFactory;

    public CargadorDeNivel(SkinFactory skinFactory){
        this.skinFactory = skinFactory;
    }

    public Nivel cargarNivel(int nroDeNivel){
        CreadorDeEntidades creadorEntidades = new CreadorDeEntidades(skinFactory);
        LinkedList<Piso> pisos = new LinkedList<>();
        List<String> lineas = Files.readAllLines(Paths.get("src/Assets/niveles/nivel"+nroDeNivel+".txt"));
        for (String linea : lineas) {
            if (linea.contains("Piso")) pisos.addLast(new Piso());
        }

        Nivel nivelCargado = new Nivel(pisos, creadorEntidades);
    }
}

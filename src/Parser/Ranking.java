package Parser;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files; 
import java.nio.file.Paths;
import java.util.List;

import Utilities.Pair;

public class Ranking {
    private Pair<String, Integer>[] topHighScore;
    private String archivo;

    @SuppressWarnings("unchecked") // suprime la warning de new Pair[5]
    public Ranking(String pathToFile){
        topHighScore = new Pair[5];
        archivo = pathToFile;
        try{
            List<String> lineas = Files.readAllLines(Paths.get(archivo));
            int indiceActual = 0;
            for (String linea : lineas) {

                String nombre = linea.split(" - ")[0].split(": ")[1]; // rescata el nombre
                int puntaje = Integer.parseInt(linea.split(" - ")[1].split(": ")[1]); //rescata el puntaje y lo parsea a int

                topHighScore[indiceActual] = new Pair<>(nombre, puntaje);
                
                indiceActual++;
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public Pair<String, Integer>[] getTopHighScore(){
        return topHighScore;
    }

    public void cargarHighScore(String nombre, int puntaje){
        if (puntaje>topHighScore[4].getSecond()){
            try{

                Pair<String, Integer> nuevoHighScore = new Pair<>(nombre, puntaje);
                int posicionNuevoHighScore = 0;
    
                while (posicionNuevoHighScore < topHighScore.length &&
                    puntaje < topHighScore[posicionNuevoHighScore].getSecond()) {
                    posicionNuevoHighScore++;
                }

                for (int index = topHighScore.length - 1; index>posicionNuevoHighScore; index--){
                    topHighScore[index] = topHighScore[index-1];
                }

                topHighScore[posicionNuevoHighScore] = nuevoHighScore;
                FileWriter writer = new FileWriter(archivo, false);

                for (Pair<String,Integer> highScore : topHighScore) {
                    writer.write("Nombre: "+highScore.getFirst()+" - "+"Puntaje: "+highScore.getSecond()+"\n");
                }
                
                writer.close();

            }catch(IOException e){
              e.printStackTrace();
            }
        }
    }
}

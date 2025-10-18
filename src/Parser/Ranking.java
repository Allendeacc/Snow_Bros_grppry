package Parser;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedList;

import Utilities.Pair;

public class Ranking {
    private Pair<String, Integer>[] topHighScore;
    private String archivo;

    @SuppressWarnings("unchecked") // suprime la warning de new Pair[5]
    public Ranking(String pathToFile){
        topHighScore = new Pair[5];
        try {
            FileReader reader = new FileReader(pathToFile);
            //TODO: cargar datos del ranking;
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Pair<String, Integer>[] getTopHighScore(){
        return topHighScore;
    }

    public void cargarHighScore(){
        
    }
}

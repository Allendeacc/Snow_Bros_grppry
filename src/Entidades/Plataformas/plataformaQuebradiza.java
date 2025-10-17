package Entidades.Plataformas;

import Entidades.Proyectiles.Plataforma;

public class plataformaQuebradiza extends Plataforma{
    protected static int puntaje= 300;
    
    public plataformaQuebradiza(int x,int y ){
        int[] position = {x,y};
        setPosition(position);
    }
    
}

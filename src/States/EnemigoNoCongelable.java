package States;

import Entidades.Skin;
import Entidades.Enemigos.Enemigo;
import Juego.Nivel.Nivel;

public abstract class EnemigoNoCongelable extends Enemigo{
    protected boolean aturdido;
    public EnemigoNoCongelable(int x, int y, Skin skin, Nivel nivel, int[] hitbox) {
        super(x, y, skin, nivel, hitbox);
    }
}
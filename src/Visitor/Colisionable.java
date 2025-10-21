package Visitor;

import Entidades.Obstaculos.Pared;

public interface Colisionable {
    public void accept(MovibleColisionante colisionante);

    void visitPared(Pared pared);
}

package States.EstadoEnemigos;

import States.EstadoEntidad;
import States.EstadoQueAccionaYActualiza;
import Visitor.EstadoMovibleColisionante;

public abstract class EstadoEnemigo implements EstadoEntidad, EstadoMovibleColisionante, EstadoQueAccionaYActualiza{}

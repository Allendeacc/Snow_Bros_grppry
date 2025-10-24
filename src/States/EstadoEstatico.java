package States;

public class EstadoEstatico implements EstadoEntidad{

    @Override
    public void accionar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String getClaveState() {
        return "static";
    }

}

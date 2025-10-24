package States;

public class EstadoCayendo implements EstadoEntidad{

    @Override
    public void accionar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public String getClaveState() {
        return "falling";
    }

}

public class CondicionAnio extends Condicion {
    private int anio;

    public CondicionAnio(int anio) {
        this.anio = anio;
    }

    public boolean cumple(Obra o) {
        return o.getAnio() < this.anio;
    }
}

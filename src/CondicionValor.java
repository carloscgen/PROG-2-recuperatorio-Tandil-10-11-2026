public class CondicionValor extends Condicion {
    private double valor;

    public CondicionValor(double valor) {
        this.valor = valor;
    }

    public boolean cumple(Obra o) {
        return o.getValor() > this.valor;
    }
}

public class EstrategiaTecnica extends Estrategia {
    private double monto;

    public EstrategiaTecnica(double monto) {
        this.monto = monto;
    }

    public double getMonto() {
        return this.monto;
    }

    public double calcular(Obra o) {
        return o.getTecnicas().size() * monto;
    }
}

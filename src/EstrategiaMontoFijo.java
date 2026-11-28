public class EstrategiaMontoFijo extends Estrategia {
    private double monto;

    public EstrategiaMontoFijo(double monto) {
        this.monto = monto;
    }

    public double getMonto() {
        return this.monto;
    }

    public double calcular(Obra o) {
        return this.monto;
    }

}

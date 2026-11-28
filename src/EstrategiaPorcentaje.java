public class EstrategiaPorcentaje extends Estrategia{
    private double porcentaje;

    public EstrategiaPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public double getPorcentaje() {
        return this.porcentaje;
    }

    public double calcular(Obra o) {
        return o.getValor() * (this.porcentaje / 100);
    }
}

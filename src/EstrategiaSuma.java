public class EstrategiaSuma extends Estrategia {
    Estrategia e1, e2;

    public EstrategiaSuma(Estrategia e1, Estrategia e2) {
        this.e1 = e1;
        this.e2 = e2;
    }

    public double calcular(Obra o) {
        return e1.calcular(o) + e2.calcular(o);
    }
}

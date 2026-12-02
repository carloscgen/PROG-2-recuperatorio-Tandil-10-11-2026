// ObraFragil no requiere una subclase: tiene los mismos datos que Obra.
// Su costo puede calcularse con una estrategia que sume un monto fijo
// y un importe por cada técnica. Así también puede cambiar de estrategia.
public class ObraFragil extends Obra {
    private final static double VALOR = 20000;
    private final static double VALOR_TECNICA = 3000;

    public ObraFragil(String nom, String autor, int anio, double valor, Estrategia est) {
        super(nom, autor, anio, valor, est);
    }

    public double getCosto() {
        return VALOR + (VALOR_TECNICA * getTecnicas().size());
    }

    public ObraFragil copiaVacia() {
        return new ObraFragil(getNombre(), getAutor(), getAnio(), getValor(), getEstrategia());
    }

}

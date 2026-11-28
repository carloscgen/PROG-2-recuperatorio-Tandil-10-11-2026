public class ObraDigital extends Obra {
    private static double valorPrevio = 50000;
    private static double valorPost = 10000;
    private static int anioCalculo = 2020;

    public ObraDigital(String nom, String autor, int anio, double valor, Estrategia est) {
        super(nom, autor, anio, valor, est);
    }

    public static void setValorPrevio(double val) {
        valorPrevio = val;
    }

    public static void setValorPost(double val) {
        valorPost = val;
    }

    public static void setAnio(int val) {
        anioCalculo = val;
    }

    public double getValor() {
        if (getAnio() > anioCalculo) {
            return valorPrevio;
        }
        return valorPost;
    }

    public ObraDigital copiaVacia(){
        return new ObraDigital(getNombre(), getAutor(), getAnio(), getValor(), getEstrategia());
    }

}

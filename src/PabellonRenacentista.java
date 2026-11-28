public class PabellonRenacentista extends Sala {
    private final static String NOMBRE = "Renacentista";

    public PabellonRenacentista() {
        super(NOMBRE);
    }

    public PabellonRenacentista copiaVacia() {
        return new PabellonRenacentista();
    }
}

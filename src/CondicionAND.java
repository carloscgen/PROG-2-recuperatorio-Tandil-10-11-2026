public class CondicionAND extends Condicion {
    private Condicion c1, c2;

    public CondicionAND(Condicion c1, Condicion c2) {
        this.c1 = c1;
        this.c2 = c2;
    }

    public boolean cumple(Obra o) {
        return c1.cumple(o) && c2.cumple(o);
    }
}

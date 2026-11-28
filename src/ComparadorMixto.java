import java.util.Comparator;

public class ComparadorMixto implements Comparator<Obra> {
    private Comparator<Obra> c1, c2;

    public ComparadorMixto(Comparator<Obra> c1, Comparator<Obra> c2) {
        this.c1 = c1;
        this.c2 = c2;
    }

    public int compare(Obra o1, Obra o2) {
        int res = c1.compare(o1, o2);

        if (res != 0) {
            return res;
        }

        res = c2.compare(o1, o2);
        return res;
    }
}

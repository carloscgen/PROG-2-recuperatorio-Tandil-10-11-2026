import java.util.Comparator;

public class ComparadorValorDesc implements Comparator<Obra> {

    public int compare(Obra o1, Obra o2) {
        return Double.compare(o2.getValor(), o1.getValor());
    }
}

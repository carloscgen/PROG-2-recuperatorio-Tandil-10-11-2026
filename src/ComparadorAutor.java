import java.util.Comparator;

public class ComparadorAutor implements Comparator<Obra> {

    public int compare(Obra o1, Obra o2) {
        return o1.getAutor().compareTo(o2.getAutor());
    }
}

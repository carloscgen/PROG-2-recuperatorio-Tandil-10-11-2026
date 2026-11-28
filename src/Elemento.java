import java.util.Comparator;
import java.util.List;

public abstract class Elemento {
    private String nombre;

    public abstract int getAnio();

    public abstract double getValor();

    public abstract double getCosto();

    public abstract List<String> getTecnicas();

    public abstract Elemento copiar(Condicion c);
    public abstract List<Obra> listar(Comparator<Obra> c);

    public Elemento(String nom) {
        this.nombre = nom;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String n) {
        this.nombre = n;
    }

}

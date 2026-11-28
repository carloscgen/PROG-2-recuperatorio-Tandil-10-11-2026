import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Obra extends Elemento {
    private String autor;
    private int anio;
    public double valor;
    private List<String> tecnicas;
    private Estrategia est;

    public Obra(String nom, String autor, int anio, double valor, Estrategia est) {
        super(nom);
        this.autor = autor;
        this.anio = anio;
        this.valor = valor;
        this.est = est;
        this.tecnicas = new ArrayList<>();
    }

    public String getAutor() {
        return this.autor;
    }

    public int getAnio() {
        return this.anio;
    }

    public double getValor() {
        return this.valor;
    }

    public void setTecnicas(String tec) {
        if (!this.tecnicas.contains(tec)) {
            this.tecnicas.add(tec);
        }
    }

    public boolean poseeTecnica(String tec) {
        return this.tecnicas.contains(tec);
    }

    public List<String> getTecnicas() {
        return new ArrayList<>(this.tecnicas);
    }

    public void setEstrategia(Estrategia e) {
        this.est = e;
    }

    public Estrategia getEstrategia() {
        return this.est;
    }

    public double getCosto() {
        return est.calcular(this);
    }

    protected Obra copiaVacia() {
        return new Obra(super.getNombre(), getAutor(), getAnio(), getValor(), getEstrategia());
    }

    public Obra copiar(Condicion c) {
        if (!c.cumple(this)) {
            return null;
        }
        Obra ob = copiaVacia();
        ob.tecnicas = getTecnicas();

        return ob;
    }

    public List<Obra> listar(Comparator<Obra> c) {
        List<Obra> res = new ArrayList<>();
        res.add(this);
        return res;
    }

}

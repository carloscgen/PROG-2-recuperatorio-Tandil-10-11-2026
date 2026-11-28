import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sala extends Elemento {
    List<Elemento> elementos;

    public Sala(String nombre) {
        super(nombre);
        this.elementos = new ArrayList<>();
    }

    public List<Elemento> getElementos() {
        return new ArrayList<>(this.elementos);
    }

    public void setElementos(Elemento e) {
        this.elementos.add(e);
    }

    public int getAnio() {

        if (this.elementos.isEmpty()) {
            return -1;
        }
        int antiguo = elementos.get(0).getAnio();
        for (Elemento elemento : elementos) {
            int anio = elemento.getAnio();
            if (anio < antiguo) {
                antiguo = anio;
            }
        }
        return antiguo;
    }

    public double getValor() {
        double res = 0;
        if (!this.elementos.isEmpty()) {
            for (Elemento elemento : elementos) {
                res += elemento.getValor();
            }
        }

        return res;
    }

    public double getCosto() {
        double res = 0;
        if (!this.elementos.isEmpty()) {
            for (Elemento elemento : elementos) {
                res += elemento.getCosto();
            }
        }

        return res;
    }

    public List<String> getTecnicas() {
        List<String> res = new ArrayList<>();

        for (Elemento el : elementos) {
            List<String> tecnicas = el.getTecnicas();
            for (String tecnica : tecnicas) {
                if (!res.contains(tecnica)) {
                    res.add(tecnica);
                }
            }
        }

        return res;
    }

    public Sala copiaVacia() {
        return new Sala(getNombre());
    }

    public Sala copiar(Condicion c) {
        Sala sa = copiaVacia();

        for (Elemento el : elementos) {
            Elemento elCopia = el.copiar(c);
            if (elCopia != null) {
                sa.setElementos(elCopia);
            }
        }
        if (sa.getElementos().isEmpty()) {
            return null;
        }
        return sa;
    }

    public List<Obra> listar(Comparator<Obra> c) {
        List<Obra> res = new ArrayList<>();

        for (Elemento el : elementos) {
            res.addAll(el.listar(c));
        }

        Collections.sort(res, c);
        return res;
    }
}

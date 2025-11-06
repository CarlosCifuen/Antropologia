import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Fragmento {
    private UUID id;
    private Documento documento;
    private int inicio;
    private int fin;
    private List<Coding> codings;

    public Fragmento(Documento documento, int inicio, int fin) {
        this.id = UUID.randomUUID();
        this.documento = documento;
        this.inicio = inicio;
        this.fin = fin;
        this.codings = new ArrayList<>();
    }

    public String getTexto() {
        return documento.getContenido().substring(inicio, fin);
    }

    public void agregarCoding(Coding c) {
        this.codings.add(c);
    }

    public void quitarCodingPorEtiqueta(Etiqueta etiqueta) {
        codings.removeIf(c -> c.getEtiqueta().getId().equals(etiqueta.getId()));
    }

    public List<Coding> getCodings() {
        return codings;
    }

    public UUID getId() {
        return id;
    }

    public Documento getDocumento() {
        return documento;
    }

    public int getInicio() {
        return inicio;
    }

    public int getFin() {
        return fin;
    }
}

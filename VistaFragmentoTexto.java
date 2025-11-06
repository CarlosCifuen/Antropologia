import java.util.List;

public class VistaFragmentoTexto extends VistaBase {

    private Documento documentoActual;

    public VistaFragmentoTexto(Controlador controlador) {
        super(controlador);
    }

    public Fragmento crearFragmento(Documento doc, int inicio, int fin) {
        this.documentoActual = doc;
        return controlador.crearFragmento(doc, inicio, fin);
    }

    public void aplicarEtiqueta(Fragmento frag, Etiqueta etiqueta) {
        controlador.aplicarEtiquetaAFragmento(frag, etiqueta);
    }

    public void quitarEtiqueta(Fragmento frag, Etiqueta etiqueta) {
        controlador.quitarEtiquetaDeFragmento(frag, etiqueta);
    }

    public void mostrarEtiquetas(List<Etiqueta> etiquetas) {
        for (Etiqueta e : etiquetas) {
            System.out.println("* " + e.getNombre());
        }
    }

    @Override
    protected void render() {
        System.out.println("=== Vista de fragmentos ===");
        if (documentoActual != null) {
            System.out.println("Documento: " + documentoActual.getTitulo());
        }
    }

    @Override
    protected void bindEvents() {
        // conectar eventos en una UI real
    }
}

import java.util.List;

public class VistaTextoCargado extends VistaBase {

    public VistaTextoCargado(Controlador controlador) {
        super(controlador);
    }

    public void subir(String titulo, String texto, Usuario usuario) {
        controlador.importarDocumento(titulo, texto, usuario);
    }

    public void mostrarLista(List<Documento> docs) {
        // aquí iría la lógica de UI, por ahora solo iteramos
        for (Documento d : docs) {
            System.out.println("- " + d.getTitulo());
        }
    }

    @Override
    protected void render() {
        // dibujar pantalla de documentos
        System.out.println("=== Documentos cargados ===");
        mostrarLista(controlador.listarDocumentos());
    }

    @Override
    protected void bindEvents() {
        // en UI real se conectarían botones
    }
}

public class VistaResumen extends VistaBase {

    public VistaResumen(Controlador controlador) {
        super(controlador);
    }

    public void mostrarResumenPorEtiqueta(Etiqueta etiqueta) {
        ResumenDTO dto = controlador.obtenerResumenPorEtiqueta(etiqueta);
        renderResumenDTO("Etiqueta: " + etiqueta.getNombre(), dto);
    }

    public void mostrarResumenPorDocumento(Documento doc) {
        ResumenDTO dto = controlador.obtenerResumenPorDocumento(doc);
        renderResumenDTO("Documento: " + doc.getTitulo(), dto);
    }

    private void renderResumenDTO(String titulo, ResumenDTO dto) {
        System.out.println("=== Resumen de " + titulo + " ===");
        System.out.println("Total de citas: " + dto.getTotalCitas());
        System.out.println("Total de palabras: " + dto.getTotalPalabras());
        dto.getFragmentos().forEach(item -> {
            System.out.println(" • [" + item.getDocTitulo() + "] " + item.getTexto());
        });
    }

    @Override
    protected void render() {
        // no hace nada por defecto
    }

    @Override
    protected void bindEvents() {
        // no hace nada por defecto
    }
}

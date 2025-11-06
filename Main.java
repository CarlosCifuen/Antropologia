public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        Usuario mia = new Usuario("Mía");

        // vistas
        VistaTextoCargado vistaDoc = new VistaTextoCargado(controlador);
        VistaFragmentoTexto vistaFrag = new VistaFragmentoTexto(controlador);
        VistaResumen vistaRes = new VistaResumen(controlador);

        // cargar un documento
        Documento doc = controlador.importarDocumento(
                "Entrevista 1",
                "Esta es la entrevista de prueba. Aquí el participante habla sobre su trabajo y su familia.",
                mia
        );

        // crear etiqueta
        Etiqueta etTrabajo = controlador.crearEtiqueta("Trabajo");

        // crear fragmento (por posición)
        Fragmento f1 = vistaFrag.crearFragmento(doc, 0, 40);
        vistaFrag.aplicarEtiqueta(f1, etTrabajo);

        // ver resumen por etiqueta
        vistaRes.mostrarResumenPorEtiqueta(etTrabajo);
    }
}

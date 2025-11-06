import java.util.ArrayList;
import java.util.List;

public class Controlador {

    private List<Documento> documentos;
    private List<Etiqueta> etiquetas;

    public Controlador() {
        this.documentos = new ArrayList<>();
        this.etiquetas = new ArrayList<>();
    }

    // --- documentos ---
    public Documento importarDocumento(String titulo, String texto, Usuario usuario) {
        Documento doc = new Documento(titulo, texto, usuario);
        documentos.add(doc);
        return doc;
    }

    public List<Documento> listarDocumentos() {
        return documentos;
    }

    // --- fragmentos ---
    public Fragmento crearFragmento(Documento doc, int inicio, int fin) {
        return doc.crearFragmento(inicio, fin);
    }

    // --- etiquetas ---
    public Etiqueta crearEtiqueta(String nombre) {
        Etiqueta e = new Etiqueta(nombre);
        etiquetas.add(e);
        return e;
    }

    public List<Etiqueta> listarEtiquetas() {
        return etiquetas;
    }

    public void aplicarEtiquetaAFragmento(Fragmento frag, Etiqueta etiqueta) {
        // evitar duplicados
        boolean yaExiste = frag.getCodings().stream()
                .anyMatch(c -> c.getEtiqueta().getId().equals(etiqueta.getId()));
        if (!yaExiste) {
            Coding c = new Coding(frag, etiqueta);
            frag.agregarCoding(c);
        }
    }

    public void quitarEtiquetaDeFragmento(Fragmento frag, Etiqueta etiqueta) {
        frag.quitarCodingPorEtiqueta(etiqueta);
    }

    // --- resúmenes ---
    public ResumenDTO obtenerResumenPorEtiqueta(Etiqueta etiqueta) {
        ResumenDTO dto = new ResumenDTO();
        int totalCitas = 0;
        int totalPalabras = 0;

        for (Documento doc : documentos) {
            for (Fragmento frag : doc.getFragmentos()) {
                boolean tiene = frag.getCodings().stream()
                        .anyMatch(c -> c.getEtiqueta().getId().equals(etiqueta.getId()));
                if (tiene) {
                    totalCitas++;
                    String texto = frag.getTexto();
                    totalPalabras += contarPalabras(texto);
                    dto.addItem(new ItemResumen(
                            frag.getId().toString(),
                            texto,
                            doc.getTitulo(),
                            frag.getInicio(),
                            frag.getFin()
                    ));
                }
            }
        }
        dto.setTotalCitas(totalCitas);
        dto.setTotalPalabras(totalPalabras);
        return dto;
    }

    public ResumenDTO obtenerResumenPorDocumento(Documento doc) {
        ResumenDTO dto = new ResumenDTO();
        int totalCitas = 0;
        int totalPalabras = 0;

        for (Fragmento frag : doc.getFragmentos()) {
            String texto = frag.getTexto();
            totalCitas++;
            totalPalabras += contarPalabras(texto);
            dto.addItem(new ItemResumen(
                    frag.getId().toString(),
                    texto,
                    doc.getTitulo(),
                    frag.getInicio(),
                    frag.getFin()
            ));
        }
        dto.setTotalCitas(totalCitas);
        dto.setTotalPalabras(totalPalabras);
        return dto;
    }

    private int contarPalabras(String texto) {
        if (texto == null || texto.isEmpty()) return 0;
        return texto.trim().split("\\s+").length;
    }
}

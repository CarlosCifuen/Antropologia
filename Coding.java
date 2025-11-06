import java.util.UUID;

public class Coding {
    private UUID id;
    private Fragmento fragmento;
    private Etiqueta etiqueta;

    public Coding(Fragmento fragmento, Etiqueta etiqueta) {
        this.id = UUID.randomUUID();
        this.fragmento = fragmento;
        this.etiqueta = etiqueta;
    }

    public UUID getId() {
        return id;
    }

    public Fragmento getFragmento() {
        return fragmento;
    }

    public Etiqueta getEtiqueta() {
        return etiqueta;
    }
}

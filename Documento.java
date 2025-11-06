import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Documento {
    private UUID id;
    private String titulo;
    private String contenido;
    private Usuario propietario;
    private List<Fragmento> fragmentos;

    // 👉 ESTE es el constructor que te falta
    public Documento(String titulo, String contenido, Usuario propietario) {
        this.id = UUID.randomUUID();
        this.titulo = titulo;
        this.contenido = contenido;
        this.propietario = propietario;
        this.fragmentos = new ArrayList<>();
    }

    public Fragmento crearFragmento(int inicio, int fin) {
        if (inicio < 0 || fin > contenido.length() || inicio >= fin) {
            throw new IllegalArgumentException("Rango de fragmento inválido");
        }
        Fragmento frag = new Fragmento(this, inicio, fin);
        fragmentos.add(frag);
        return frag;
    }

    public List<Fragmento> getFragmentos() {
        return fragmentos;
    }

    public String getContenido() {
        return contenido;
    }

    public String getTitulo() {
        return titulo;
    }

    public UUID getId() {
        return id;
    }

    public Usuario getPropietario() {
        return propietario;
    }
}

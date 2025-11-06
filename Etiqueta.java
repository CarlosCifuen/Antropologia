import java.util.UUID;

public class Etiqueta {
    private UUID id;
    private String nombre;
    private String color; // opcional

    public Etiqueta(String nombre) {
        this.id = UUID.randomUUID();
        this.nombre = nombre;
    }

    public Etiqueta(String nombre, String color) {
        this(nombre);
        this.color = color;
    }

    public UUID getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getColor() {
        return color;
    }
}

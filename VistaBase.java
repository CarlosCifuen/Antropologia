public abstract class VistaBase {
    protected Controlador controlador;

    public VistaBase(Controlador controlador) {
        this.controlador = controlador;
    }

    // flujo común
    public final void show() {
        loadData();
        render();
        bindEvents();
    }

    protected void loadData() {
        // opcional
    }

    protected abstract void render();

    protected abstract void bindEvents();
}

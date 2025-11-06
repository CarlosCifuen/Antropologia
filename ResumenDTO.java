import java.util.ArrayList;
import java.util.List;

public class ResumenDTO {
    private int totalCitas;
    private int totalPalabras;
    private List<ItemResumen> fragmentos;

    public ResumenDTO() {
        this.fragmentos = new ArrayList<>();
    }

    public void setTotalCitas(int totalCitas) {
        this.totalCitas = totalCitas;
    }

    public void setTotalPalabras(int totalPalabras) {
        this.totalPalabras = totalPalabras;
    }

    public void addItem(ItemResumen item) {
        this.fragmentos.add(item);
    }

    public int getTotalCitas() {
        return totalCitas;
    }

    public int getTotalPalabras() {
        return totalPalabras;
    }

    public List<ItemResumen> getFragmentos() {
        return fragmentos;
    }
}

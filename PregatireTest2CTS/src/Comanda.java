import java.util.ArrayList;
import java.util.List;

public class Comanda {
    private String id;
    private String status;
    private List<ObservatorComanda> observatori = new ArrayList<>();

    public Comanda(String id) {
        this.id = id;
        this.status = "noua";
    }

    public void adaugaObservator(ObservatorComanda o) {
        observatori.add(o);
    }

    public void setStatus(String status) {
        this.status = status;
        notificaObservatori("Comanda " + id + " -> " + status);
    }

    private void notificaObservatori(String mesaj) {
        for (ObservatorComanda o : observatori) {
            o.actualizare(mesaj);
        }
    }
}

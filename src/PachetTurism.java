import java.util.ArrayList;
import java.util.List;

public class PachetTurism implements Cloneable {
    private String nume;
    private List<String> destinatii;

    public PachetTurism(List<String> destinatii, String nume) {
        this.destinatii = destinatii;
        this.nume = nume;
    }

    @Override
    public String toString() {
        return "PachetTurism{" +
                "nume='" + nume + '\'' +
                ", destinatii=" + destinatii +
                '}';
    }

    @Override
    protected PachetTurism clone() throws CloneNotSupportedException {
        PachetTurism clone = (PachetTurism) super.clone();
        clone.destinatii = new ArrayList<>(this.destinatii);
        return clone;
    }
}

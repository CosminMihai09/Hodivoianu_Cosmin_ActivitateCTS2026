import java.util.ArrayList;
import java.util.List;

public class OfertaPret implements Cloneable {
    private String client;
    private List<String> servicii;

    /**
     * @return
     * @throws CloneNotSupportedException
     */
    @Override
    protected OfertaPret clone() throws CloneNotSupportedException {
        OfertaPret clone = (OfertaPret) super.clone();
        clone.servicii = new ArrayList<>(servicii);
        return clone;
    }

    public OfertaPret(String client, List<String> servicii) {
        this.client = client;
        this.servicii = servicii;
    }

    @Override
    public String toString() {
        return "OfertaPret{" +
                "client='" + client + '\'' +
                ", servicii=" + servicii +
                '}';
    }

}

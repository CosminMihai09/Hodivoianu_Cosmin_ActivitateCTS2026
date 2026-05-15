import java.util.HashMap;
import java.util.Map;

public class RestaurantConfig {
    private String nume;
    private String adresa;

    private RestaurantConfig(String nume, String adresa) {
        this.nume = nume;
        this.adresa = adresa;
    }

    @Override
    public String toString() {
        return "RestaurantConfig{" +
                "nume='" + nume + '\'' +
                ", adresa='" + adresa + '\'' +
                '}';
    }

    private static Map<String, RestaurantConfig> instante = new HashMap<>();

    public static RestaurantConfig getConfig(String nume, String adresa) {
        if (!instante.containsKey(nume)) {
            instante.put(nume, new RestaurantConfig(nume, adresa));
        }
        return instante.get(nume);
    }
}

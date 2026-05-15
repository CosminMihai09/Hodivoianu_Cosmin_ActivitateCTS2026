public class Main {
    public static void main(String[] args) {
        RestaurantConfig r1 = RestaurantConfig.getConfig("Pizza Cosmin", "Str. Libertatii 12");
        RestaurantConfig r2 = RestaurantConfig.getConfig("Pizza Cosmin", "Str. Victoriei 3");
        RestaurantConfig r3 = RestaurantConfig.getConfig("Bistro Mihai", "Bd. Unirii 5");

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        Comanda c1 = new Comanda("CMD-101");
        c1.adaugaObservator(new ObservatorBucatar("Ion"));
        c1.adaugaObservator(new ObservatorLivrator());

        c1.setStatus("in pregatire");
        c1.setStatus("gata de livrare");

        ContextLivrare ctx = new ContextLivrare(new LivrareStandard());
        System.out.println("Timp standard 4km: " + ctx.estimeazaTimp(4) + " min");

        ctx.setStrategie(new LivrareExpress());
        System.out.println("Timp express 4km: " + ctx.estimeazaTimp(4) + " min");
    }
}

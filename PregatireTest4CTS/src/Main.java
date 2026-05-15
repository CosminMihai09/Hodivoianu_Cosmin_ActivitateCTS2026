public class Main {
    public static void main(String[] args) {
        Bautura cafea = new CafeaSimpla();
        cafea = new Lapte(cafea);
        cafea = new Zahar(cafea);

        System.out.println(cafea.descriere() + " - " + cafea.pret() + " lei");

        FacadeRezervare facade = new FacadeRezervare();
        facade.rezerva("2026-05-20", "Cosmin", 4, "cosmin@gmail.com");
    }
}

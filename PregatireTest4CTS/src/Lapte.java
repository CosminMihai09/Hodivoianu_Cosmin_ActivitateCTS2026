public class Lapte extends DecoratorBautura {
    public Lapte(Bautura bautura) {
        super(bautura);
    }

    @Override
    public String descriere() {
        return bautura.descriere() + ", lapte";
    }

    @Override
    public double pret() {
        return bautura.pret() + 2;
    }
}

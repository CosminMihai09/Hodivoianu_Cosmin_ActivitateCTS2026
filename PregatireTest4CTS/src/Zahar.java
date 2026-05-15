public class Zahar extends DecoratorBautura {
  public Zahar(Bautura bautura) {
    super(bautura);
  }

  @Override
  public String descriere() {
    return bautura.descriere() + ", zahar";
  }

  @Override
  public double pret() {
    return bautura.pret() + 1;
  }
}

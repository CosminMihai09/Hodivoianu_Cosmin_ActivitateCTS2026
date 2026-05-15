public abstract class DecoratorBautura implements Bautura {
    protected Bautura bautura;

    public DecoratorBautura(Bautura bautura) {
        this.bautura = bautura;
    }
}

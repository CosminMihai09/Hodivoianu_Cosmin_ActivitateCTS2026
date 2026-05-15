public class MeniuBuilder {
    private Meniu meniu = new Meniu();

    public MeniuBuilder cuFelPrincipal(String fel) {
        meniu.setFelPrincipal(fel);
        return this;
    }

    public MeniuBuilder cuGarnitura(String garnitura) {
        meniu.setGarnitura(garnitura);
        return this;
    }

    public MeniuBuilder cuDesert(String desert) {
        meniu.setDesert(desert);
        return this;
    }

    public MeniuBuilder cuBautura(String bautura) {
        meniu.setBautura(bautura);
        return this;
    }

    public Meniu build() {
        return meniu;
    }
}

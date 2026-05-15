public class ObservatorBucatar implements ObservatorComanda {
    private String nume;

    public ObservatorBucatar(String nume) {
        this.nume = nume;
    }

    @Override
    public void actualizare(String mesaj) {
        System.out.println("[" + nume + " bucatar] " + mesaj);
    }
}

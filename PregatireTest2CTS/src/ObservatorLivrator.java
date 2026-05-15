public class ObservatorLivrator implements ObservatorComanda {
    /**
     *
     */
    @Override
    public void actualizare(String mesaj) {
        System.out.println("[livrator] " + mesaj);
    }
}

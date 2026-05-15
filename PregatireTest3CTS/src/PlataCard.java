public class PlataCard implements Plata {
    private String numarCard;

    public PlataCard(String numarCard) {
        this.numarCard = numarCard;
    }

    /**
     *
     */
    @Override
    public void executaPlata(double suma) {
        System.out.println("Card " + numarCard + " - plata " + suma + " lei");
    }
}

public class AdaptorPaypal implements Plata {
    private PlataPaypal paypal;
    private String email;

    public AdaptorPaypal(PlataPaypal paypal, String email) {
        this.paypal = paypal;
        this.email = email;
    }

    @Override
    public void executaPlata(double suma) {
        paypal.platestePaypal(email, suma);
    }
}

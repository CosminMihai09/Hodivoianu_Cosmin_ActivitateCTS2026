public class Main {
    public static void main(String[] args) {
        SetariAplicatie s1 = SetariAplicatie.getInstanta();
        SetariAplicatie s2 = SetariAplicatie.getInstanta();

        s1.setTema("dark");
        s1.setLimba("en");

        System.out.println(s1);
        System.out.println(s2);

        Meniu meniu1 = new MeniuBuilder()
                .cuFelPrincipal("Pui la cuptor")
                .cuGarnitura("Cartofi")
                .cuBautura("Apa")
                .build();

        Meniu meniu2 = new MeniuBuilder()
                .cuFelPrincipal("Paste")
                .cuDesert("Inghetata")
                .build();

        System.out.println(meniu1);
        System.out.println(meniu2);

        Plata plata1 = new PlataCard("4111-2222-3333");
        plata1.executaPlata(45.5);

        Plata plata2 = new AdaptorPaypal(new PlataPaypal(), "cosmin@gmail.com");
        plata2.executaPlata(89.9);
    }
}

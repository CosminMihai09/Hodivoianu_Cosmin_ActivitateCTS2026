public class CreareProdus {
    public static ProdusMarketing creareProdus(String tip) {
        if (tip.equalsIgnoreCase("poster")){
            return new Postere();
        }
        if (tip.equalsIgnoreCase("sticker")) {
            return new Sticker();
        }
        if (tip.equalsIgnoreCase("flyer")) {
            return new Flyere();
        }
        return null;
    }
}

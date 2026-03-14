public class CreareCard {
    public static CardBancar creareCard(String tip) {
        if(tip.equalsIgnoreCase("standard")) {
            return new CardStandar();
        } else if (tip.equalsIgnoreCase("vip")) {
            return new CardVip();
        } else if (tip.equalsIgnoreCase("premium")) {
            return new CardPremium();
        } else {
            return null;
        }
    }
}

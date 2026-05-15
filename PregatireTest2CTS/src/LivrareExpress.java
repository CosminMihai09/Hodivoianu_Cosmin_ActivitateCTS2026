public class LivrareExpress implements StrategieLivrare {
    /**
     *
     */
    @Override
    public int calculeazaMinute(int distantaKm) {
        return distantaKm * 2 + 10;
    }
}

public class LivrareStandard implements StrategieLivrare {
    @Override
    public int calculeazaMinute(int distantaKm) {
        return distantaKm * 5;
    }
}

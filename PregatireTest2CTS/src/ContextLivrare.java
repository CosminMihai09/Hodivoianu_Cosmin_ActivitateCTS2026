public class ContextLivrare {
    private StrategieLivrare strategie;

    public ContextLivrare(StrategieLivrare strategie) {
        this.strategie = strategie;
    }

    public void setStrategie(StrategieLivrare strategie) {
        this.strategie = strategie;
    }

    public int estimeazaTimp(int distantaKm) {
        return strategie.calculeazaMinute(distantaKm);
    }
}

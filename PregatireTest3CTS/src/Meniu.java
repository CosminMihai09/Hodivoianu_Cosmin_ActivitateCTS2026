public class Meniu {
    private String felPrincipal;
    private String garnitura;
    private String desert;
    private String bautura;

    public void setFelPrincipal(String felPrincipal) {
        this.felPrincipal = felPrincipal;
    }

    public void setGarnitura(String garnitura) {
        this.garnitura = garnitura;
    }

    public void setDesert(String desert) {
        this.desert = desert;
    }

    public void setBautura(String bautura) {
        this.bautura = bautura;
    }

    @Override
    public String toString() {
        return "Meniu{" +
                "felPrincipal='" + felPrincipal + '\'' +
                ", garnitura='" + garnitura + '\'' +
                ", desert='" + desert + '\'' +
                ", bautura='" + bautura + '\'' +
                '}';
    }
}

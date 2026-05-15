public class SetariAplicatie {
    private String tema;
    private String limba;

    private static SetariAplicatie instanta;

    private SetariAplicatie() {
        this.tema = "light";
        this.limba = "ro";
    }

    public static SetariAplicatie getInstanta() {
        if (instanta == null) {
            instanta = new SetariAplicatie();
        }
        return instanta;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public void setLimba(String limba) {
        this.limba = limba;
    }

    @Override
    public String toString() {
        return "SetariAplicatie{" +
                "tema='" + tema + '\'' +
                ", limba='" + limba + '\'' +
                '}';
    }
}

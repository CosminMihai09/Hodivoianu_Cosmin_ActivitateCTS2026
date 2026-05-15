public class FacadeRezervare {
    private SistemRezervari sistem;

    public FacadeRezervare() {
        this.sistem = new SistemRezervari();
    }

    public void rezerva(String data, String nume, int locuri, String email) {
        sistem.verificaDisponibilitate(data);
        sistem.confirmaRezervare(nume, locuri);
        sistem.trimiteEmail(email);
    }
}

public class SistemRezervari {
    public void verificaDisponibilitate(String data) {
        System.out.println("Verific disponibilitate pentru " + data);
    }

    public void confirmaRezervare(String nume, int locuri) {
        System.out.println("Rezervare confirmata: " + nume + ", locuri=" + locuri);
    }

    public void trimiteEmail(String email) {
        System.out.println("Email trimis la " + email);
    }
}

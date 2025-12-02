public class personaje {
    private static final String GestionDinero = null;
    private String nom;
    private int dinero;

    public personaje(String nom, int dinero) {
        this.nom = nom;
        this.dinero = dinero;
    }

    public String getNom() {
        return nom;
    }

    public int getDinero() {
        return dinero;
    }

    public void setDinero(int dinero) {
        this.dinero = dinero;
    }

    public void mostrarInfo() {
        System.out.println(nom + " tiene " + dinero + "$.");
    }

    public static void main(String[] args) {
        personaje jugador = new personaje("Trevor", 500);

        jugador.mostrarInfo();
    }
}

public class GestionDinero {

    public static void gastarDinero(personaje p, int cantidad) {

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor que 0.");
            return;
        }

        if (p.getDinero() < cantidad) {
            System.out.println(p.getNom() + " no tiene suficiente dinero.");
            return;
        }

        p.setDinero(p.getDinero() - cantidad);
        System.out.println(p.getNom() + " gasta " + cantidad + "$ en ropa nueva.");
    }
}

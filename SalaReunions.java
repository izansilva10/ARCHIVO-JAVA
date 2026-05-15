package EsteveHub;

public class SalaReunions extends Espai {
    private boolean teProjector;
    private int capacitatMaxima;

    public SalaReunions(String id, String nom, double metresQuadrats, double preuBaseDiari, boolean teProjector, int capacitatMaxima) {
        super(id, nom, metresQuadrats, preuBaseDiari);
        this.teProjector = teProjector;
        this.capacitatMaxima = capacitatMaxima;
    }

    @Override
    public double obtenirPreuFinal() {
        if (teProjector)
            return preuBaseDiari + 15;
        else
            return preuBaseDiari;
    }

    @Override
    public void imprimirDetalls() {
        System.out.println("Sala Reunions ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Metres quadrats: " + metresQuadrats);
        System.out.printf("Preu base diari: %.2f €\n", preuBaseDiari);
        System.out.println("Té projector: " + (teProjector ? "Sí" : "No"));
        System.out.println("Capacitat màxima: " + capacitatMaxima + " persones");
        System.out.printf("Preu final diari: %.2f €\n", obtenirPreuFinal());
        System.out.println();
    }
}
package EsteveHub;

public class DespatxPrivat extends Espai 
{
    private int numeroTaules;

    public DespatxPrivat(String id, String nom, double metresQuadrats, double preuBaseDiari, int numeroTaules) 
    {
        super(id, nom, metresQuadrats, preuBaseDiari);
        this.numeroTaules = numeroTaules;
    }

    public double obtenirPreuFinal() 
    {
        if (numeroTaules > 3) return preuBaseDiari * 1.10;
        else return preuBaseDiari;
    }

    public void imprimirDetalls() 
    {
        System.out.println("Despatx Privat ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Metres quadrats: " + metresQuadrats);
        System.out.printf("Preu base diari: %.2f €\n", preuBaseDiari);
        System.out.println("Nombre de taules: " + numeroTaules);
        System.out.printf("Preu final diari: %.2f €\n", obtenirPreuFinal());
        System.out.println();
    }
}

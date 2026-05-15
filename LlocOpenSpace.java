package EsteveHub;

public class LlocOpenSpace extends Espai 
{
    private boolean esFixe;

    public LlocOpenSpace(String id, String nom, double metresQuadrats, double preuBaseDiari, boolean esFixe) 
    {
        super(id, nom, metresQuadrats, preuBaseDiari);
        this.esFixe = esFixe;
    }

    @Override
    public double obtenirPreuFinal() 
    {
        if (!esFixe)
            return preuBaseDiari * 0.80;  // 20% descompte
        else
            return preuBaseDiari;
    }

    @Override
    public void imprimirDetalls() 
    {
        System.out.println("OpenSpace ID: " + id);
        System.out.println("Nom: " + nom);
        System.out.println("Metres quadrats: " + metresQuadrats);
        System.out.printf("Preu base diari: %.2f €\n", preuBaseDiari);
        System.out.println("Taula fixa: " + (esFixe ? "Sí" : "No"));
        System.out.printf("Preu final diari: %.2f €\n", obtenirPreuFinal());
        System.out.println();
    }
}
package EsteveHub;

public abstract class Espai 
{
    protected String id;
    protected String nom;
    protected double metresQuadrats;
    protected double preuBaseDiari;

    public Espai(String id, String nom, double metresQuadrats, double preuBaseDiari) 
    {
        this.id = id;
        this.nom = nom;
        this.metresQuadrats = metresQuadrats;
        this.preuBaseDiari = preuBaseDiari;
    }

    // Getters necesarios
    public String getId() 
    { 
        return id; 
    }
    public double getPreuBaseDiari() 
    { 
        return preuBaseDiari; 
    }
    public void setPreuBaseDiari(double preuBaseDiari) 
    { 
        this.preuBaseDiari = preuBaseDiari; 
    }

    // Método polimórfico (se sobrescribe en subclases)
    public double obtenirPreuFinal() 
    {
        return preuBaseDiari;
    }

    public abstract void imprimirDetalls();
}

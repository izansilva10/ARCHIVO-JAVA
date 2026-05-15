package EsteveHub;

public class Reserva implements Facturable 
{
    private String client;
    private Espai espai;
    private int dies;

    public Reserva(String client, Espai espai, int dies) 
    {
        this.client = client;
        this.espai = espai;
        if (dies <= 0) throw new IllegalArgumentException("ERROR: Els dies han de ser > 0");
        this.dies = dies;
    }

    public double generarFactura() 
    {
        return espai.obtenirPreuFinal() * dies;
    }

    // Getters necesarios para el informe
    public String getClient() { return client; }
    public int getDies() { return dies; }
    public Espai getEspai() { return espai; }
}
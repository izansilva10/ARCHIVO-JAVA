package EsteveHub;

import java.util.ArrayList;
import java.util.HashMap;

public class GestorReserves 
{
    private HashMap<String, Espai> espais;
    private ArrayList<Reserva> reserves;

    public GestorReserves() 
    {
        espais = new HashMap<String, Espai>();
        reserves = new ArrayList<Reserva>();
        carregarEspaisInicials();
    }

    private void carregarEspaisInicials() 
    {
        espais.put("D01", new DespatxPrivat("D01", "Executiu", 15, 100, 4));
        espais.put("D02", new DespatxPrivat("D02", "Directiu", 20, 150, 2));
        espais.put("S01", new SalaReunions("S01", "Gran", 30, 80, true, 12));
        espais.put("S02", new SalaReunions("S02", "Petita", 15, 50, false, 6));
        espais.put("O01", new LlocOpenSpace("O01", "Flexible", 40, 25, false));
    }

    public void llistarEspais() 
    {
        if (espais.isEmpty()) 
        {
            System.out.println("No hi ha espais disponibles.");
            return;
        }
        System.out.println("--- LLISTA D'ESPAIS ---");
        for (Espai e : espais.values()) 
        {
            e.imprimirDetalls();
        }
    }

    public void afegirEspai(Espai e) 
    {
        if (espais.containsKey(e.getId())) 
        {
            System.out.println("Ja existeix un espai amb ID " + e.getId());
        } 
        else 
        {
            espais.put(e.getId(), e);
            System.out.println("Espai afegit correctament.");
        }
    }

    public void cercarPerPreu(double min, double max) 
    {
        System.out.printf("Espais amb preu base entre %.2f i %.2f:\n", min, max);
        boolean trobat = false;
        for (Espai e : espais.values()) 
        {
            if (e.getPreuBaseDiari() >= min && e.getPreuBaseDiari() <= max) 
            {
                e.imprimirDetalls();
                trobat = true;
            }
        }
        if (!trobat) System.out.println("No s'han trobat espais en aquest rang.");
    }

    public void crearReserva(String idEspai, String nomClient, int dies) 
    {
        Espai espai = espais.get(idEspai);
        if (espai == null) 
        {
            System.out.println("ERROR: No existeix cap espai amb ID " + idEspai);
            return;
        }
        try 
        {
            Reserva reserva = new Reserva(nomClient, espai, dies);
            reserves.add(reserva);
            System.out.println("Reserva creada correctament.");
        } catch (IllegalArgumentException e) 
        {
            System.out.println(e.getMessage());
        }
    }

    public void informeFacturacio() 
    {
        if (reserves.isEmpty()) 
        {
            System.out.println("No hi ha reserves realitzades.");
            return;
        }
        double total = 0;
        System.out.println("--- INFORME DE FACTURACIÓ ---");
        for (Reserva r : reserves) 
        {
            double importFactura = r.generarFactura();
            total += importFactura;
            System.out.printf("Client: %s, Dies: %d, ID espai: %s, Import: %.2f€\n",
                    r.getClient(), r.getDies(), r.getEspai().getId(), importFactura);
        }
        System.out.printf("TOTAL RECAPTAT: %.2f€\n", total);
    }
}
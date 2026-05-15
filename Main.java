package EsteveHub;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args) 
    {
        GestorReserves gestor = new GestorReserves();
        Scanner sc = new Scanner(System.in);
        int opcio;

        while (true) 
        {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Llistar espais disponibles");
            System.out.println("2. Afegir espai");
            System.out.println("3. Buscar espais per preu");
            System.out.println("4. Realitzar una reserva");
            System.out.println("5. Veure historial de facturació");
            System.out.println("6. Sortir");
            System.out.print("Opció: ");
            opcio = sc.nextInt();
            sc.nextLine();

            if (opcio == 1) 
            {
                gestor.llistarEspais();
            } 
            else if (opcio == 2) 
            {
                afegirEspaiInteractiu(gestor, sc);
            } 
            else if (opcio == 3) 
            {
                System.out.print("Preu mínim: ");
                double min = sc.nextDouble();
                System.out.print("Preu màxim: ");
                double max = sc.nextDouble();
                gestor.cercarPerPreu(min, max);
            } 
            else if (opcio == 4) 
            {
                System.out.print("ID de l'espai: ");
                String id = sc.nextLine();
                System.out.print("Nom del client: ");
                String client = sc.nextLine();
                System.out.print("Dies: ");
                int dies = sc.nextInt();
                gestor.crearReserva(id, client, dies);
            } 
            else if (opcio == 5) 
            {
                gestor.informeFacturacio();
            } 
            else if (opcio == 6) 
            {
                System.out.println("Adeu!");
                sc.close();
                return;
            } 
            else 
            {
                System.out.println("Opció no vàlida");
            }
        }
    }

    private static void afegirEspaiInteractiu(GestorReserves gestor, Scanner sc) 
    {
        System.out.print("ID: ");
        String id = sc.nextLine();
        System.out.print("Nom: ");
        String nom = sc.nextLine();
        System.out.print("Metres quadrats: ");
        double m2 = sc.nextDouble();
        System.out.print("Preu base diari: ");
        double preu = sc.nextDouble();
        System.out.print("Tipus (1:Despatx, 2:Sala, 3:OpenSpace): ");
        int tipus = sc.nextInt();
        sc.nextLine();

        if (tipus == 1) 
        {
            System.out.print("Nombre de taules: ");
            int taules = sc.nextInt();
            gestor.afegirEspai(new DespatxPrivat(id, nom, m2, preu, taules));
        } 
        else if (tipus == 2) 
        {
            System.out.print("Té projector (true/false): ");
            boolean proj = sc.nextBoolean();
            System.out.print("Capacitat màxima: ");
            int cap = sc.nextInt();
            gestor.afegirEspai(new SalaReunions(id, nom, m2, preu, proj, cap));
        } 
        else if (tipus == 3) 
        {
            System.out.print("És fixe (true/false): ");
            boolean fixe = sc.nextBoolean();
            gestor.afegirEspai(new LlocOpenSpace(id, nom, m2, preu, fixe));
        } 
        else 
        {
            System.out.println("Tipus invàlid");
        }
    }
}
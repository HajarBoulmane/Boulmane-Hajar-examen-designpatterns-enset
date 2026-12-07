package net.hajar.logistique.app;

import net.hajar.logistique.legacy.AncienCalculateur;
import net.hajar.logistique.legacy.AncienCalculateurAdapter;
import net.hajar.logistique.modele.*;
import net.hajar.logistique.observer.*;
import net.hajar.logistique.securite.Role;
import net.hajar.logistique.securite.SecurityContext;
import net.hajar.logistique.tarif.*;

public class Main {

    static void essayer(String titre, Runnable action) {
        System.out.println("\n=== " + titre);
        try { action.run(); }
        catch (RuntimeException e) { System.out.println(">> REFUSE : " + e.getMessage()); }
    }

    public static void main(String[] args) {
        Site casa = new Site("CASA", "Casablanca", TypeSite.DEPOT);
        Site rabat = new Site("RBA", "Rabat", TypeSite.CENTRE_TRI);
        Site kenitra = new Site("KNT", "Kenitra", TypeSite.POINT_RELAIS);

        Expedition exp = new Expedition(new Colis("COL-001", 10));
        TableauDeBord dashboard = new TableauDeBord();
        exp.abonner(dashboard);
        exp.abonner(new ServiceInfoClient());

        Troncon t1 = new Troncon(casa, rabat, 90, new TarifStandard());
        Troncon t2 = new Troncon(rabat, kenitra, 45, new TarifExpress());
        exp.ajouterTroncon(t1);
        exp.ajouterTroncon(t2);

        essayer("Cout sans option (attendu 27.2 + 35.4 = 62.6)",
                () -> System.out.println(String.format("Cout = %.2f DH", exp.estimerCout())));

        essayer("Options cumulees sur t1 (+3 +7, attendu 72.6)", () -> {
            t1.ajouterOption(SuiviRenforce::new);
            t1.ajouterOption(ManutentionSpeciale::new);
            System.out.println(String.format("Cout = %.2f DH", exp.estimerCout()));
        });

        essayer("Remplacement de la politique de t2 par l'adaptateur", () -> {
            t2.setPolitique(new AncienCalculateurAdapter(new AncienCalculateur()));
            System.out.println(String.format("Cout = %.2f DH", exp.estimerCout()));
        });

        essayer("Chainage invalide (kenitra -> casa puis rabat -> casa)",
                () -> exp.ajouterTroncon(new Troncon(rabat, casa, 10, new TarifStandard())));

        SecurityContext.getInstance().setRole(Role.CLIENT);
        essayer("expedier() avec le role CLIENT", exp::expedier);
        System.out.println("Etat apres refus : " + exp.getEtatNom());

        essayer("confirmerLivraison() en PREPARATION avec AGENT", () -> {
            SecurityContext.getInstance().setRole(Role.AGENT);
            exp.confirmerLivraison();
        });

        essayer("expedier() avec AGENT", exp::expedier);
        essayer("modifier l'itineraire en EN_TRANSIT",
                () -> exp.retirerTroncon(t2));
        essayer("expedier() une 2e fois", exp::expedier);

        exp.desabonner(dashboard);
        essayer("confirmerLivraison() (dashboard desabonne)", exp::confirmerLivraison);
        essayer("confirmerLivraison() une 2e fois", exp::confirmerLivraison);

        System.out.println("\nEtat final : " + exp.getEtatNom());
    }
}

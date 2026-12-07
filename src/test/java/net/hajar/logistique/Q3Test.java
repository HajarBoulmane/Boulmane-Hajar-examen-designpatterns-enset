package net.hajar.logistique;

import net.hajar.logistique.modele.*;
import net.hajar.logistique.tarif.*;
import net.hajar.logistique.legacy.*;
import net.hajar.logistique.etat.*;
import net.hajar.logistique.observer.*;
import net.hajar.logistique.securite.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.atomic.AtomicInteger;

class Q3Test {

    private Site casa;
    private Site rabat;
    private Colis colis;

    @BeforeEach
    void initialiser() {
        casa = new Site("CAS", "Casablanca", TypeSite.DEPOT);
        rabat = new Site("RAB", "Rabat", TypeSite.CENTRE_TRI);
        colis = new Colis("COLIS-001", 2.0);

        SecurityContext.getInstance().setRole(Role.CLIENT);
    }

    @AfterEach
    void reinitialiserRole() {
        SecurityContext.getInstance().setRole(Role.CLIENT);
    }

    private Troncon creerTroncon(PolitiqueTarifaire politique) {
        return new Troncon(casa, rabat, 100, politique);
    }

    private Expedition creerExpedition() {
        Expedition e = new Expedition(colis);
        e.ajouterTroncon(creerTroncon(new TarifStandard()));
        return e;
    }

    // ==========================================
    // TEST 1 : STRATEGY
    // ==========================================

    @Test
    void testerStrategy() {
        Troncon troncon = creerTroncon(new TarifStandard());

        assertEquals(16.0, troncon.cout(2.0), 0.001);

        troncon.setPolitique(new TarifExpress());

        assertEquals(26.0, troncon.cout(2.0), 0.001);

        System.out.println("STRATEGY : Standard = 16 DH, Express = 26 DH");
    }

    // ==========================================
    // TEST 2 : ADAPTER
    // ==========================================

    @Test
    void testerAdapter() {
        AncienCalculateur ancien = new AncienCalculateur();
        PolitiqueTarifaire adapter =
                new AncienCalculateurAdapter(ancien);

        double resultat = adapter.calculer(2.0, 100);

        assertEquals(16.0, resultat, 0.001);

        // Vérifier l'arrondi du poids en grammes.
        class CalculateurTest extends AncienCalculateur {
            int poidsRecu;

            @Override
            public int prixCentimes(int poidsGrammes, double distanceKm) {
                poidsRecu = poidsGrammes;
                return 1000;
            }
        }

        CalculateurTest calculateur = new CalculateurTest();
        AncienCalculateurAdapter adapterTest =
                new AncienCalculateurAdapter(calculateur);

        assertEquals(10.0, adapterTest.calculer(1.2346, 100), 0.001);
        assertEquals(1235, calculateur.poidsRecu);

        System.out.println("ADAPTER : conversion kg/grammes et centimes/DH OK");
    }

    // ==========================================
    // TEST 3 : DECORATOR
    // ==========================================

    @Test
    void testerDecorator() {
        PolitiqueTarifaire standard = new TarifStandard();

        assertEquals(16.0, standard.calculer(2, 100), 0.001);

        PolitiqueTarifaire suivi =
                new SuiviRenforce(standard);

        assertEquals(19.0, suivi.calculer(2, 100), 0.001);

        PolitiqueTarifaire manutention =
                new ManutentionSpeciale(standard);

        assertEquals(23.0, manutention.calculer(2, 100), 0.001);

        PolitiqueTarifaire deuxOptions =
                new ManutentionSpeciale(
                    new SuiviRenforce(standard)
                );

        assertEquals(26.0, deuxOptions.calculer(2, 100), 0.001);

        System.out.println("DECORATOR : options cumulatives = 26 DH");
    }

    // ==========================================
    // TEST 4 : STATE
    // ==========================================

    @Test
    void testerState() {
        Expedition e = creerExpedition();

        assertEquals("PREPARATION", e.getEtatNom());

        SecurityContext.getInstance().setRole(Role.AGENT);

        e.expedier();

        assertEquals("EN_TRANSIT", e.getEtatNom());

        assertThrows(
            IllegalStateException.class,
            () -> e.ajouterTroncon(creerTroncon(new TarifStandard()))
        );

        assertEquals("EN_TRANSIT", e.getEtatNom());

        e.confirmerLivraison();

        assertEquals("LIVREE", e.getEtatNom());

        assertThrows(
            IllegalStateException.class,
            e::expedier
        );

        assertEquals("LIVREE", e.getEtatNom());

        System.out.println("STATE : PREPARATION -> EN_TRANSIT -> LIVREE");
    }

    @Test
    void refuserExpeditionSansItineraireValide() {
        Expedition e = new Expedition(colis);

        SecurityContext.getInstance().setRole(Role.AGENT);

        assertThrows(
            IllegalStateException.class,
            e::expedier
        );

        assertEquals("PREPARATION", e.getEtatNom());

        System.out.println("STATE : itineraire invalide refuse");
    }

    // ==========================================
    // TEST 5 : OBSERVER
    // ==========================================

    @Test
    void testerObserver() {
        Expedition e = creerExpedition();

        AtomicInteger dashboard = new AtomicInteger(0);
        AtomicInteger client = new AtomicInteger(0);

        ExpeditionObserver observateurDashboard =
            (expedition, ancien, nouveau) -> dashboard.incrementAndGet();

        ExpeditionObserver observateurClient =
            (expedition, ancien, nouveau) -> client.incrementAndGet();

        e.abonner(observateurDashboard);
        e.abonner(observateurClient);

        SecurityContext.getInstance().setRole(Role.AGENT);

        e.expedier();

        assertEquals(1, dashboard.get());
        assertEquals(1, client.get());

        e.desabonner(observateurDashboard);

        e.confirmerLivraison();

        assertEquals(1, dashboard.get());
        assertEquals(2, client.get());

        System.out.println("OBSERVER : notifications et desabonnement OK");
    }

    // ==========================================
    // TEST 6 : CONTROLE D'ACCES ASPECT
    // ==========================================

    @Test
    void testerControleAccesClientRefuse() {
        Expedition e = creerExpedition();

        SecurityContext.getInstance().setRole(Role.CLIENT);

        assertThrows(
            SecurityException.class,
            e::expedier
        );

        assertEquals("PREPARATION", e.getEtatNom());

        System.out.println("SECURITE : CLIENT refuse, etat inchange");
    }

    @Test
    void testerControleAccesAgentAutorise() {
        Expedition e = creerExpedition();

        SecurityContext.getInstance().setRole(Role.AGENT);

        assertDoesNotThrow(e::expedier);

        assertEquals("EN_TRANSIT", e.getEtatNom());

        System.out.println("SECURITE : AGENT autorise");
    }

    // ==========================================
    // TEST 7 : JOURNALISATION ASPECT
    // ==========================================


    @Test
    void testerJournalisation() {
        PrintStream sortieOriginale = System.out;
        ByteArrayOutputStream contenu = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(contenu));

            // Expedition SANS aucun tronçon : itinéraire invalide
            Expedition e = new Expedition(colis);

            boolean valide = e.itineraireValide();
            assertFalse(valide);

            // Doit lever une exception car l'itinéraire est invalide
            assertThrows(
                    IllegalStateException.class,
                    e::estimerCout
            );

        } finally {
            System.setOut(sortieOriginale);
        }

        String logs = contenu.toString();

        assertTrue(logs.contains("Expedition.itineraireValide"));
        assertTrue(logs.contains("SUCCES"));

        assertTrue(logs.contains("Expedition.estimerCout"));
        assertTrue(logs.contains("EXCEPTION"));

        System.out.println("JOURNALISATION : succes et exception verifies");
    }

    // ==========================================
    // TEST 8 : VALIDATIONS
    // ==========================================

    @Test
    void testerValidations() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Colis("C-002", 0)
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> new Troncon(
                casa, rabat, 0, new TarifStandard()
            )
        );

        System.out.println("VALIDATIONS : poids et distance positifs");
    }

    // ==========================================
    // TEST 9 : ITINERAIRE
    // ==========================================

    @Test
    void testerItineraireIncoherent() {
        Site kenitra =
            new Site("KEN", "Kenitra", TypeSite.POINT_RELAIS);

        Site marrakech =
            new Site("MAR", "Marrakech", TypeSite.DEPOT);

        Expedition e = new Expedition(colis);

        e.ajouterTroncon(
            new Troncon(casa, rabat, 100, new TarifStandard())
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> e.ajouterTroncon(
                new Troncon(kenitra, marrakech, 150, new TarifStandard())
            )
        );

        assertEquals(1, e.getItineraire().size());

        System.out.println("ITINERAIRE : troncon incoherent refuse");
    }
}

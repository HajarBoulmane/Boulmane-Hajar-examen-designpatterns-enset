package net.hajar.logistique;

import net.hajar.logistique.builder.*;
import net.hajar.logistique.factory.*;
import net.hajar.logistique.facade.*;
import net.hajar.logistique.modele.*;
import net.hajar.logistique.tarif.*;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Question5Test {

    private Site site(String code, String nom, TypeSite type) {
        return new Site(code, nom, type);
    }

    @Test
    void testerBuilder() {
        Site s1 = site("S1", "Casablanca", TypeSite.DEPOT);
        Site s2 = site("S2", "Rabat", TypeSite.CENTRE_TRI);

        Troncon t1 = new Troncon(s1, s2, 90, new TarifStandard());

        Expedition expedition = new ExpeditionBuilder()
                .avecColis(new Colis("C001", 2))
                .ajouterTroncon(t1)
                .build();

        assertNotNull(expedition);
        assertTrue(expedition.itineraireValide());
    }

    @Test
    void testerFactoryStandard() {
        FabriquePolitiqueTarifaire factory =
                new FabriqueTarifStandard();

        assertInstanceOf(TarifStandard.class,
                factory.creerPolitique());
    }

    @Test
    void testerFactoryExpress() {
        FabriquePolitiqueTarifaire factory =
                new FabriqueTarifExpress();

        assertInstanceOf(TarifExpress.class,
                factory.creerPolitique());
    }

    @Test
    void testerFactoryLegacy() {
        FabriquePolitiqueTarifaire factory =
                new FabriqueTarifLegacy();

        assertInstanceOf(
                net.hajar.logistique.legacy.AncienCalculateurAdapter.class,
                factory.creerPolitique());
    }

    @Test
    void testerFacade() {
        Site s1 = site("S1", "Casa", TypeSite.DEPOT);
        Site s2 = site("S2", "Rabat", TypeSite.CENTRE_TRI);

        Troncon t1 = new Troncon(s1, s2, 90, new TarifStandard());

        ExpeditionFacade facade = new ExpeditionFacade();

        Expedition expedition = facade.creerExpedition(
                new Colis("C002", 2), List.of(t1));

        assertNotNull(expedition);
        assertTrue(facade.calculerCout(expedition) > 0);
        assertEquals("PREPARATION", facade.consulterEtat(expedition));
    }

    @Test
    void builderRefuseItineraireVide() {
        assertThrows(IllegalStateException.class,
                () -> new ExpeditionBuilder()
                        .avecColis(new Colis("C003", 1))
                        .build());
    }

    @Test
    void builderRefuseItineraireDiscontinu() {
        Site s1 = site("S1", "Casa", TypeSite.DEPOT);
        Site s2 = site("S2", "Rabat", TypeSite.CENTRE_TRI);
        Site s3 = site("S3", "Fes", TypeSite.POINT_RELAIS);
        Site s4 = site("S4", "Meknes", TypeSite.DEPOT);

        Troncon t1 = new Troncon(s1, s2, 90, new TarifStandard());
        Troncon t2 = new Troncon(s3, s4, 60, new TarifExpress());

        assertThrows(IllegalArgumentException.class,
                () -> new ExpeditionBuilder()
                        .avecColis(new Colis("C004", 2))
                        .ajouterTroncon(t1)
                        .ajouterTroncon(t2)
                        .build());
    }
}

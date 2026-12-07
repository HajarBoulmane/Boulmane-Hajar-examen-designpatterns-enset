package net.hajar.logistique.facade;

import net.hajar.logistique.builder.ExpeditionBuilder;
import net.hajar.logistique.modele.*;
import net.hajar.logistique.observer.ExpeditionObserver;

import java.util.List;

public class ExpeditionFacade {

    public Expedition creerExpedition(
            Colis colis, List<Troncon> troncons) {

        ExpeditionBuilder builder =
                new ExpeditionBuilder().avecColis(colis);

        for (Troncon troncon : troncons) {
            builder.ajouterTroncon(troncon);
        }

        return builder.build();
    }

    public double calculerCout(Expedition expedition) {
        return expedition.estimerCout();
    }

    public void expedier(Expedition expedition) {
        expedition.expedier();
    }

    public void confirmerLivraison(Expedition expedition) {
        expedition.confirmerLivraison();
    }

    public String consulterEtat(Expedition expedition) {
        return expedition.getEtatNom();
    }

    public void abonner(
            Expedition expedition, ExpeditionObserver observer) {
        expedition.abonner(observer);
    }

    public void desabonner(
            Expedition expedition, ExpeditionObserver observer) {
        expedition.desabonner(observer);
    }
}

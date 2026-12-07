package net.hajar.logistique.etat;

import net.hajar.logistique.modele.Expedition;

public class Preparation implements EtatExpedition {
    @Override public String nom() { return "PREPARATION"; }

    @Override public void modifierItineraire(Expedition e) { /* autorise */ }

    @Override
    public void expedier(Expedition e) {
        if (!e.itineraireValide())
            throw new IllegalStateException("Itineraire invalide : expedition impossible");
        e.changerEtat(new EnTransit());
    }

    @Override
    public void confirmerLivraison(Expedition e) {
        throw new IllegalStateException("Impossible de confirmer la livraison en PREPARATION");
    }
}

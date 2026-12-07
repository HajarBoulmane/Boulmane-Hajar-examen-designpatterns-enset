package net.hajar.logistique.etat;

import net.hajar.logistique.modele.Expedition;

public class EnTransit implements EtatExpedition {
    @Override public String nom() { return "EN_TRANSIT"; }

    @Override
    public void modifierItineraire(Expedition e) {
        throw new IllegalStateException("Itineraire non modifiable en EN_TRANSIT");
    }

    @Override
    public void expedier(Expedition e) {
        throw new IllegalStateException("Expedition deja en transit");
    }

    @Override
    public void confirmerLivraison(Expedition e) {
        e.changerEtat(new Livree());
    }
}

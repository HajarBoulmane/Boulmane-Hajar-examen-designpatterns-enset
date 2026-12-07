package net.hajar.logistique.etat;

import net.hajar.logistique.modele.Expedition;

public class Livree implements EtatExpedition {
    @Override public String nom() { return "LIVREE"; }

    @Override
    public void modifierItineraire(Expedition e) {
        throw new IllegalStateException("Itineraire non modifiable : expedition livree");
    }

    @Override
    public void expedier(Expedition e) {
        throw new IllegalStateException("Expedition deja livree");
    }

    @Override
    public void confirmerLivraison(Expedition e) {
        throw new IllegalStateException("Livraison deja confirmee");
    }
}

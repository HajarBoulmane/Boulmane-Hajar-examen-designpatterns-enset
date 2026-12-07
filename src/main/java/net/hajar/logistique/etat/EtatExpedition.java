package net.hajar.logistique.etat;

import net.hajar.logistique.modele.Expedition;

/** Pattern State. Une operation interdite leve IllegalStateException, l'etat ne change pas. */
public interface EtatExpedition {
    String nom();
    void modifierItineraire(Expedition e);
    void expedier(Expedition e);
    void confirmerLivraison(Expedition e);
}

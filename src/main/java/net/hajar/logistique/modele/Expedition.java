package net.hajar.logistique.modele;

import net.hajar.logistique.etat.EtatExpedition;
import net.hajar.logistique.etat.Preparation;
import net.hajar.logistique.observer.ExpeditionObserver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Expedition {
    private final Colis colis;
    private final List<Troncon> itineraire = new ArrayList<>();
    private final List<ExpeditionObserver> observateurs = new ArrayList<>();
    private EtatExpedition etat = new Preparation();

    public Expedition(Colis colis) {
        if (colis == null) throw new IllegalArgumentException("Colis obligatoire");
        this.colis = colis;
    }

    // ---- itineraire (autorise seulement en PREPARATION, via State)
    public void ajouterTroncon(Troncon t) {
        etat.modifierItineraire(this);
        if (!itineraire.isEmpty()) {
            Site derniereArrivee = itineraire.get(itineraire.size() - 1).getArrivee();
            if (!derniereArrivee.equals(t.getDepart()))
                throw new IllegalArgumentException("Le depart du troncon doit etre l'arrivee du precedent");
        }
        itineraire.add(t);
    }

    public void retirerTroncon(Troncon t) {
        etat.modifierItineraire(this);
        itineraire.remove(t);
    }

    public boolean itineraireValide() {
        if (itineraire.isEmpty()) return false;
        for (int i = 0; i < itineraire.size() - 1; i++) {
            if (!itineraire.get(i).getArrivee().equals(itineraire.get(i + 1).getDepart())) return false;
        }
        return true;
    }

    // ---- cout
    public double estimerCout() {
        if (!itineraireValide()) throw new IllegalStateException("Itineraire invalide : estimation impossible");
        double total = 0;
        for (Troncon t : itineraire) total += t.cout(colis.poidsKg());
        return total;
    }

    // ---- cycle de vie (delegue a l'etat)
    public void expedier() { etat.expedier(this); }
    public void confirmerLivraison() { etat.confirmerLivraison(this); }

    /** Appelee par les etats uniquement. Notifie les observateurs apres un changement reussi. */
    public void changerEtat(EtatExpedition nouvelEtat) {
        String ancien = etat.nom();
        this.etat = nouvelEtat;
        for (ExpeditionObserver o : new ArrayList<>(observateurs))
            o.onEtatChange(this, ancien, nouvelEtat.nom());
    }

    // ---- observer
    public void abonner(ExpeditionObserver o) { observateurs.add(o); }
    public void desabonner(ExpeditionObserver o) { observateurs.remove(o); }

    public Colis getColis() { return colis; }
    public String getEtatNom() { return etat.nom(); }
    public List<Troncon> getItineraire() { return Collections.unmodifiableList(itineraire); }
}

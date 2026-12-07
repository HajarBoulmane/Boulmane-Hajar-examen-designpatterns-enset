package net.hajar.logistique.observer;

import net.hajar.logistique.modele.Expedition;

/** Pattern Observer */
public interface ExpeditionObserver {
    void onEtatChange(Expedition expedition, String ancienEtat, String nouvelEtat);
}

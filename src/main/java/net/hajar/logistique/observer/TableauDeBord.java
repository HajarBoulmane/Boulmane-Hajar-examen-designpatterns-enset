package net.hajar.logistique.observer;

import net.hajar.logistique.modele.Expedition;

public class TableauDeBord implements ExpeditionObserver {
    @Override
    public void onEtatChange(Expedition e, String ancien, String nouveau) {
        System.out.println("[DASHBOARD] " + e.getColis().reference() + " : " + ancien + " -> " + nouveau);
    }
}

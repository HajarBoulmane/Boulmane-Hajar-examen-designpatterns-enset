package net.hajar.logistique.observer;

import net.hajar.logistique.modele.Expedition;

public class ServiceInfoClient implements ExpeditionObserver {
    @Override
    public void onEtatChange(Expedition e, String ancien, String nouveau) {
        System.out.println("[CLIENT] Votre colis " + e.getColis().reference() + " est maintenant : " + nouveau);
    }
}

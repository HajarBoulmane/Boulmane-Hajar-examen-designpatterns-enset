package net.hajar.logistique.builder;

import net.hajar.logistique.modele.*;
import java.util.ArrayList;
import java.util.List;

public class ExpeditionBuilder {

    private Colis colis;
    private final List<Troncon> troncons = new ArrayList<>();

    public ExpeditionBuilder avecColis(Colis colis) {
        if (colis == null)
            throw new IllegalArgumentException("Colis obligatoire");

        this.colis = colis;
        return this;
    }

    public ExpeditionBuilder ajouterTroncon(Troncon troncon) {
        if (troncon == null)
            throw new IllegalArgumentException("Troncon obligatoire");

        troncons.add(troncon);
        return this;
    }

    public Expedition build() {

        if (colis == null)
            throw new IllegalStateException("Colis obligatoire");

        if (troncons.isEmpty())
            throw new IllegalStateException("Itineraire vide");

        Expedition expedition = new Expedition(colis);

        for (Troncon troncon : troncons) {
            expedition.ajouterTroncon(troncon);
        }

        if (!expedition.itineraireValide())
            throw new IllegalStateException("Itineraire invalide");

        return expedition;
    }
}

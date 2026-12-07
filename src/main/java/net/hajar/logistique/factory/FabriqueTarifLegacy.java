package net.hajar.logistique.factory;

import net.hajar.logistique.tarif.PolitiqueTarifaire;
import net.hajar.logistique.legacy.*;

public class FabriqueTarifLegacy
        implements FabriquePolitiqueTarifaire {

    @Override
    public PolitiqueTarifaire creerPolitique() {
        return new AncienCalculateurAdapter(
            new AncienCalculateur()
        );
    }
}

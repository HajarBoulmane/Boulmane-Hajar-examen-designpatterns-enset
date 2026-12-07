package net.hajar.logistique.factory;

import net.hajar.logistique.tarif.*;

public class FabriqueTarifStandard
        implements FabriquePolitiqueTarifaire {

    @Override
    public PolitiqueTarifaire creerPolitique() {
        return new TarifStandard();
    }
}

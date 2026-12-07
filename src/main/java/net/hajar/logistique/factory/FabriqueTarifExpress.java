package net.hajar.logistique.factory;

import net.hajar.logistique.tarif.*;

public class FabriqueTarifExpress
        implements FabriquePolitiqueTarifaire {

    @Override
    public PolitiqueTarifaire creerPolitique() {
        return new TarifExpress();
    }
}

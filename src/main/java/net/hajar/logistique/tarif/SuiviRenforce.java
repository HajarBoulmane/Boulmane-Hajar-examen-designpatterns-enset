package net.hajar.logistique.tarif;

public class SuiviRenforce extends OptionTarifaire {
    public SuiviRenforce(PolitiqueTarifaire enveloppe) { super(enveloppe); }
    @Override protected double supplement() { return 3; }
}

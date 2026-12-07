package net.hajar.logistique.tarif;

public class ManutentionSpeciale extends OptionTarifaire {
    public ManutentionSpeciale(PolitiqueTarifaire enveloppe) { super(enveloppe); }
    @Override protected double supplement() { return 7; }
}

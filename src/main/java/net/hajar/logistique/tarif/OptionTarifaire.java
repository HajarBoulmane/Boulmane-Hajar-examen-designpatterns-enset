package net.hajar.logistique.tarif;

/** Pattern Decorator : une option enveloppe une politique et ajoute un supplement. */
public abstract class OptionTarifaire implements PolitiqueTarifaire {
    protected final PolitiqueTarifaire enveloppe;

    protected OptionTarifaire(PolitiqueTarifaire enveloppe) {
        this.enveloppe = enveloppe;
    }

    protected abstract double supplement();

    @Override
    public double calculer(double poidsKg, double distanceKm) {
        return enveloppe.calculer(poidsKg, distanceKm) + supplement();
    }
}

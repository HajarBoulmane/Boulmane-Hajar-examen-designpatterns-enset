package net.hajar.logistique.legacy;

import net.hajar.logistique.tarif.PolitiqueTarifaire;

/** Pattern Adapter : kg -> grammes arrondis, centimes -> DH. */
public class AncienCalculateurAdapter implements PolitiqueTarifaire {
    private final AncienCalculateur ancien;

    public AncienCalculateurAdapter(AncienCalculateur ancien) { this.ancien = ancien; }

    @Override
    public double calculer(double poidsKg, double distanceKm) {
        int grammes = (int) Math.round(poidsKg * 1000);
        return ancien.prixCentimes(grammes, distanceKm) / 100.0;
    }
}

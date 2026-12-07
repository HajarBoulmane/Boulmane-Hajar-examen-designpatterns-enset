package net.hajar.logistique.tarif;

/** Pattern Strategy */
public interface PolitiqueTarifaire {
    double calculer(double poidsKg, double distanceKm);
}

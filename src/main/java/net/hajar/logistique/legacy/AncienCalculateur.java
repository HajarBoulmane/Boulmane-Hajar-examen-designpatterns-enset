package net.hajar.logistique.legacy;

/** Ancien systeme (Adaptee). Formule fictive : l'enonce ne donne que la signature. */
public class AncienCalculateur {
    public int prixCentimes(int poidsGrammes, double distanceKm) {
        return (int) Math.round(500 + 8 * distanceKm + 0.15 * poidsGrammes);
    }
}

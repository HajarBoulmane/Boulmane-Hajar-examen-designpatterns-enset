package net.hajar.logistique.modele;

import net.hajar.logistique.tarif.OptionTarifaire;
import net.hajar.logistique.tarif.PolitiqueTarifaire;
import java.util.function.Function;

public class Troncon {
    private final Site depart;
    private final Site arrivee;
    private final double distanceKm;
    private PolitiqueTarifaire politique;

    public Troncon(Site depart, Site arrivee, double distanceKm, PolitiqueTarifaire politique) {
        if (depart == null || arrivee == null || politique == null)
            throw new IllegalArgumentException("Sites et politique obligatoires");
        if (distanceKm <= 0) throw new IllegalArgumentException("La distance doit etre strictement positive");
        this.depart = depart;
        this.arrivee = arrivee;
        this.distanceKm = distanceKm;
        this.politique = politique;
    }

    public double cout(double poidsKg) {
        return politique.calculer(poidsKg, distanceKm);
    }

    /** Remplace la politique sans toucher au reste du troncon. */
    public void setPolitique(PolitiqueTarifaire politique) { this.politique = politique; }
    public PolitiqueTarifaire getPolitique() { return politique; }

    /** Ajout dynamique d'une option : troncon.ajouterOption(SuiviRenforce::new) */
    public void ajouterOption(Function<PolitiqueTarifaire, ? extends OptionTarifaire> option) {
        this.politique = option.apply(this.politique);
    }

    public Site getDepart() { return depart; }
    public Site getArrivee() { return arrivee; }
    public double getDistanceKm() { return distanceKm; }
}

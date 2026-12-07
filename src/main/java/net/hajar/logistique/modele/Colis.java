package net.hajar.logistique.modele;

public record Colis(String reference, double poidsKg) {
    public Colis {
        if (poidsKg <= 0) throw new IllegalArgumentException("Le poids doit etre strictement positif");
    }
}

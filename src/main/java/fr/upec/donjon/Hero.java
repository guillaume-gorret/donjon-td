package fr.upec.donjon;

/** Le héros contrôlé par le joueur. */
public class Hero {

    public static final int PV_MAX = 100;
    public static final int FORCE = 20;

    private int pv = PV_MAX;
    private int or = 0;

    public int pv() {
        return pv;
    }

    public int force() {
        return FORCE;
    }

    public int or() {
        return or;
    }

    public void ajouterOr(int montant) {
        or += montant;
    }

    /** Les PV ne descendent jamais sous 0. */
    public void prendreDegats(int degats) {
        if (degats < 0) {
            throw new IllegalArgumentException("Dégâts négatifs : " + degats);
        }
        pv = Math.max(0, pv - degats);
    }

    public boolean estVivant() {
        return pv > 0;
    }
}

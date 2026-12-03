package fr.upec.donjon;

/** Un monstre du donjon. Ses PV dépendent de la difficulté (pvBase). */
public class Monstre {

    private final String nom;
    private final int force;
    private int pv;

    private Monstre(String nom, int pv, int force) {
        this.nom = nom;
        this.pv = pv;
        this.force = force;
    }

    public static Monstre gobelin(int pvBase) {
        return new Monstre("Gobelin", pvBase, 5);
    }

    public static Monstre orc(int pvBase) {
        return new Monstre("Orc", pvBase * 2, 10);
    }

    public static Monstre dragon(int pvBase) {
        return new Monstre("Dragon", pvBase * 5, 15);
    }

    public String nom() {
        return nom;
    }

    public int pv() {
        return pv;
    }

    public int force() {
        return force;
    }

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

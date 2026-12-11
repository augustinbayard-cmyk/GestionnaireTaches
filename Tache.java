
public class Tache {

    private String nom;
    private boolean terminee;

    public Tache(String nom) {
        this.nom = nom;
        this.terminee = false;
    }

    public String getNom() {
        return nom;
    }

    public boolean estTerminee() {
        return terminee;
    }

    public void terminer() {
        terminee = true;
    }

    @Override
    public String toString() {
        if (terminee) {
            return nom + " - Terminée";
        } else {
            return nom + " - À faire";
        }
    }
}

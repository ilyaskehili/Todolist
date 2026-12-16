public class Tache {
    private String nom;
    private String date;
    private boolean finis = false;
    private int niveau;

    public Tache(String tacheNom, int tacheNiveau, String tacheDate) {
        nom = tacheNom;
        date = tacheDate;
        niveau = tacheNiveau;

    }

    public String getNom() {
        return nom;
    }

    public String getDate() {
        return date;
    }

    public boolean getFinis() {
        return finis;
    }

    public int getNiveau() { return niveau; }

    public void setFinis(boolean finis) {
        this.finis = finis;
    }

}

public class Tache {
    private String nom;
    private String date;
    private boolean finis;


    public Tache(String tacheNom, String tacheDate) {
        nom = tacheNom;
        date = tacheDate;
    }

    public String getNom() {
        return nom;
    }

    public String getDate() {
        return date;
    }

}

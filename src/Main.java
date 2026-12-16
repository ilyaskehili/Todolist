import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Tache> taches = new ArrayList<>();
        String nomAP = "MyToDoList";
        System.out.println("===" + nomAP + "===");
        int choix = 0;
        int effacer = 0;
        int valider = 0;
        while (choix != 5) {
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Voir les tâches");
            System.out.println("3. Effacer une tâche");
            System.out.println("4. Valider une tache");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();
            switch (choix) {
                case 1 -> {
                    System.out.println("tapez la tache que vous voulez ajouter");
                    String nom = scanner.nextLine();
                    System.out.println("tapez la niveau de priorité de la tache : 1=haute 2=moyenne 3=basse");
                    int niveau = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("tapez la date ou vous voulez effectuer cette tache");
                    String date = scanner.nextLine();
                    Tache tache = new Tache(nom, niveau, date);
                    taches.add(tache);
                    System.out.println("Vous avez " + taches.size() + " taches");
                }
                case 2 -> {
                    if (taches.isEmpty()) {
                        System.out.println("il n'y a aucune tâche aujourd'hui");
                    } else {
                        for (int i = 0; i < taches.size(); i++)
                            if (taches.get(i).getNiveau() >= 1 && taches.get(i).getNiveau() <= 3) {
                                {
                                    if (taches.get(i).getFinis()) {
                                            System.out.println("Tache n°" + (i + 1) + ": " + taches.get(i).getNom() + " [X] " + " pour le " + taches.get(i).getDate());
                                    } else {
                                        System.out.println("Tache n°" + (i + 1) + ": " + taches.get(i).getNom() + " [ ] " + " pour le " + taches.get(i).getDate());
                                    }
                                }
                            }
                    }
                }
                case 3 -> {
                    System.out.println("Séléctionner la tache a effacer");
                    effacer = scanner.nextInt();
                    scanner.nextLine();
                    if (effacer >= 1 && effacer <= taches.size()) {
                        System.out.println("Tache n°" + effacer + " : " + "'" + taches.remove((effacer - 1)).getNom() + "'" + " a été effacée.");
                    } else {
                        System.out.println("Impossible de taper 0 ou de supprimé une tache inexistante !");
                    }
                }


                case 4 -> {
                    System.out.println("Séléctionner la tache a valider");
                    valider = scanner.nextInt();
                    scanner.nextLine();
                    if (valider >= 1 && valider <= taches.size()) {
                        taches.get((valider - 1)).setFinis(true);
                        System.out.println("Tache n° " + valider + " : " + "'" + taches.get((valider - 1)).getNom() + "'" + " a été validée");
                    } else {
                        System.out.println("Impossible de taper 0 ou de valider une tache inexistante !");
                    }
                }

                case 5 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide, tape 1, 2, 3, 4 ou 5.");
            }
        }
    }
}

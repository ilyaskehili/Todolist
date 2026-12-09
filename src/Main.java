import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> taches = new ArrayList<>();
        String nomAP = "MyToDoList";
        System.out.println("===" + nomAP + "===");
        int choix = 0;
        while (choix != 3) {
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Voir les tâches");
            System.out.println("3. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine();
            switch (choix) {
                case 1 -> {
                    System.out.println("tapez la tache que vous voulez ajouter");
                    taches.add(scanner.nextLine());
                    taches.size();
                    System.out.println("Vous avez " + taches.size() + " taches");
                }
                case 2 -> {
                    if (taches.isEmpty()) {
                        System.out.println("il n'y aucune tâches aujourd'hui");
                    } else {
                        for (int i = 0; i < taches.size(); i++) {
                            System.out.println("Tache n°" + (i + 1) + ": " + taches.get(i));
                            }
                    }
                }
                case 3 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide, tape 1, 2 ou 3.");
            }
        }
    }
}

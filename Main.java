
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> taches = new ArrayList<>();

        int choix;

        do {
            System.out.println("\n===== GESTIONNAIRE DE TACHES =====");
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Afficher les tâches");
            System.out.println("3. Supprimer une tâche");
            System.out.println("4. Terminer une tâche");
            System.out.println("5. Rechercher une tâche");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

        } while (choix != 0);

        System.out.println("Au revoir !");
        scanner.close();
    }
}


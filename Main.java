
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Tache> taches = new ArrayList<>();

        int choix;

        do {
            System.out.println("\n GESTIONNAIRE DE TACHES ");
            System.out.println("1. Ajouter une tâche");
            System.out.println("2. Afficher les tâches");
            System.out.println("3. Supprimer une tâche");
            System.out.println("4. Terminer une tâche");
            System.out.println("5. Rechercher une tâche");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            choix = lireEntier(scanner);


            switch (choix) {

                case 1:
                    System.out.print("Entrez le nom de votre tâche : ");
                    String nouvelleTache = scanner.nextLine();

                    taches.add(new Tache(nouvelleTache));

                    System.out.println("Tâche ajoutée avec succès !");
                    break;
                case 2:
                    if (taches.isEmpty()) {
                        System.out.println("Aucune tâche enregistrée.");
                    } else {
                        System.out.println("\n LISTE DES TACHES ");

                        for (int i = 0; i < taches.size(); i++) {
                            System.out.println((i + 1) + ". " + taches.get(i));
                        }
                    }
                    break;

                case 3:
                    if (taches.isEmpty()) {
                        System.out.println("Aucune tâche à supprimer.");
                    } else {
                        System.out.println(" LISTE DES TACHES ");
                        System.out.println("");

                        for (int i = 0; i < taches.size(); i++) {
                            System.out.println((i + 1) + ". " + taches.get(i));
                        }

                        System.out.print("Numéro de la tâche à supprimer : ");
                        int numero = lireEntier(scanner);

                        if (numero >= 1 && numero <= taches.size()) {
                            taches.remove(numero - 1);
                            System.out.println("Tâche supprimée avec succès !");
                        } else {
                            System.out.println("Numéro invalide.");
                        }
                    }
                    break;

                case 4:
                    if (taches.isEmpty()) {
                        System.out.println("Aucune tâche à terminer.");
                    } else {
                        System.out.println("LISTE DES TACHES");
                        System.out.println("");

                        for (int i = 0; i < taches.size(); i++) {
                            System.out.println((i + 1) + ". " + taches.get(i));
                        }

                        System.out.print("Numéro de la tâche à terminer : ");
                        int numero = Integer.parseInt(scanner.nextLine());

                        if (numero >= 1 && numero <= taches.size()) {
                            taches.get(numero - 1).terminer();
                            System.out.println("Tâche terminée avec succès !");
                        } else {
                            System.out.println("Numéro invalide.");
                        }
                    }
                    break;

                case 5:
                    if (taches.isEmpty()) {
                        System.out.println("Aucune tâche à rechercher.");
                    } else {
                        System.out.print("Entrez le nom de la tâche à rechercher : ");
                        String recherche = scanner.nextLine();

                        boolean trouvee = false;

                        for (int i = 0; i < taches.size(); i++) {
                            if (taches.get(i).getNom().toLowerCase().contains(recherche.toLowerCase())) {
                                System.out.println((i + 1) + ". " + taches.get(i));
                                trouvee = true;
                            }
                        }

                        if (!trouvee) {
                            System.out.println("Aucune tâche correspondante trouvée.");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Test termine");
                    break;

                default:
                    System.out.println("votre choix est invalide.");
            }

        } while (choix != 0);

        scanner.close();
    }

    public static int lireEntier(Scanner scanner) {
        while (true) {
            String saisie = scanner.nextLine();

            try {
                return Integer.parseInt(saisie.trim());
            } catch (NumberFormatException e) {
                System.out.print("Saisie invalide. Entrez un nombre : ");
            }
        }
    }
}
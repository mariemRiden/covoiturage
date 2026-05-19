import java.util.ArrayList;
import java.util.Scanner;

// ============================================================
//  CLASSE PRINCIPALE : Main
//  Menu interactif en console
// ============================================================
public class Main {

    static GestionCovoiturage gestion = new GestionCovoiturage();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // --- Données de démonstration ---
        chargerDonneesDemo();

        int choix;
        do {
            afficherMenu();
            choix = lireEntier();

            switch (choix) {
                case 1: menuAjouterConducteur();   break;
                case 2: menuAjouterPassager();      break;
                case 3: menuAjouterTrajet();        break;
                case 4: menuInscrirePassager();     break;
                case 5: gestion.afficherTousLesTrajets();     break;
                case 6: gestion.afficherTrajetsDisponibles(); break;
                case 7: menuRechercherTrajet();     break;
                case 8: gestion.afficherTousLesUtilisateurs(); break;
                case 9: menuSupprimerTrajet();      break;
                case 10: gestion.afficherStatistiques(); break;
                case 0: System.out.println("\n  Au revoir !\n"); break;
                default: System.out.println("  Choix invalide.");
            }

        } while (choix != 0);

        sc.close();
    }

    // =========================================================
    //  MENU PRINCIPAL
    // =========================================================
    static void afficherMenu() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║     GESTION DE COVOITURAGE           ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Ajouter un conducteur            ║");
        System.out.println("║  2. Ajouter un passager              ║");
        System.out.println("║  3. Créer un trajet                  ║");
        System.out.println("║  4. Inscrire passager à un trajet    ║");
        System.out.println("║  5. Afficher tous les trajets        ║");
        System.out.println("║  6. Trajets disponibles              ║");
        System.out.println("║  7. Rechercher un trajet             ║");
        System.out.println("║  8. Liste des utilisateurs           ║");
        System.out.println("║  9. Supprimer un trajet              ║");
        System.out.println("║ 10. Statistiques                     ║");
        System.out.println("║  0. Quitter                          ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("  Votre choix : ");
    }

    // =========================================================
    //  ACTIONS DU MENU
    // =========================================================

    static void menuAjouterConducteur() {
        System.out.println("\n--- Nouveau conducteur ---");
        System.out.print("Nom       : "); String nom    = sc.next();
        System.out.print("Prénom    : "); String prenom = sc.next();
        System.out.print("Téléphone : "); String tel    = sc.next();
        System.out.print("Voiture   : "); String voiture = sc.next();
        System.out.print("Nb places : "); int places    = lireEntier();

        Conducteur c = new Conducteur(nom, prenom, tel, voiture, places);
        gestion.ajouterUtilisateur(c);
    }

    static void menuAjouterPassager() {
        System.out.println("\n--- Nouveau passager ---");
        System.out.print("Nom         : "); String nom    = sc.next();
        System.out.print("Prénom      : "); String prenom = sc.next();
        System.out.print("Téléphone   : "); String tel    = sc.next();
        System.out.print("Destination : "); String dest   = sc.next();

        Passager p = new Passager(nom, prenom, tel, dest);
        gestion.ajouterUtilisateur(p);
    }

    static void menuAjouterTrajet() {
        System.out.println("\n--- Nouveau trajet ---");

        // Choisir un conducteur
        gestion.afficherTousLesUtilisateurs();
        System.out.print("ID du conducteur : ");
        int idC = lireEntier();
        Utilisateur u = gestion.rechercherUtilisateurParId(idC);

        if (u == null || !(u instanceof Conducteur)) {
            System.out.println("  ✘ Conducteur introuvable.");
            return;
        }

        Conducteur c = (Conducteur) u;
        System.out.print("Ville départ  : "); String depart  = sc.next();
        System.out.print("Ville arrivée : "); String arrivee = sc.next();
        System.out.print("Date (JJ/MM)  : "); String date    = sc.next();
        System.out.print("Prix (DT)     : "); double prix    = lireDouble();

        Trajet t = new Trajet(depart, arrivee, date, prix, c);
        gestion.ajouterTrajet(t);
    }

    static void menuInscrirePassager() {
        System.out.println("\n--- Inscrire un passager à un trajet ---");
        gestion.afficherTrajetsDisponibles();
        System.out.print("ID du trajet   : "); int idT = lireEntier();

        Trajet t = gestion.rechercherTrajetParId(idT);
        if (t == null) { System.out.println("  ✘ Trajet introuvable."); return; }

        gestion.afficherTousLesUtilisateurs();
        System.out.print("ID du passager : "); int idP = lireEntier();

        Utilisateur u = gestion.rechercherUtilisateurParId(idP);
        if (u == null || !(u instanceof Passager)) {
            System.out.println("  ✘ Passager introuvable.");
            return;
        }
        t.ajouterPassager((Passager) u);
    }

    static void menuRechercherTrajet() {
        System.out.println("\n--- Rechercher un trajet ---");
        System.out.println("  1. Par ville de départ");
        System.out.println("  2. Par ville d'arrivée");
        System.out.print("Choix : ");
        int choix = lireEntier();

        System.out.print("Ville : ");
        String ville = sc.next();

        ArrayList<Trajet> resultats;
        if (choix == 1)
            resultats = gestion.rechercherParDepart(ville);
        else
            resultats = gestion.rechercherParArrivee(ville);

        System.out.println("  " + resultats.size() + " trajet(s) trouvé(s) :");
        for (Trajet t : resultats) t.afficherTrajet();
    }

    static void menuSupprimerTrajet() {
        System.out.print("ID du trajet à supprimer : ");
        gestion.supprimerTrajet(lireEntier());
    }

    // =========================================================
    //  DONNÉES DE DÉMONSTRATION
    // =========================================================
    static void chargerDonneesDemo() {
        System.out.println("\n  [Chargement des données de démonstration...]");

        // Conducteurs
        Conducteur c1 = new Conducteur("Ben Ali",  "Karim",  "55001122", "Clio",   3);
        Conducteur c2 = new Conducteur("Mansouri", "Sarra",  "55223344", "Dacia",  4);

        // Passagers
        Passager p1 = new Passager("Trabelsi", "Amine",  "22334455", "Sfax");
        Passager p2 = new Passager("Chaabane", "Rania",  "22556677", "Sousse");
        Passager p3 = new Passager("Hamdi",    "Youssef","22778899", "Sfax");

        // Ajout dans le système (polymorphisme : ArrayList<Utilisateur>)
        gestion.ajouterUtilisateur(c1);
        gestion.ajouterUtilisateur(c2);
        gestion.ajouterUtilisateur(p1);
        gestion.ajouterUtilisateur(p2);
        gestion.ajouterUtilisateur(p3);

        // Trajets
        Trajet t1 = new Trajet("Tunis", "Sfax",   "25/05", 15.0, c1);
        Trajet t2 = new Trajet("Tunis", "Sousse", "26/05",  8.0, c2);

        gestion.ajouterTrajet(t1);
        gestion.ajouterTrajet(t2);

        // Inscrire passagers
        t1.ajouterPassager(p1);
        t1.ajouterPassager(p3);
        t2.ajouterPassager(p2);

        System.out.println("  [Données chargées avec succès]\n");
    }

    // =========================================================
    //  UTILITAIRES
    // =========================================================
    static int lireEntier() {
        while (!sc.hasNextInt()) { sc.next(); System.out.print("  Entier svp : "); }
        return sc.nextInt();
    }

    static double lireDouble() {
        while (!sc.hasNextDouble()) { sc.next(); System.out.print("  Nombre svp : "); }
        return sc.nextDouble();
    }
}

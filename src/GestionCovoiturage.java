import java.util.ArrayList;

// ============================================================
//  CLASSE : GestionCovoiturage
//  Gère les listes de trajets, conducteurs et passagers
//  C'est le "moteur" de l'application
// ============================================================
public class GestionCovoiturage {

    private ArrayList<Trajet>     trajets;      // Liste des trajets
    private ArrayList<Utilisateur> utilisateurs; // Polymorphisme : stocke Conducteur ET Passager

    public GestionCovoiturage() {
        this.trajets      = new ArrayList<>();
        this.utilisateurs = new ArrayList<>();
    }

    // ---------- Gestion des utilisateurs ----------

    public void ajouterUtilisateur(Utilisateur u) {
        utilisateurs.add(u);
        System.out.println("  ✔ Utilisateur ajouté : " + u.getPrenom() + " " + u.getNom() + " (" + u.getRole() + ")");
    }

    public void afficherTousLesUtilisateurs() {
        System.out.println("\n========== LISTE DES UTILISATEURS ==========");
        if (utilisateurs.isEmpty()) {
            System.out.println("  Aucun utilisateur enregistré.");
            return;
        }
        // Polymorphisme : afficherInfo() appelle la bonne version selon le type réel
        for (Utilisateur u : utilisateurs) {
            u.afficherInfo();
        }
    }

    public Utilisateur rechercherUtilisateurParId(int id) {
        for (Utilisateur u : utilisateurs) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    // ---------- Gestion des trajets ----------

    public void ajouterTrajet(Trajet t) {
        trajets.add(t);
        System.out.println("  ✔ Trajet #" + t.getId() + " ajouté : " + t.getVilleDepart() + " → " + t.getVilleArrivee());
    }

    public void afficherTousLesTrajets() {
        System.out.println("\n============= LISTE DES TRAJETS =============");
        if (trajets.isEmpty()) {
            System.out.println("  Aucun trajet enregistré.");
            return;
        }
        for (Trajet t : trajets) {
            t.afficherTrajet();
        }
    }

    public Trajet rechercherTrajetParId(int id) {
        for (Trajet t : trajets) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    // Recherche de trajets par ville de départ
    public ArrayList<Trajet> rechercherParDepart(String ville) {
        ArrayList<Trajet> resultats = new ArrayList<>();
        for (Trajet t : trajets) {
            if (t.getVilleDepart().equalsIgnoreCase(ville)) {
                resultats.add(t);
            }
        }
        return resultats;
    }

    // Recherche de trajets par ville d'arrivée
    public ArrayList<Trajet> rechercherParArrivee(String ville) {
        ArrayList<Trajet> resultats = new ArrayList<>();
        for (Trajet t : trajets) {
            if (t.getVilleArrivee().equalsIgnoreCase(ville)) {
                resultats.add(t);
            }
        }
        return resultats;
    }

    // Afficher uniquement les trajets avec des places disponibles
    public void afficherTrajetsDisponibles() {
        System.out.println("\n===== TRAJETS AVEC PLACES DISPONIBLES =====");
        boolean trouve = false;
        for (Trajet t : trajets) {
            if (t.getPlacesRestantes() > 0) {
                t.afficherTrajet();
                trouve = true;
            }
        }
        if (!trouve) System.out.println("  Aucun trajet disponible pour le moment.");
    }

    // Supprimer un trajet par ID
    public boolean supprimerTrajet(int id) {
        Trajet t = rechercherTrajetParId(id);
        if (t != null) {
            trajets.remove(t);
            System.out.println("  ✔ Trajet #" + id + " supprimé.");
            return true;
        }
        System.out.println("  ✘ Trajet #" + id + " introuvable.");
        return false;
    }

    // Statistiques simples
    public void afficherStatistiques() {
        System.out.println("\n============== STATISTIQUES ==============");
        System.out.println("  Nombre de trajets     : " + trajets.size());
        System.out.println("  Nombre d'utilisateurs : " + utilisateurs.size());

        int conducteurs = 0, passagersInscrits = 0;
        for (Utilisateur u : utilisateurs) {
            if (u instanceof Conducteur) conducteurs++;
        }
        for (Trajet t : trajets) {
            passagersInscrits += t.getPassagers().size();
        }
        System.out.println("  Nombre de conducteurs : " + conducteurs);
        System.out.println("  Passagers sur trajets : " + passagersInscrits);
    }
}

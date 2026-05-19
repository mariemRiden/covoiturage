import java.util.ArrayList;

// ============================================================
//  CLASSE : Trajet
//  Un trajet est proposé par un Conducteur
//  Des Passagers peuvent le rejoindre
// ============================================================
public class Trajet {

    private static int compteur = 1;
    private int id;
    private String villeDepart;
    private String villeArrivee;
    private String date;
    private double prix;
    private Conducteur conducteur;
    private ArrayList<Passager> passagers;  // Collection ArrayList

    public Trajet(String villeDepart, String villeArrivee, String date, double prix, Conducteur conducteur) {
        this.id = compteur++;
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.date = date;
        this.prix = prix;
        this.conducteur = conducteur;
        this.passagers = new ArrayList<>();
    }

    // Ajouter un passager au trajet
    public boolean ajouterPassager(Passager p) {
        if (passagers.size() < conducteur.getNbPlaces()) {
            passagers.add(p);
            System.out.println("  ✔ " + p.getPrenom() + " " + p.getNom() + " a rejoint le trajet #" + id);
            return true;
        } else {
            System.out.println("  ✘ Trajet #" + id + " complet ! Impossible d'ajouter " + p.getPrenom());
            return false;
        }
    }

    // Supprimer un passager
    public boolean supprimerPassager(int idPassager) {
        for (Passager p : passagers) {
            if (p.getId() == idPassager) {
                passagers.remove(p);
                System.out.println("  ✔ Passager retiré du trajet #" + id);
                return true;
            }
        }
        System.out.println("  ✘ Passager introuvable dans ce trajet.");
        return false;
    }

    public int getPlacesRestantes() {
        return conducteur.getNbPlaces() - passagers.size();
    }

    // Affichage du trajet
    public void afficherTrajet() {
        System.out.println("--------------------------------------------");
        System.out.println("  Trajet #" + id + " | " + villeDepart + " → " + villeArrivee);
        System.out.println("  Date: " + date + " | Prix: " + prix + " DT");
        System.out.println("  Conducteur: " + conducteur.getPrenom() + " " + conducteur.getNom()
                + " (" + conducteur.getVoiture() + ")");
        System.out.println("  Places: " + passagers.size() + "/" + conducteur.getNbPlaces()
                + " | Restantes: " + getPlacesRestantes());

        if (!passagers.isEmpty()) {
            System.out.println("  Passagers inscrits:");
            for (Passager p : passagers) {
                System.out.println("    - " + p.getPrenom() + " " + p.getNom());
            }
        } else {
            System.out.println("  Aucun passager inscrit.");
        }
    }

    // Getters
    public int getId() { return id; }
    public String getVilleDepart() { return villeDepart; }
    public String getVilleArrivee() { return villeArrivee; }
    public String getDate() { return date; }
    public double getPrix() { return prix; }
    public Conducteur getConducteur() { return conducteur; }
    public ArrayList<Passager> getPassagers() { return passagers; }
}

// ============================================================
//  CLASSE : Conducteur  (hérite de Utilisateur)
// ============================================================
public class Conducteur extends Utilisateur {

    private String voiture;
    private int nbPlaces;

    public Conducteur(String nom, String prenom, String telephone, String voiture, int nbPlaces) {
        super(nom, prenom, telephone);
        this.voiture = voiture;
        this.nbPlaces = nbPlaces;
    }

    @Override
    public String getRole() { return "CONDUCTEUR"; }

    public String getVoiture() { return voiture; }
    public int getNbPlaces() { return nbPlaces; }

    @Override
    public void afficherInfo() {
        super.afficherInfo();
        System.out.println("     Voiture: " + voiture + " | Places disponibles: " + nbPlaces);
    }
}

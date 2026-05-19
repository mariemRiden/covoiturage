// ============================================================
//  CLASSE ABSTRAITE : Utilisateur
//  Implémente l'interface Personne
//  Conducteur et Passager héritent de cette classe
// ============================================================
public abstract class Utilisateur implements Personne {

    protected String nom;
    protected String prenom;
    protected String telephone;
    protected int id;
    private static int compteur = 1;

    public Utilisateur(String nom, String prenom, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.id = compteur++;
    }

    // Implémentation des méthodes de l'interface
    @Override
    public String getNom() { return nom; }

    @Override
    public String getPrenom() { return prenom; }

    @Override
    public String getTelephone() { return telephone; }

    public int getId() { return id; }

    @Override
    public void afficherInfo() {
        System.out.println("  [" + getRole() + "] ID:" + id + " | " + prenom + " " + nom + " | Tel: " + telephone);
    }
    // Méthode abstraite : chaque sous-classe définit son rôle
    public abstract String getRole();

}

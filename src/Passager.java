// ============================================================
//  CLASSE : Passager  (hérite de Utilisateur)
// ============================================================
public class Passager extends Utilisateur {

    private String destination;

    public Passager(String nom, String prenom, String telephone, String destination) {
        super(nom, prenom, telephone);
        this.destination = destination;
    }

    @Override
    public String getRole() { return "PASSAGER"; }

    public String getDestination() { return destination; }

    @Override
    public void afficherInfo() {
        super.afficherInfo();
        System.out.println("     Destination souhaitée: " + destination);
    }
}

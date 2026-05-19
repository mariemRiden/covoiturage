// ============================================================
//  INTERFACE : Personne
//  Toute personne du système doit implémenter ces méthodes
// ============================================================
public interface Personne {
    String getNom();
    String getPrenom();
    String getTelephone();
    void afficherInfo();
}

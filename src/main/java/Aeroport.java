public class Aeroport {
    protected String code;
    protected String nom;
    protected String ville;

    public Aeroport(String code, String nom, String ville) {
        this.code = code;
        this.nom = nom;
        this.ville = ville;
    }

    public String getCode() {
        return code;

    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }
}

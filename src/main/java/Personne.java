public class Personne {
    protected String nom;
    protected String prenom;
    protected String id;

    //Constructor
    public Personne(String nom, String prenom, String id) {
        this.nom = nom;
        this.prenom = prenom;
        this.id = id;
    }

    //getters setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;

    }

    public String getID() {
        return id;
    }

    public void setID(String id) {
        this.id = id;
    }



}


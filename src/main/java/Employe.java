public class Employe extends Personne {

    protected String matricule;
    protected String role;

    public Employe(String nom, String prenom, String id, String matricule, String role) {
        super(nom, prenom, id);
        this.matricule = matricule;
        this.role = role;
    }

}

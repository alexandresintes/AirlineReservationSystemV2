public class Pilote extends Employe {
    protected String numLicence;

    public Pilote(String nom, String prenom, String id, String matricule, String role, String numLicence) {
        super(nom, prenom, id, matricule, role);
        this.numLicence = numLicence;
    }

}

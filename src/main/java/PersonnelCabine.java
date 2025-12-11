public class PersonnelCabine extends Employe {
    protected String specialite;

    public PersonnelCabine(String nom, String prenom, String id, String matricule, String role, String specialite) {
        super(nom, prenom, id, matricule, role);
        this.specialite = specialite;
    }
}

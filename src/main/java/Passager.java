public class Passager extends Personne {
    protected String numPasseport;

    public Passager(String nom, String prenom, String id, String numPasseport) {
        super(nom, prenom, id);
        this.numPasseport = numPasseport;
    }
}

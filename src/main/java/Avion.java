public class Avion {
    protected String idAvion;
    protected String modele;
    protected int capacite;

    public Avion(String idAvion, String modele, int capacite) {
        this.idAvion = idAvion;
        this.modele = modele;
        this.capacite = capacite;

    }

    public String getIdAvion() {
        return idAvion;
    }

    public void setIdAvion(String idAvion) {
        this.idAvion = idAvion;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }
    public int getCapacite() {
        return capacite;
    }

    public void setCapacite() {
        this.capacite = capacite;
    }
}

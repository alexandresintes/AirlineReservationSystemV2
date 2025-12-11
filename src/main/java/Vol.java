import java.util.List;

public class Vol {
    protected String numeroVol;
    protected Aeroport aeroportDepart;
    protected Aeroport aeroportArrivee;
    protected String date;
    protected String heure;
    protected Avion avion;
    protected Pilote pilote;
    protected List<PersonnelCabine> personnelCabine;

    public Vol(String numeroVol, Aeroport aeroportDepart, Aeroport aeroportArrivee,
               String date, String heure, Avion avion, Pilote pilote, List<PersonnelCabine> personnelCabine) {
        this.numeroVol = numeroVol;
        this.aeroportDepart = aeroportDepart;
        this.aeroportArrivee = aeroportArrivee;
        this.date = date;
        this.heure = heure;
        this.avion = avion;
        this.pilote = pilote;
        this.personnelCabine = personnelCabine;
    }
    public String getNumeroVol() {
        return numeroVol;
    }

    public void setNumeroVol(String numeroVol) {
        this.numeroVol = numeroVol;
    }

    public Aeroport getAeroportDepart() {
        return aeroportDepart;
    }

    public void setAeroportDepart(Aeroport aeroportDepart) {
        this.aeroportDepart = aeroportDepart;
    }

    public Aeroport getAeroportArrivee() {
        return aeroportArrivee;
    }

    public void setAeroportArrivee(Aeroport aeroportArrivee) {
        this.aeroportArrivee = aeroportArrivee;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getHeure() {
        return heure;
    }

    public void setHeure(String heure) {
        this.heure = heure;
    }

    public Avion getAvion() {
        return avion;
    }

    public void setAvion(Avion avion) {
        this.avion = avion;
    }

    public Pilote getPilote() {
        return pilote;
    }

    public void setPilote(Pilote pilote) {
        this.pilote = pilote;
    }

    public List<PersonnelCabine> getPersonnelCabine() {
        return personnelCabine;
    }

    public void setPersonnelCabine(List<PersonnelCabine> personnelCabine) {
        this.personnelCabine = personnelCabine;
    }

    public void affecterVol(Avion avion, Pilote pilote, List<PersonnelCabine> personnelCabine) {
        this.avion = avion;
        this.pilote = pilote;
        this.personnelCabine =personnelCabine;
    }

    public String obtenirVol() {
        return "Vol" + numeroVol + " : " + aeroportDepart.getCode() + " -> " + aeroportArrivee.getCode() + " le " + date + " à " + heure;

    }

    public static void planifierVol(List<Vol> listeVols, Vol vol) {
        listeVols.add(vol);
    }

    public static boolean annulerVol(List<Vol> listeVols, String numeroVol) {
        for (Vol v : listeVols) {
            if (v.getNumeroVol().equals(numeroVol)) {
                listeVols.remove(v);
                return true;

            }

        }
        return false;

    }


}

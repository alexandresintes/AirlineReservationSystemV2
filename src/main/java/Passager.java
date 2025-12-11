import java.util.ArrayList;
import java.util.List;


public class Passager extends Personne {
    protected String numPasseport;
    protected List<Reservation> reservations;

    public Passager(String nom, String prenom, String id, String numPasseport) {
        super(nom, prenom, id);
        this.numPasseport = numPasseport;
        this.reservations = new ArrayList<>();
    }

    public Reservation reserverVol(Vol vol) {
        Reservation reservation = new Reservation("R" + (reservations.size() + 1), this, vol);
        reservations.add(reservation);
        return reservation;
    }
    public List<Reservation> obtenirReservations() {
        return reservations;
    }

    public boolean annulerReservation(String numReservation) {
        for (Reservation reservation : reservations) {
            if (reservation.getNumReservation().equals(numReservation)) {
                reservations.remove(reservation);
                return true;
            }
        }
        return false;
    }
    public String getNumPasseport() {
        return numPasseport;
    }

}

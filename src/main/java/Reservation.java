public class Reservation {
    protected String numReservation;
    protected Passager passager;
    protected Vol vol;

    public Reservation(String numReservation, Passager passager, Vol vol) {
        this.numReservation = numReservation;
        this.passager = passager;
        this.vol = vol;

    }

    public String getNumReservation() {
        return numReservation;
    }

    public void setNumReservation(String numReservation) {
        this.numReservation = numReservation;
    }

    public Passager getPassager() {
        return passager;

    }

    public void setPassager(Passager passager) {
        this.passager = passager;
    }

    public Vol getVol() {
        return vol;
    }

    public void setVol(Vol vol) {
        this.vol = vol;
    }



}

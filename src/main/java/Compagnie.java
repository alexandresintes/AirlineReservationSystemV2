import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class Compagnie {

    private List<Vol> vols = new ArrayList<>();

    public List<Vol> getVols() {
        return vols;
    }

    public void importFlights(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] data = ligne.split(",");

                String numero = data[0];
                String codeDepart = data[1];
                String codeArrivee = data[2];
                String date = data[3];
                String heure = data[4];

                Aeroport dep = new Aeroport(codeDepart, codeDepart, "N/A");
                Aeroport arr = new Aeroport(codeArrivee, codeArrivee, "N/A");

                Vol vol = new Vol(numero, dep, arr, date, heure, null, null, null);

                vols.add(vol);
            }

        } catch (Exception e) {
            System.out.println("Erreur lecture fichier : " + e.getMessage());
        }
    }

    public void saveReservationFile(String filePath, Reservation reservation) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {

            String ligne = reservation.getPassager().getNumPasseport() + "," +
                    reservation.getPassager().getNom() + "," +
                    reservation.getPassager().getPrenom() + "," +
                    reservation.getVol().getNumeroVol();

            bw.write(ligne);
            bw.newLine();

        } catch (Exception e) {
            System.out.println("Erreur écriture fichier : " + e.getMessage());
        }
}

}

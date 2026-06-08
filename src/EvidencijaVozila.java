import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EvidencijaVozila {
    private List<Vozilo> vozila = new ArrayList<>();

    public void dodavanjeVozila(Vozilo vozilo) {
        vozila.add(vozilo);
    }

    public void spremiPodatkeUDatoteku(String datoteka) throws IOException {
        try(PrintWriter out = new PrintWriter(new FileWriter(datoteka))) {
            for (Vozilo vozilo : vozila) {
                if(vozilo instanceof Automobil){
                    out.println("Automobil");
                }else if (vozilo instanceof Motocikl){
                    out.println("Motocikl");
                }
                out.println(vozilo.getMarka());
                out.println(vozilo.getGodinaProizvodnje());
                out.println(vozilo.getRegBroj());

                if(vozilo instanceof Automobil){
                    out.println(((Automobil)vozilo).getBrojVrata());
                } else if(vozilo instanceof Motocikl){
                    out.println(((Motocikl) vozilo).getTipMotora());
                }
            }
        }
    }
    public void ucitajPodatkeIzDatoteke(String datoteka) throws IOException, NeispravnipodaciException {
        try(BufferedReader in = new BufferedReader(new FileReader(datoteka))) {
            String red;
            while ((red = in.readLine()) != null) {
                String tipVozila = red.trim();
                String marka = in.readLine().trim();
                int godinaProizvodnje = Integer.parseInt(in.readLine().trim());
                String regBroj = in.readLine().trim();

                switch (tipVozila) {
                    case "Automobil":
                        int brojVrata = Integer.parseInt(in.readLine().trim());
                        dodavanjeVozila(new Automobil(marka , regBroj , godinaProizvodnje , brojVrata));
                        break;
                    case "Motocikl":
                        String tipMotora = in.readLine().trim();
                        dodavanjeVozila(new Motocikl(marka , regBroj , godinaProizvodnje , tipMotora));
                        break;
                    default:
                        throw new NeispravnipodaciException("Nepoznati tip vozila: " + tipVozila);
                }
            }
        }
    }

    public void prikaziVozila(){
        for(Vozilo vozilo : vozila){
            vozilo.prikaziPodatke();
        }
    }

    public List<Vozilo> getVozila() {
        return vozila;
    }
}

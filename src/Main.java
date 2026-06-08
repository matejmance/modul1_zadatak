import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try{
            Automobil auto = new Automobil("Renault", "ZG-1111-DS" ,2021,3 );
            Motocikl motor = new Motocikl("Vespa" , "ZG-2222-DS", 2022 , "Skuter");

            EvidencijaVozila dodavanje = new EvidencijaVozila();
            dodavanje.dodavanjeVozila(auto);
            dodavanje.dodavanjeVozila(motor);

            dodavanje.spremiPodatkeUDatoteku("vozila.txt");

            EvidencijaVozila ucitavanje = new EvidencijaVozila();
            ucitavanje.ucitajPodatkeIzDatoteke("vozila.txt");


            System.out.println("EVIDENCIJA VOZILA : ");
            auto.prikaziPodatke();
            motor.prikaziPodatke();

            System.out.println();
            System.out.println("EVIDENCIJA VOZILA UCITAVANJEM : ");

            ucitavanje.prikaziVozila();

        } catch(NeispravnipodaciException | IOException e){
            System.out.println(e.getMessage());
        }
    }
}

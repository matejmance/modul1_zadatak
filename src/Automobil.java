
public class Automobil extends Vozilo {
    private int brojVrata;

    public Automobil(String marka, String regBroj, int godinaProizvodnje, int brojVrata) throws NeispravnipodaciException {
        super(marka, regBroj, godinaProizvodnje);
        if (brojVrata < 0 || brojVrata > 6) {
            throw new NeispravnipodaciException("Neispravan broj vrata");
        }
        this.brojVrata = brojVrata;
    }

    public int getBrojVrata() {
        return brojVrata;
    }


    @Override
    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Broj Vrata: " + brojVrata);
    }
}

public class Motocikl extends Vozilo {
    private String tipMotora;

    public Motocikl(String marka, String regBroj, int godinaProizvodnje, String tipMotora) throws NeispravnipodaciException {
        super(marka, regBroj, godinaProizvodnje);
        if (tipMotora == null) {
            throw new NeispravnipodaciException("Tip motora ne postoji");
        }
        this.tipMotora = tipMotora;
    }

    public String getTipMotora() {
        return tipMotora;
    }


    @Override
    public void prikaziPodatke() {
        super.prikaziPodatke();
        System.out.println("Tip motora: " + tipMotora);
    }
}

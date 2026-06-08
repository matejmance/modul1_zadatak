public class Vozilo {
    private String marka;
    private String regBroj;
    private int godinaProizvodnje;

    public Vozilo(String marka, String regBroj, int godinaProizvodnje) throws NeispravnipodaciException {
        this.marka = marka;
        this.regBroj = regBroj;
        this.godinaProizvodnje = godinaProizvodnje;

        if(godinaProizvodnje < 0) {
            throw new NeispravnipodaciException("Neispravna godina proizvodnje");
        }
    }

    public String getMarka() {
        return marka;
    }

    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }

    public String getRegBroj() {
        return regBroj;
    }





    public void prikaziPodatke() {
        System.out.println("Marka vozila : " + marka);
        System.out.println("Registracijska oznaka : " + regBroj);
        System.out.println("Godina proizvodnje :  " + godinaProizvodnje);
    }


}

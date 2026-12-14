public abstract class Fastighet {
    protected int area;
    protected int pris;
    protected int antalRum;
    protected String adress;
    protected String besittare;
    protected int antalToaletter;

    Fastighet(int area, int pris, String adress, String besittare) {
        this.area = area;
        this.pris = pris;
        this.adress = adress;
        this.besittare = besittare;
    }
}

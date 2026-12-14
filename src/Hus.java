public abstract class Hus extends Fastighet {
    Hus(int area, int pris, int antalRum, String adress, String besittare, int antalToaletter) {
        super(area, pris, adress, besittare);
        this.antalToaletter = antalToaletter;
        this.antalRum = antalRum;
    }
}

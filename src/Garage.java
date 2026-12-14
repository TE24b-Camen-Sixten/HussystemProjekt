public class Garage extends Fastighet {
    private int bilArea;
    private int förvaringsArea;

    Garage(int totalArea, int pris, String adress, String besittare, int bilArea) {
        super(totalArea, pris, adress, besittare);

        this.bilArea = bilArea;
        förvaringsArea = totalArea - bilArea;
    }
}

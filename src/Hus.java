public abstract class Hus extends byggnad {
    protected int rum;
    protected int toalett;

    Hus(int rum, int toalett, String adress, String besittare, int pris, int area) {
        super(pris, adress, besittare, area);
        this.rum = rum;
        this.toalett = toalett;
    }

    
}
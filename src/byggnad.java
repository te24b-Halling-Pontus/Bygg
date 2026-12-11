public abstract class byggnad {
    protected String adress;
    protected String besittare;
    protected int pris;
    protected int totalArea;

    protected byggnad(int pris, String adress, String besittare, int totalArea) {
        this.pris = pris;
        this.adress = adress;
        this.besittare = besittare;
        this.totalArea = totalArea;
    }

}
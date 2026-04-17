package is.vinnsla;

public class Kvikmynd {

    private String titill;
    private String leikstjori;
    private int lengd;
    private int utgafuar;
    private double einkunn;

    public Kvikmynd(String titill, String leikstjori, int lengd, int utgafuar, double einkunn) {
        this.titill = titill;
        this.leikstjori = leikstjori;
        this.lengd = lengd;
        this.utgafuar = utgafuar;
        this.einkunn = einkunn;
    }

    public String getTitill() { return titill; }
    public void setTitill(String titill) { this.titill = titill; }

    public String getLeikstjori() { return leikstjori; }
    public void setLeikstjori(String leikstjori) { this.leikstjori = leikstjori; }

    public int getLengd() { return lengd; }
    public void setLengd(int lengd) { this.lengd = lengd; }

    public int getUtgafuar() { return utgafuar; }
    public void setUtgafuar(int utgafuar) { this.utgafuar = utgafuar; }

    public double getEinkunn() { return einkunn; }
    public void setEinkunn(double einkunn) { this.einkunn = einkunn; }

    @Override
    public String toString() {
        return titill + " (" + utgafuar + ")";
    }
}

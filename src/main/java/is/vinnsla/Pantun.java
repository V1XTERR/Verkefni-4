package is.vinnsla;

public class Pantun {

    private Kvikmynd kvikmynd;
    private String dagsetning;
    private int fjoldiMida;

    public Pantun(Kvikmynd kvikmynd, String dagsetning, int fjoldiMida) {
        this.kvikmynd = kvikmynd;
        this.dagsetning = dagsetning;
        this.fjoldiMida = fjoldiMida;
    }

    public Kvikmynd getKvikmynd() { return kvikmynd; }
    public String getDagsetning() { return dagsetning; }
    public void setDagsetning(String dagsetning) { this.dagsetning = dagsetning; }
    public int getFjoldiMida() { return fjoldiMida; }
    public void setFjoldiMida(int fjoldiMida) { this.fjoldiMida = fjoldiMida; }

    @Override
    public String toString() {
        return kvikmynd.getTitill() + " - " + dagsetning + " (" + fjoldiMida + " midar)";
    }
}

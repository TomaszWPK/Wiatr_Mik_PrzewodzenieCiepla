package PrzewodzenieTempWPrecie06;

public class HeatEngine {
    private int liczbaPunktow;
    private double[] temperaturaAktualna;
    private double[] temperaturaNastepna;
    private double r;

    public HeatEngine(int liczbaPunktow, double wspolczynnikPrzewodzenia, double krokCzasowy,
                      double odlegloscMiedzyPunktami, double tempL, double tempP, double tempPocz) {

        this.liczbaPunktow = liczbaPunktow;
        this.temperaturaAktualna = new double[liczbaPunktow];
        this.temperaturaNastepna = new double[liczbaPunktow];

        // Warunek stabilności: r = (alpha * dt) / (dx^2)
        this.r = wspolczynnikPrzewodzenia * krokCzasowy / (odlegloscMiedzyPunktami * odlegloscMiedzyPunktami);

        if (r > 0.5) {
            System.out.println("OSTRZEŻENIE: r = " + r + ". Wyniki mogą być błędne (niestabilność)!");
        }

        // Inicjalizacja temperatur
        for (int i = 0; i < liczbaPunktow; i++) {
            this.temperaturaAktualna[i] = tempPocz;
        }
        this.temperaturaAktualna[0] = tempL;
        this.temperaturaAktualna[liczbaPunktow - 1] = tempP;
    }

    public void obliczKrok() {
        // Brzegi pozostają stałe (warunki Dirichleta)
        temperaturaNastepna[0] = temperaturaAktualna[0];
        temperaturaNastepna[liczbaPunktow - 1] = temperaturaAktualna[liczbaPunktow - 1];

        // Schemat jawny dla punktów wewnętrznych
        for (int i = 1; i < liczbaPunktow - 1; i++) {
            temperaturaNastepna[i] = temperaturaAktualna[i] + r * (temperaturaAktualna[i + 1] - 2.0 * temperaturaAktualna[i] + temperaturaAktualna[i - 1]);
        }

        // Przepisanie wyników: Następny krok staje się aktualnym
        System.arraycopy(temperaturaNastepna, 0, temperaturaAktualna, 0, liczbaPunktow);
    }

    public double[] getTemperatury() {
        return temperaturaAktualna;
    }

    public int getLiczbaPunktow() {
        return liczbaPunktow;
    }
}
package PrzewodzenieTempWPrecie06;

//T_i^{n+1} = T_i^n + α * (Δt / Δx²) * (T_{i+1}^n - 2*T_i^n + T_{i-1}^n)
public class HeatSimulation06 {
    private int liczbaPunktow; // liczba punktów w pręcie
    private double[] temperaturaAktualna;
    private double[] temperaturaNastepna;
    private double wspolczynnikPrzewodzenia; // alpha
    private double krokCzasowy; // deltaT
    private double odlegloscMiedzyPunktami; // deltaX
    private int liczbaKrokow; // liczba kroków czasowych

    public double[] getTemperaturaAktualna() {
        return temperaturaAktualna;
    }

    public int getLiczbaPunktow() {
        return liczbaPunktow;
    }

    public double[] getTemperaturaNastepna() {
        return temperaturaNastepna;
    }

    public double getWspolczynnikPrzewodzenia() {
        return wspolczynnikPrzewodzenia;
    }

    public double getKrokCzasowy() {
        return krokCzasowy;
    }

    public double getOdlegloscMiedzyPunktami() {
        return odlegloscMiedzyPunktami;
    }

    public int getLiczbaKrokow() {
        return liczbaKrokow;
    }

    public HeatSimulation06(int liczbaPunktow, double wspolczynnikPrzewodzenia, double krokCzasowy,
                            double odlegloscMiedzyPunktami, int liczbaKrokow,
                            double temperaturaLewa, double temperaturaPrawa, double temperaturaPoczatkowa) {
        this.liczbaPunktow = liczbaPunktow;
        this.wspolczynnikPrzewodzenia = wspolczynnikPrzewodzenia;
        this.krokCzasowy = krokCzasowy;
        this.odlegloscMiedzyPunktami = odlegloscMiedzyPunktami;
        this.liczbaKrokow = liczbaKrokow;

        temperaturaAktualna = new double[liczbaPunktow];
        temperaturaNastepna = new double[liczbaPunktow];

        // ustawienie temperatur początkowych
        for (int i = 0; i < liczbaPunktow; i++) {
            temperaturaAktualna[i] = temperaturaPoczatkowa;
        }
        temperaturaAktualna[0] = temperaturaLewa;
        temperaturaAktualna[liczbaPunktow - 1] = temperaturaPrawa;
        if (wspolczynnikPrzewodzenia <= 0) {
            throw new IllegalArgumentException("Współczynnik przewodzenia musi być dodatni.");
        }

    }
    public void uruchomSymulacje() {
        // 1. Obliczamy r (współczynnik stabilności)
        double r = (wspolczynnikPrzewodzenia * krokCzasowy) / (odlegloscMiedzyPunktami * odlegloscMiedzyPunktami);

        // 2. Jeśli r > 0.5, natychmiast wyrzucamy błąd i zatrzymujemy program
        if (r > 0.5) {
            throw new IllegalArgumentException(
                    String.format("\n[BŁĄD STABILNOŚCI]: Symulacja nie działa! \n" +
                                    "Wartość r = %.4f (limit to 0.5).\n" +
                                    "Zmniejsz krokCzasowy lub zwiększ odlegloscMiedzyPunktami.\n" +
                                    "Maksymalny bezpieczny krok czasowy dla Twoich danych to: %.6f",
                            r, (0.5 * odlegloscMiedzyPunktami * odlegloscMiedzyPunktami) / wspolczynnikPrzewodzenia)
            );
        }

        System.out.printf("Parametry stabilne (r = %.4f). Start symulacji...\n", r);

        // 3. Reszta obliczeń
        for (int krok = 0; krok < liczbaKrokow; krok++) {
            temperaturaNastepna[0] = temperaturaAktualna[0];
            temperaturaNastepna[liczbaPunktow - 1] = temperaturaAktualna[liczbaPunktow - 1];

            for (int i = 1; i < liczbaPunktow - 1; i++) {
                temperaturaNastepna[i] = temperaturaAktualna[i] + r * (
                        temperaturaAktualna[i + 1] - 2 * temperaturaAktualna[i] + temperaturaAktualna[i - 1]
                );
            }

            System.arraycopy(temperaturaNastepna, 0, temperaturaAktualna, 0, liczbaPunktow);
            wypiszTemperatury(krok);
        }
    }


    private void wypiszTemperatury(int krok) {
        System.out.printf("Krok %d: ", krok);
        for (double temp : temperaturaAktualna) {
            System.out.printf("%.2f ", temp);
        }
        System.out.println();
    }

}
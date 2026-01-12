package PrzewodzenieTempWPrecie06;
import javax.swing.SwingUtilities;

//public class Main {
//    public static void main(String[] args) {
//        HeatSimulation06 symulacja = new HeatSimulation06(
//                10,        // liczba punktów
//                0.01,      // współczynnik przewodzenia ciepła
//                0.5,       // krok czasowy
//                0.1,       // odległość między punktami
//                15,        // liczba kroków czasowych
//                100.0,     // temperatura lewego końca
//                50.0,      // temperatura prawego końca
//                20.0       // temperatura początkowa w środku
//        ); r = współczynnik przewodzenia ciepła * krok czasowy  / odległość między punktami^2  < 0,5
//
//        symulacja.uruchomSymulacje();
//    }
//}
import java.util.Scanner;

public class  Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int liczbaPunktow = 10;
        double alpha = 0.01;
        double deltaT = 0.4;
        double deltaX = 0.1;
        int liczbaKrokow = 15;
        double tempLewa = 100.0;
        double tempPrawa = 50.0;
        double tempStart = 20.0;

        System.out.println("=== Symulacja przewodzenia ciepła w pręcie ===");
        System.out.println("Domyślne parametry:");
        System.out.printf("Punkty=%d, α=%.3f, Δt=%.2f, Δx=%.2f, kroki=%d, Tlewa=%.1f, Tprawa=%.1f, Tpocz=%.1f%n",
                liczbaPunktow, alpha, deltaT, deltaX, liczbaKrokow, tempLewa, tempPrawa, tempStart);

        System.out.print("Czy chcesz zmienić parametry? (tak/nie): ");
        String decyzja = scanner.next();

        if (decyzja.equalsIgnoreCase("tak")) {
            System.out.print("Podaj liczbę punktów w pręcie: ");
            liczbaPunktow = scanner.nextInt();

            System.out.print("Podaj współczynnik przewodzenia ciepła α: ");
            alpha = scanner.nextDouble();

            System.out.print("Podaj krok czasowy Δt: ");
            deltaT = scanner.nextDouble();

            System.out.print("Podaj odległość między punktami Δx: ");
            deltaX = scanner.nextDouble();

            System.out.print("Podaj liczbę kroków czasowych: ");
            liczbaKrokow = scanner.nextInt();

            System.out.print("Podaj temperaturę lewej granicy: ");
            tempLewa = scanner.nextDouble();

            System.out.print("Podaj temperaturę prawej granicy: ");
            tempPrawa = scanner.nextDouble();

            System.out.print("Podaj temperaturę początkową: ");
            tempStart = scanner.nextDouble();
        }



        // Uruchomienie symulacji
        final HeatSimulation06 symulacja = new HeatSimulation06(
                liczbaPunktow, alpha, deltaT, deltaX, liczbaKrokow,
                tempLewa, tempPrawa, tempStart
        );
        final double L= tempLewa;
        final double P= tempPrawa;
        final double S = tempStart;

        symulacja.uruchomSymulacje();

        SwingUtilities.invokeLater(() -> {
            // Tworzymy obiekt naszej aplikacji
            HeatSimulationApp aplikacja = new HeatSimulationApp(symulacja, L, P, S);

            // Ustawiamy widoczność okna
            aplikacja.setVisible(true);
        });
    }
}
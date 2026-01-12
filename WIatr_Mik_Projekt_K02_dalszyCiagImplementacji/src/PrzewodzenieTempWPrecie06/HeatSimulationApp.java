package PrzewodzenieTempWPrecie06;

import javax.swing.*;
import java.awt.*;

public class HeatSimulationApp extends JFrame {
    private HeatEngine engine;
    private WykresPanel panelWykresu;

    public HeatSimulationApp(HeatSimulation06 sym, double tempL, double tempP, double tempPocz)  {
        // 1. Inicjalizacja silnika (punkty, przewodzenie, dt, dx, tempL, tempP, tempPocz)
        engine = new HeatEngine(sym.getLiczbaPunktow(),sym.getWspolczynnikPrzewodzenia(),sym.getKrokCzasowy(),sym.getOdlegloscMiedzyPunktami(),tempL,tempP,tempPocz);


        // 2. Konfiguracja okna
        setTitle("Animacja Rozchodzenia się Ciepła");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panelWykresu = new WykresPanel();
        add(panelWykresu);

        // 3. Timer animacji (odświeżanie co 30ms)
        Timer timer = new Timer(30, e -> {
            // Wykonujemy 5 kroków obliczeń na jedną klatkę animacji (przyspieszenie)
            for (int i = 0; i < 5; i++) {
                engine.obliczKrok();
            }
            panelWykresu.repaint();
        });
        timer.start();
    }

    // Wewnętrzna klasa do rysowania
    private class WykresPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int margines = 60;

            double[] dane = engine.getTemperatury();
            double dx = (double) (w - 2 * margines) / (dane.length - 1);
            double skalaY = (h - 2 * margines) / 100.0; // Zakładamy max 100 stopni

            // Rysowanie osi
            g2.setColor(Color.BLACK);
            g2.drawLine(margines, h - margines, w - margines, h - margines); // X
            g2.drawLine(margines, margines, margines, h - margines);         // Y

            // Rysowanie wykresu (linia łamana)
            g2.setColor(Color.RED);
            for (int i = 0; i < dane.length - 1; i++) {
                int x1 = margines + (int) (i * dx);
                int y1 = (h - margines) - (int) (dane[i] * skalaY);
                int x2 = margines + (int) ((i + 1) * dx);
                int y2 = (h - margines) - (int) (dane[i + 1] * skalaY);

                g2.setStroke(new BasicStroke(2f));
                g2.drawLine(x1, y1, x2, y2);
            }

            g2.drawString("Temperatura [°C]", margines - 50, margines - 10);
            g2.drawString("Długość pręta", w / 2, h - 20);
        }
    }

    //public static void main(String[] args) {
      //  SwingUtilities.invokeLater(() -> {
       //     new HeatSimulationApp().setVisible(true);
       // });
    //}
}
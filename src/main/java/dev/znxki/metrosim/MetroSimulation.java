package dev.znxki.metrosim;

import dev.znxki.metrosim.model.Station;
import dev.znxki.metrosim.model.TrafficLight;
import dev.znxki.metrosim.model.Train;
import dev.znxki.metrosim.ui.SimulationPanel;
import dev.znxki.metrosim.util.ColorPalette;
import dev.znxki.metrosim.util.PathBuilder;

import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class MetroSimulation {
    private static final int TICK_MS = 500;

    static void main() {
        SwingUtilities.invokeLater(MetroSimulation::buildAndShowGUI);
    }

    @SuppressWarnings("unchecked")
    public static void buildAndShowGUI() {
        SimulationPanel panel = new SimulationPanel();

        List<Point> redPath = PathBuilder.redLine(0, 0);
        List<Point> bluePath = PathBuilder.blueLine(0, 0);
        List<Point> greenPath = PathBuilder.greenLine(0, 0);
        List<Point> yellowPath = PathBuilder.yellowLine(0, 0);
        List<Point> purplePath = PathBuilder.purpleLine(0, 0);

        panel.addTrackLine(redPath, ColorPalette.LINE_RED, "Red Line");
        panel.addTrackLine(bluePath, ColorPalette.LINE_BLUE, "Blue Line");
        panel.addTrackLine(greenPath, ColorPalette.LINE_GREEN, "Green Line");
        panel.addTrackLine(yellowPath, ColorPalette.LINE_YELLOW, "Yellow Line");
        panel.addTrackLine(purplePath, ColorPalette.LINE_PURPLE, "Purple Line");

        Train<Point> trainR1 = new Train<>("R1", "Red", redPath, ColorPalette.LINE_RED);
        Train<Point> trainR2 = makeMidpointTrain("R2", "Red",
                redPath, ColorPalette.LINE_RED.darker());

        Train<Point> trainB1 = new Train<>("B1", "Blue", bluePath, ColorPalette.LINE_BLUE);
        Train<Point> trainB2 = makeMidpointTrain("B2", "Blue",
                bluePath, ColorPalette.LINE_BLUE.darker());

        Train<Point> trainG1 = new Train<>("G1", "Green", greenPath, ColorPalette.LINE_GREEN);
        Train<Point> trainY1 = new Train<>("Y1", "Yellow", yellowPath, ColorPalette.LINE_YELLOW);
        Train<Point> trainP1 = new Train<>("P1", "Purple", purplePath, ColorPalette.LINE_PURPLE);

        List<Train<Point>> redPeers = List.of(trainR1, trainR2);
        List<Train<Point>> bluePeers = List.of(trainB1, trainB2);
        trainR1.setPeers(redPeers);
        trainR2.setPeers(redPeers);
        trainB1.setPeers(bluePeers);
        trainB2.setPeers(bluePeers);

        trainG1.setPeers(List.of(trainG1));
        trainY1.setPeers(List.of(trainY1));
        trainP1.setPeers(List.of(trainP1));

        panel.addObject(trainR1);
        panel.addObject(trainR2);
        panel.addObject(trainB1);
        panel.addObject(trainB2);
        panel.addObject(trainG1);
        panel.addObject(trainY1);
        panel.addObject(trainP1);

        panel.addObject(new TrafficLight<Point>("TL-North", new Point(200, 80),
                true, 4, "North Jct"));
        panel.addObject(new TrafficLight<Point>("TL-Centre", new Point(300, 270),
                false, 6, "Central"));
        panel.addObject(new TrafficLight<Point>("TL-Blue-N", new Point(230, 100),
                true, 5, "B-North"));
        panel.addObject(new TrafficLight<Point>("TL-Green", new Point(290, 250),
                false, 3, "G-Xing"));
        panel.addObject(new TrafficLight<Point>("TL-Yellow-W", new Point(150, 270),
                true, 7, "Y-West"));
        panel.addObject(new TrafficLight<Point>("TL-Purple-S", new Point(290, 400),
                false, 5, "P-South"));

        addStations(panel);

        JFrame frame = new JFrame("Metro Simulation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(ColorPalette.PANEL_BG);
        frame.getContentPane().add(panel);

        JLabel title = new JLabel("  🚇  Metro Simulation  |  " + TICK_MS + " ms / tick");
        title.setFont(new Font("SansSerif", Font.BOLD, 13));
        title.setForeground(ColorPalette.STATUS_TEXT);
        title.setBackground(ColorPalette.PANEL_BG);
        title.setOpaque(true);
        title.setBorder(BorderFactory.createEmptyBorder(6, 4, 6, 4));
        frame.getContentPane().add(title, BorderLayout.NORTH);

        frame.pack();
        frame.setLocationRelativeTo(null); // centre on screen
        frame.setResizable(false);
        frame.setVisible(true);

        Timer timer = new Timer(TICK_MS, e -> panel.tick());
        timer.setInitialDelay(500); // brief pause before first tick
        timer.start();
    }

    private static Train<Point> makeMidpointTrain(String id, String line,
                                                  List<Point> path, Color color) {
        int mid = path.size() / 2;
        // Build a rotated copy of the path starting at the midpoint
        List<Point> rotated = new ArrayList<>(path.size());
        rotated.addAll(path.subList(mid, path.size()));
        rotated.addAll(path.subList(0, mid));
        return new Train<>(id, line, rotated, color);
    }

    private static void addStations(SimulationPanel panel) {
        // Red Line stations
        panel.addStation(new Station("Westgate",   new Point( 80,  80), 7));
        panel.addStation(new Station("MidCity",    new Point(300,  80), 7));
        panel.addStation(new Station("Eastgate",   new Point(540,  80), 7));

        // Blue Line stations
        panel.addStation(new Station("North Hub",  new Point(200,  60), 7));
        panel.addStation(new Station("Blue Ctr",   new Point(200, 200), 7));
        panel.addStation(new Station("South Hub",  new Point(255, 385), 7));

        // Green Line
        panel.addStation(new Station("Green-SW",   new Point(100, 390), 7));
        panel.addStation(new Station("Green-NE",   new Point(470, 110), 7));

        // Yellow Line
        panel.addStation(new Station("YW-Corner",  new Point(150, 180), 7));
        panel.addStation(new Station("YE-Corner",  new Point(450, 180), 7));
        panel.addStation(new Station("YSE-Corner", new Point(450, 360), 7));
        panel.addStation(new Station("YSW-Corner", new Point(150, 360), 7));

        // Purple Line
        panel.addStation(new Station("Purple-W",   new Point(100, 250), 7));
        panel.addStation(new Station("Purple-N",   new Point(290, 150), 7));
        panel.addStation(new Station("Purple-E",   new Point(500, 280), 7));
        panel.addStation(new Station("Purple-S",   new Point(290, 400), 7));

        // Central interchange
        panel.addStation(new Station("CENTRAL",    new Point(300, 230), 10));
    }
}

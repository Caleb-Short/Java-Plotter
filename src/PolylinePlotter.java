package lab6;

import java.awt.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import plotter.Plotter;
import plotter.Polyline;

public class PolylinePlotter {

    public static void main(String[] args) throws FileNotFoundException {
        // Optional: test with a single line
        Plotter plotter = new Plotter();
//        Polyline p = parseOneLine("red 100 100 200 100 200 200 100 200 100 100");
//        plotter.plot(p);
//        p = parseOneLine("2 blue 250 100 400 350 100 350 250 100");
//        plotter.plot(p);

        // Now read and plot everything from hello.txt
        ArrayList<Polyline> list = readFile("hello.txt");
        for (Polyline poly : list) {
            plotter.plot(poly);
        }
    }

    private static Polyline parseOneLine(String line) {
        Scanner scanner = new Scanner(line);
        int lineWidth = 1;
        String color;

        // Check if the first item is an integer (line width)
        if (scanner.hasNextInt()) {
            lineWidth = scanner.nextInt();
        }

        // Next item is always the color
        color = scanner.next();

        // Create Polyline
        Polyline polyline = new Polyline(color, lineWidth);

        // Parse all remaining numbers as x/y coordinate pairs
        while (scanner.hasNextInt()) {
            int x = scanner.nextInt();
            if (scanner.hasNextInt()) {
                int y = scanner.nextInt();
                polyline.addPoint(new Point(x, y));
            }
        }

        scanner.close();
        return polyline;
    }

    private static ArrayList<Polyline> readFile(String filename) throws FileNotFoundException {
        ArrayList<Polyline> list = new ArrayList<>();
        Scanner fileScanner = new Scanner(new File(filename));

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine().trim();

            // Ignore blank lines or comments
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }

            Polyline polyline = parseOneLine(line);
            list.add(polyline);
        }

        fileScanner.close();
        return list;
    }
}

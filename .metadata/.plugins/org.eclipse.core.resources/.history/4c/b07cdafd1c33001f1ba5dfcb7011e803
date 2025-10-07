package daa;

import java.util.*;
import java.awt.geom.Line2D;
import java.awt.geom.Point2D;

public class ErgArchitecture {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input number of coordinates for floor plan
        System.out.println("Enter number of coordinates for floor plan:");
        int numCoordinates = scanner.nextInt();

        // Input coordinates of floor plan in clockwise order
        List<Point2D.Double> floorCoordinates = new ArrayList<>();
        System.out.println("Please enter each coordinate in clockwise order:");
        for (int i = 0; i < numCoordinates; i++) {
            double xCoord = scanner.nextDouble();
            double yCoord = scanner.nextDouble();
            floorCoordinates.add(new Point2D.Double(xCoord, yCoord));
        }

        // Input number of light fixtures and switches
        System.out.println("Enter number of light fixtures and switches:");
        int numFixtures = scanner.nextInt();

        // Input coordinates of each light fixture
        List<Point2D.Double> fixtureCoordinates = new ArrayList<>();
        System.out.println("Please enter each coordinate of each light fixture:");
        for (int i = 0; i < numFixtures; i++) {
            double xFixture = scanner.nextDouble();
            double yFixture = scanner.nextDouble();
            fixtureCoordinates.add(new Point2D.Double(xFixture, yFixture));
        }

        // Input coordinates of each switch
        List<Point2D.Double> switchCoordinates = new ArrayList<>();
        System.out.println("Please enter each coordinate of each switch:");
        for (int i = 0; i < numFixtures; i++) {
            double xSwitch = scanner.nextDouble();
            double ySwitch = scanner.nextDouble();
            switchCoordinates.add(new Point2D.Double(xSwitch, ySwitch));
        }

        // Check ergonomics
        int ergonomicFixturesCount = 0;

        for (Point2D.Double fixture : fixtureCoordinates) {
            boolean hasLineOfSight = false;
            for (Point2D.Double sw : switchCoordinates) {
                if (isLineOfSight(fixture, sw, floorCoordinates)) {
                    hasLineOfSight = true;
                    break;
                }
            }
            if (hasLineOfSight) {
                ergonomicFixturesCount++;
            }
        }

        // Output the result
        if (ergonomicFixturesCount == numFixtures) {
            System.out.println("Given floor plan is ergonomic.");
        } else {
            System.out.printf("Given floor plan is not ergonomic. Only %d out of %d light fixtures can have LoS to switches. (%d < %d)\n", ergonomicFixturesCount, numFixtures, ergonomicFixturesCount, numFixtures);
        }

        scanner.close();
    }

    private static boolean isLineOfSight(Point2D.Double fixture, Point2D.Double sw, List<Point2D.Double> floorCoordinates) {
        Line2D.Double line = new Line2D.Double(fixture, sw);

        for (int i = 0; i < floorCoordinates.size(); i++) {
            Point2D.Double point1 = floorCoordinates.get(i);
            Point2D.Double point2 = floorCoordinates.get((i + 1) % floorCoordinates.size());

            Line2D.Double edge = new Line2D.Double(point1, point2);
            if (line.intersectsLine(edge)) {
                return false;
            }
        }

        return true;
    }
}

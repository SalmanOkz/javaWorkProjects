package daa;

import java.util.*;

class Point {
    double x, y;
    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
}

class Wall {
    Point start, end;
    Wall(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
}

public class ErgonomicFloorPlan {

    // Function to check if two lines intersect
    private static boolean doIntersect(Point p1, Point q1, Point p2, Point q2) {
        // Find the four orientations needed for general and special cases
        int o1 = orientation(p1, q1, p2);
        int o2 = orientation(p1, q1, q2);
        int o3 = orientation(p2, q2, p1);
        int o4 = orientation(p2, q2, q1);

        // General case
        if (o1 != o2 && o3 != o4)
            return true;

        // Special cases
        // p1, q1 and p2 are collinear and p2 lies on segment p1q1
        if (o1 == 0 && onSegment(p1, p2, q1)) return true;

        // p1, q1 and q2 are collinear and q2 lies on segment p1q1
        if (o2 == 0 && onSegment(p1, q2, q1)) return true;

        // p2, q2 and p1 are collinear and p1 lies on segment p2q2
        if (o3 == 0 && onSegment(p2, p1, q2)) return true;

        // p2, q2 and q1 are collinear and q1 lies on segment p2q2
        if (o4 == 0 && onSegment(p2, q1, q2)) return true;

        return false;
    }

    // Function to find the orientation of the ordered triplet (p, q, r)
    // The function returns:
    // 0 -> p, q and r are collinear
    // 1 -> Clockwise
    // 2 -> Counterclockwise
    private static int orientation(Point p, Point q, Point r) {
        double val = (q.y - p.y) * (r.x - q.x) -
                     (q.x - p.x) * (r.y - q.y);
        if (val == 0) return 0;  // collinear
        return (val > 0) ? 1 : 2; // clock or counterclock wise
    }

    // Function to check if point q lies on segment pr
    private static boolean onSegment(Point p, Point q, Point r) {
        if (q.x <= Math.max(p.x, r.x) && q.x >= Math.min(p.x, r.x) &&
            q.y <= Math.max(p.y, r.y) && q.y >= Math.min(p.y, r.y))
            return true;
        return false;
    }

    // Function to check if there is a line of sight between switch and light fixture
    private static boolean isLineOfSight(Point switchLoc, Point fixtureLoc, List<Wall> walls) {
        for (Wall wall : walls) {
            if (doIntersect(switchLoc, fixtureLoc, wall.start, wall.end)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of walls
        System.out.println("Enter number of walls:");
        int m = sc.nextInt();
        List<Wall> walls = new ArrayList<>();

        // Input wall coordinates
        System.out.println("Enter wall coordinates in format x1 y1 x2 y2:");
        for (int i = 0; i < m; i++) {
            Point start = new Point(sc.nextDouble(), sc.nextDouble());
            Point end = new Point(sc.nextDouble(), sc.nextDouble());
            walls.add(new Wall(start, end));
        }

        // Input number of switches and light fixtures
        System.out.println("Enter number of switches and light fixtures:");
        int n = sc.nextInt();
        Point[] switches = new Point[n];
        Point[] fixtures = new Point[n];

        // Input switch coordinates
        System.out.println("Enter coordinates of switches:");
        for (int i = 0; i < n; i++) {
            switches[i] = new Point(sc.nextDouble(), sc.nextDouble());
        }

        // Input fixture coordinates
        System.out.println("Enter coordinates of fixtures:");
        for (int i = 0; i < n; i++) {
            fixtures[i] = new Point(sc.nextDouble(), sc.nextDouble());
        }

        // Check if floor plan is ergonomic
        boolean ergonomic = true;
        int countVisible = 0;

        for (Point switchLoc : switches) {
            boolean hasVisibleFixture = false;
            for (Point fixtureLoc : fixtures) {
                if (isLineOfSight(switchLoc, fixtureLoc, walls)) {
                    hasVisibleFixture = true;
                    countVisible++;
                    break;
                }
            }
            if (!hasVisibleFixture) {
                ergonomic = false;
                break;
            }
        }

        if (ergonomic) {
            System.out.println("Given floor plan is ergonomic.");
        } else {
            System.out.println("Given floor plan is not ergonomic. Only " + countVisible + " out of " + n + " light fixtures can have LoS to switches.");
        }

        sc.close();
    }
}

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


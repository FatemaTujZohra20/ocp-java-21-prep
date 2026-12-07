package chapter03.switchexamples.practices;

/*
 * RECORD PATTERNS
 *
 * "case Point(int x, int y)" checks that the value is a Point AND
 * takes it apart into its components x and y in one step.
 *
 * Without a record pattern we would write:
 *     case Point p -> ... p.x() ... p.y() ...
 *
 * Record patterns can also be combined with "when" guards.
 */
public class PointQuadrantFinder {

    record Point(int x, int y) {}

    static String quadrant(Object obj) {
        return switch (obj) {
            case Point(int x, int y) when x == 0 && y == 0 -> "Origin";
            case Point(int x, int y) when x > 0 && y > 0   -> "Quadrant I";
            case Point(int x, int y) when x < 0 && y > 0   -> "Quadrant II";
            case Point(int x, int y) when x < 0 && y < 0   -> "Quadrant III";
            case Point(int x, int y) when x > 0 && y < 0   -> "Quadrant IV";
            case Point(int x, int y)                       -> "On an axis (x = " + x + ", y = " + y + ")";
            default                                        -> "Not a Point";
        };
    }

    public static void main(String[] args) {
        Object[] values = {
                new Point(0, 0),
                new Point(3, 4),
                new Point(-2, 5),
                new Point(-1, -1),
                new Point(4, -6),
                new Point(0, 7),
                "hello"
        };

        for (Object v : values) {
            System.out.println(v + " -> " + quadrant(v));
        }
    }
}

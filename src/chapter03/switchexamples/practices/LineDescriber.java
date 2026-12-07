package chapter03.switchexamples.practices;

/*
 * NESTED RECORD PATTERNS
 *
 * A Line contains two Points. A nested record pattern unpacks the
 * Line AND both of its Points in a single case label:
 *
 *     case Line(Point(int x1, int y1), Point(int x2, int y2))
 *
 * Now x1, y1, x2 and y2 are all ready to use. No getter calls needed.
 */
public class LineDescriber {

    record Point(int x, int y) {}

    record Line(Point start, Point end) {}

    static String describe(Line line) {
        return switch (line) {
            case Line(Point(int x1, int y1), Point(int x2, int y2))
                    when x1 == x2 && y1 == y2 -> "Just a single point at (" + x1 + ", " + y1 + ")";

            case Line(Point(int x1, int y1), Point(int x2, int y2))
                    when x1 == x2 -> "Vertical line at x = " + x1;

            case Line(Point(int x1, int y1), Point(int x2, int y2))
                    when y1 == y2 -> "Horizontal line at y = " + y1;

            case Line(Point(int x1, int y1), Point(int x2, int y2))
                    -> "Diagonal line from (" + x1 + ", " + y1 + ") to (" + x2 + ", " + y2 + ")";
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(new Line(new Point(2, 2), new Point(2, 2))));
        System.out.println(describe(new Line(new Point(3, 0), new Point(3, 8))));
        System.out.println(describe(new Line(new Point(0, 5), new Point(9, 5))));
        System.out.println(describe(new Line(new Point(1, 1), new Point(4, 6))));
    }
}

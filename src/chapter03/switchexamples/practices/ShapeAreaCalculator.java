package chapter03.switchexamples.practices;

/*
 * SEALED INTERFACE + EXHAUSTIVE SWITCH (NO default)
 *
 * "sealed ... permits" lists ALL the types that may implement Shape.
 * The compiler therefore knows every possible Shape, so a switch
 * that covers Circle, Rectangle and Square is complete without default.
 *
 * Bonus: if we add a new Shape (e.g. Triangle) to permits and forget
 * to handle it here, the code will not compile. The compiler reminds it us.
 */
public class ShapeAreaCalculator {

    sealed interface Shape permits Circle, Rectangle, Square {}

    record Circle(double radius) implements Shape {}

    record Rectangle(double width, double height) implements Shape {}

    record Square(double side) implements Shape {}

    static double area(Shape shape) {
        return switch (shape) {
            case Circle c    -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.width() * r.height();
            case Square s    -> s.side() * s.side();
        };
    }

    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(2),
                new Rectangle(3, 4),
                new Square(5)
        };

        for (Shape shape : shapes) {
            System.out.printf("%s -> area = %.2f%n", shape, area(shape));
        }
    }
}

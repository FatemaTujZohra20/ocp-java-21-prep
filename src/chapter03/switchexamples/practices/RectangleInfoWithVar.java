package chapter03.switchexamples.practices;

/*
 * USING var INSIDE A RECORD PATTERN
 *
 * Instead of writing the component types yourself:
 *     case Rectangle(String name, int width, int height)
 *
 * we can let the compiler infer them with var:
 *     case Rectangle(var name, var width, var height)
 *
 * name is still a String and width/height are still ints.
 *
 * This example also shows a switch STATEMENT (not an expression).
 * A switch statement that uses patterns must still be exhaustive,
 * so it needs a default when switching on Object.
 */
public class RectangleInfoWithVar {

    record Rectangle(String name, int width, int height) {}

    static void printInfo(Object obj) {
        switch (obj) {
            case Rectangle(var name, var width, var height) when width == height ->
                    System.out.println(name + " is a square: " + width + " x " + height);

            case Rectangle(var name, var width, var height) ->
                    System.out.println(name + " is " + width + " x " + height + ", area = " + (width * height));

            default -> System.out.println("Not a rectangle: " + obj);
        }
    }

    public static void main(String[] args) {
        printInfo(new Rectangle("Tile", 4, 4));
        printInfo(new Rectangle("Door", 2, 7));
        printInfo(100);
    }
}

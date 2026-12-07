package chapter03.switchexamples.practices;

/*
 * A TINY CALCULATOR WITH RECORD PATTERNS AND RECURSION
 *
 * An expression is either:
 *   - a number:           Num(5)
 *   - an addition:        Add(left, right)
 *   - a multiplication:   Multiply(left, right)
 *
 * left and right are expressions themselves, so evaluate() calls
 * itself (recursion) until it reaches plain numbers.
 *
 * (2 + 3) * 4 is written as:
 *     new Multiply(new Add(new Num(2), new Num(3)), new Num(4))
 */
public class ExpressionEvaluator {

    sealed interface Expr permits Num, Add, Multiply {}

    record Num(int value) implements Expr {}

    record Add(Expr left, Expr right) implements Expr {}

    record Multiply(Expr left, Expr right) implements Expr {}

    // Calculates the result
    static int evaluate(Expr expr) {
        return switch (expr) {
            case Num(int value)                  -> value;
            case Add(Expr left, Expr right)      -> evaluate(left) + evaluate(right);
            case Multiply(Expr left, Expr right) -> evaluate(left) * evaluate(right);
        };
    }

    // Turns the expression into readable text
    static String show(Expr expr) {
        return switch (expr) {
            case Num(int value)                  -> String.valueOf(value);
            case Add(Expr left, Expr right)      -> "(" + show(left) + " + " + show(right) + ")";
            case Multiply(Expr left, Expr right) -> "(" + show(left) + " * " + show(right) + ")";
        };
    }

    public static void main(String[] args) {
        Expr first = new Multiply(new Add(new Num(2), new Num(3)), new Num(4));
        Expr second = new Add(new Num(2), new Multiply(new Num(3), new Num(4)));

        System.out.println(show(first) + " = " + evaluate(first));
        System.out.println(show(second) + " = " + evaluate(second));
    }
}
